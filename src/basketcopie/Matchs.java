package basketcopie;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class Matchs {
    int idMatch;
    String adversaire;
    LocalDate date;
    Lieu idLieu;
    Resultat idResultat;
    String diffScore;

    public Matchs(int idMatch, String adversaire, LocalDate date, Lieu idLieu) {
        this.idMatch = idMatch;
        this.adversaire = adversaire;
        this.date = date;
        this.idLieu = idLieu;
    }

    public Matchs(String adversaire, LocalDate date, Lieu idLieu, Resultat idResultat, String diffScore) {
        this.adversaire = adversaire;
        this.date = date;
        this.idLieu = idLieu;
        this.idResultat = idResultat;
        this.diffScore = diffScore;
    }

    public Matchs(int idMatch, String adversaire, LocalDate date, Lieu idLieu, Resultat idResultat, String diffScore) {
        this.idMatch = idMatch;
        this.adversaire = adversaire;
        this.date = date;
        this.idLieu = idLieu;
        this.idResultat = idResultat;
        this.diffScore = diffScore;
    }

    public int getIdMatch() {
        return idMatch;
    }
    public void setIdMatch(int idMatch) {
        this.idMatch = idMatch;
    }
    public String getAdversaire() {
        return adversaire;
    }
    public void setAdversaire(String adversaire) {
        this.adversaire = adversaire;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public Lieu getIdLieu() {
        return idLieu;
    }
    public void setIdLieu(Lieu idLieu) {
        this.idLieu = idLieu;
    }
    public Resultat getIdResultat() {
        return idResultat;
    }
    public void setIdResultat(Resultat idResultat) {
        this.idResultat = idResultat;
    }
    public String getDiffScore() {
        return diffScore;
    }
    public void setDiffScore(String diffScore) {
        this.diffScore = diffScore;
    }

    @Override
    public String toString() {
        String res = (idResultat != null) ? idResultat.getLibelle() : "";
        return "Spurs vs " + adversaire + " (" + date + ") - " + res + " (" + diffScore + ")";
    }

    /**
     * Récupère tous les matchs de la base de données avec leur lieu et leur résultat.
     * @return la liste des matchs
     */
    public static List<Matchs> getTousLesMatchs() {
        List<Matchs> listeMatch = new ArrayList<>();

        try {
            Connection con = AccesBd.getInstance();
            Statement requete = con.createStatement();
            String sql = "SELECT m.idMatch, m.adversaire, m.date, m.diffScore, "
                       + "l.idLieu, l.libelle AS libLieu, "
                       + "r.idResultat, r.libelle AS libResultat "
                       + "FROM matchs m "
                       + "INNER JOIN lieu l ON m.idLieu = l.idLieu "
                       + "INNER JOIN resultat r ON m.idResultat = r.idResultat";
            ResultSet resultat = requete.executeQuery(sql);

            while (resultat.next()) {
                int id = resultat.getInt("idMatch");
                String adversaire = resultat.getString("adversaire");
                Date sqlDate = resultat.getDate("date");
                LocalDate date = (sqlDate != null) ? sqlDate.toLocalDate() : null;
                String diffScore = resultat.getString("diffScore");

                Lieu lieu = new Lieu(resultat.getString("idLieu"), resultat.getString("libLieu"));
                Resultat res = new Resultat(resultat.getString("idResultat"), resultat.getString("libResultat"));

                listeMatch.add(new Matchs(id, adversaire, date, lieu, res, diffScore));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listeMatch;
    }
    /**
     * Lit un fichier XML de statistiques et insère chaque statistique en base pour le match donné
     * @param fichierXml fichier XML à lire
     * @param idMatch identifiant du match concerné
     */
    public static void importerStatsXml(File fichierXml, int idMatch) {
        String sql = "INSERT INTO statistique (idStat, idJoueur, tdJeu, point, rebonds, passe, idMatch) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(fichierXml);
            doc.getDocumentElement().normalize();

            NodeList listeStats = doc.getElementsByTagName("statistique");
            Connection con = AccesBd.getInstance();

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                for (int i = 0; i < listeStats.getLength(); i++) {
                    Element elem = (Element) listeStats.item(i);

                    int idJoueur = Integer.parseInt(elem.getElementsByTagName("idJoueur").item(0).getTextContent().trim());
                    int tdJeu = Integer.parseInt(elem.getElementsByTagName("tdJeu").item(0).getTextContent().trim());
                    int point = Integer.parseInt(elem.getElementsByTagName("point").item(0).getTextContent().trim());
                    int rebonds = Integer.parseInt(elem.getElementsByTagName("rebonds").item(0).getTextContent().trim());
                    int passe = Integer.parseInt(elem.getElementsByTagName("passe").item(0).getTextContent().trim());

                    String idStat = idMatch + "-" + idJoueur;

                    ps.setString(1, idStat);
                    ps.setInt(2, idJoueur);
                    ps.setInt(3, tdJeu);
                    ps.setInt(4, point);
                    ps.setInt(5, rebonds);
                    ps.setInt(6, passe);
                    ps.setInt(7, idMatch);
                    ps.executeUpdate();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Ajoute un match dans la base de données et récupère l'id généré dans l'objet match.
     * @param m match à ajouter
     * @return true si l'ajout a réussi, false sinon
     */
    public static boolean ajouterMatch(Matchs m) {
        String sql = "INSERT INTO matchs (adversaire, date, idLieu, idResultat, diffScore) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = AccesBd.getInstance().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, m.getAdversaire());
            ps.setDate(2, java.sql.Date.valueOf(m.getDate()));
            ps.setString(3, m.getIdLieu().getIdLieu());
            ps.setString(4, m.getIdResultat().getIdResultat());
            ps.setString(5, m.getDiffScore());

            if (ps.executeUpdate() > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) {
                    m.setIdMatch(keys.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}