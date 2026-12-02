package basketcopie;

import java.util.HashMap;


public class Parametre {
 	private static String nomFichier = "config.ini";
  	private static HashMap<String, String> listeChemin = null;
 	public static String getUrl(){ 
 		lectureFichier();
 		String valeur = listeChemin.get("urlbd");
 		return valeur;
 	}
 	public static String getCheminJoueurs() {
        lectureFichier();
        return listeChemin.get("cheminJoueurs");
    }

    public static String getCheminMatchs() {
        lectureFichier();
        return listeChemin.get("cheminMatchs");
    }

    // On récupère les 3 chemins de statistiques dans un tableau
    public static String[] getCheminsStats() {
        lectureFichier();
        return new String[] {
            listeChemin.get("cheminStats1"),
            listeChemin.get("cheminStats2"),
            listeChemin.get("cheminStats3")
        };
    }
 	// public static String getCheminHabitationXML()  {	}
 	public static String getTypeDechetCSV()  {
 		lectureFichier();
 		String valeurTypeDechet = listeChemin.get("typeDechetCSV");
 		return valeurTypeDechet;
 	}
  	// chargement fichier texte dans un dictionnaire
  	// on le fera une seule fois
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
