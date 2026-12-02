package basketcopie;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class XML {

    private static String getValeur(Element parent, String nomBalise) {
        NodeList liste = parent.getElementsByTagName(nomBalise);
        if (liste.getLength() > 0 && liste.item(0) != null) {
            return liste.item(0).getTextContent().trim();
        }
        return "0"; 
    }

    public static List<Joueur> parserEquipe(String cheminFichier) throws Exception {
        List<Joueur> joueurs = new ArrayList<>();
        DocumentBuilder constructeur = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document document = constructeur.parse(new File(cheminFichier));
        document.getDocumentElement().normalize();

        NodeList liste = document.getElementsByTagName("joueur");

        for (int i = 0; i < liste.getLength(); i++) {
            Node noeud = liste.item(i);
            if (noeud.getNodeType() == Node.ELEMENT_NODE) {
                Element e = (Element) noeud;
                
                joueurs.add(new Joueur(
                        getValeur(e, "Nom"),
                        getValeur(e, "Prenom"),
                        Integer.parseInt(getValeur(e, "Age")),
                        Integer.parseInt(getValeur(e, "Poids")),
                        Integer.parseInt(getValeur(e, "Taille"))
                ));
            }
        }
        return joueurs;
    }

    public static List<Matchs> parserMatchs(String cheminFichier) throws Exception {
        List<Matchs> matchs = new ArrayList<>();
        DocumentBuilder constructeur = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document document = constructeur.parse(new File(cheminFichier));
        document.getDocumentElement().normalize();

        NodeList liste = document.getElementsByTagName("match");

        for (int i = 0; i < liste.getLength(); i++) {
            Node noeud = liste.item(i);
            if (noeud.getNodeType() == Node.ELEMENT_NODE) {
                Element e = (Element) noeud;
                
                int idMatch = Integer.parseInt(getValeur(e, "MatchID"));
                String adversaire = getValeur(e, "Adversaire");
                String dateTexte = getValeur(e, "Date");
                String lieuTexte = getValeur(e, "Lieu");
                
                LocalDate date = null;
                if (!dateTexte.equals("0")) {
                    date = LocalDate.parse(dateTexte);
                }
                
                Lieu lieu = new Lieu(lieuTexte.substring(0, 1).toUpperCase(), lieuTexte);

                matchs.add(new Matchs(idMatch, adversaire, date, lieu)); 
            }
        }
        return matchs;
    }

    public static List<Statistique> parserStats(String cheminFichier, List<Joueur> joueurs) throws Exception {
        Map<String, Joueur> dictionnaireJoueurs = new HashMap<>();
        for (Joueur j : joueurs) {
            dictionnaireJoueurs.put(j.getNom(), j);
        }

        List<Statistique> stats = new ArrayList<>();
        DocumentBuilder constructeur = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document document = constructeur.parse(new File(cheminFichier));
        document.getDocumentElement().normalize();

        int idMatch = Integer.parseInt(document.getElementsByTagName("MatchID").item(0).getTextContent().trim());
        Matchs matchActuel = new Matchs(idMatch, "Adversaire", null, null); 

        NodeList liste = document.getElementsByTagName("stat");

        for (int i = 0; i < liste.getLength(); i++) {
            Node noeud = liste.item(i);
            if (noeud.getNodeType() == Node.ELEMENT_NODE) {
                Element e = (Element) noeud;
                String nom = getValeur(e, "Nom");
                
                Joueur joueurConcerne = dictionnaireJoueurs.get(nom);
                if (joueurConcerne == null) {
                    throw new IllegalStateException("Joueur inconnu : " + nom);
                }

                String idStat = "S" + idMatch + "-" + joueurConcerne.getIdJoueur();

                stats.add(new Statistique(
                        idStat,
                        joueurConcerne,
                        Integer.parseInt(getValeur(e, "TdJeu")),
                        Integer.parseInt(getValeur(e, "Points")),
                        Integer.parseInt(getValeur(e, "Rebonds")),
                        Integer.parseInt(getValeur(e, "Passes")),
                        matchActuel
                ));
            }
        }
        return stats;
    }
}