package basketcopie;

import java.sql.*;
import java.util.List;

public class InitialisationXML {
	/**
	 * Lit les fichiers XML (joueurs, matchs et statistiques) dont les chemins sont dans config.ini
	 * puis insère leur contenu dans la base de données
	 * Les objets créés sont affichés dans la console
	 */
	public static void EnvoieVersBdd() {
		try {
	        Connection cn = AccesBd.getInstance();
	        
	        String cheminJoueurs = Parametre.getCheminJoueurs();
	        String cheminMatchs = Parametre.getCheminMatchs();
	        String[] cheminsStats = Parametre.getCheminsStats();
	        
	        List<Joueur> listeJoueurs = XML.parserEquipe(cheminJoueurs);
	        System.out.println("Objets Joueurs instanciés");
	        for (Joueur j : listeJoueurs) {
	            System.out.println(j.toString());
	        }
	        InsertionBDD.insererJoueurs(cn, listeJoueurs);
	        
	        List<Matchs> listeMatchs = XML.parserMatchs(cheminMatchs);
	        System.out.println("Objets Matchs instanciés");
	        for (Matchs m : listeMatchs) {
	            System.out.println(m.toString());
	        }
	        InsertionBDD.insererMatchs(cn, listeMatchs);
	        
	        System.out.println("Objets Statistiques instanciés");
	        for (String chemin : cheminsStats) {
	            if (chemin != null && !chemin.isEmpty()) {
	                List<Statistique> statsDuMatch = XML.parserStats(chemin, listeJoueurs);
	                for (Statistique s : statsDuMatch) {
	                    System.out.println(s.toString());
	                }
	                InsertionBDD.insererStatistiques(cn, statsDuMatch);
	            }
	        }
	        System.out.println("Base de données mise à jour");
	    } catch (Exception e) {
	        System.out.println("Erreur lors de l'initialisation : " + e.getMessage());
	        e.printStackTrace();
	    }
	}
}
