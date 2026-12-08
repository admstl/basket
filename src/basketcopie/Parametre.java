package basketcopie;

import java.util.HashMap;


public class Parametre {
 	private static String nomFichier = "config.ini";
  	private static HashMap<String, String> listeChemin = null;
 	
  	/**
 	 * Récupère l'url de la base de données (clé urlbd de config.ini)
 	 * @return l'url de connexion
 	 */
  	public static String getUrl(){ 
 		lectureFichier();
 		String valeur = listeChemin.get("urlbd");
 		return valeur;
 	}
  	
  	/**
 	 * Récupère le chemin du fichier XML des joueurs (clé cheminJoueurs de config.ini)
 	 * @return le chemin du fichier
 	 */
 	public static String getCheminJoueurs() {
        lectureFichier();
        return listeChemin.get("cheminJoueurs");
    }

 	/**
     * Récupère le chemin du fichier XML des matchs (clé cheminMatchs de config.ini)
     * @return le chemin du fichier
     */
    public static String getCheminMatchs() {
        lectureFichier();
        return listeChemin.get("cheminMatchs");
    }

    /**
     * Récupère les chemins des 3 fichiers XML de statistiques (cheminStats1 à cheminStats3 de config.ini)
     * @return un tableau avec les 3 chemins
     */
    public static String[] getCheminsStats() {
        lectureFichier();
        return new String[] {
            listeChemin.get("cheminStats1"),
            listeChemin.get("cheminStats2"),
            listeChemin.get("cheminStats3")
        };
    }

    /**
 	 * Récupère la valeur de la clé typeDechetCSV de config.ini
 	 * @return la valeur de la clé
 	 */
    public static String getTypeDechetCSV()  {
 		lectureFichier();
 		String valeurTypeDechet = listeChemin.get("typeDechetCSV");
 		return valeurTypeDechet;
 	}
    
    /**
 	 * Charge config.ini dans un dictionnaire (clé=valeur)
 	 * La lecture n'est faite qu'une seule fois, les appels suivants réutilisent le dictionnaire
 	 */
 	private static void lectureFichier()
 	{
  	  // on vérifie la non-existence du dicltionnaire
        if (listeChemin == null) { // instanciation objet FichierTexte
            FichierTexte f = new FichierTexte(); // ouverture du fichier en lecture
            f.openFileReader(nomFichier); // instanciation dictionnaire de stockage
            listeChemin = new HashMap<String, String>();
            String ligne = null;
            
            // on charge le fichier en ne retenant que les lignes utiles dans un
            // dictionnaire
            while ((ligne = f.readLigne()) != null) {
                String elem[] = ligne.split("=");
                if (elem.length > 1) {
                    listeChemin.put(elem[0], elem[1]);
                }
            }
            f.closeFileReader();
        
        }
    }
}
