package basketcopie;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Resultat {
	String idResultat;
	String libelle;
	
	public String getIdResultat() {
		return idResultat;
	}
	public void setIdResultat(String idResultat) {
		this.idResultat = idResultat;
	}
	public String getLibelle() {
		return libelle;
	}
	public void setLibelle(String libelle) {
		this.libelle = libelle;
	}
	public Resultat(String idResultat, String libelle) {
		super();
		this.idResultat = idResultat;
		this.libelle = libelle;
	}
	@Override
	public String toString() {
		return "Resultat [idResultat=" + idResultat + ", libelle=" + libelle + "]";
	}
	/**
	 * Affiche dans la console toutes les lignes de la table resultat
	 * @param nomJ non utilisé dans la méthode
	 */
	public static void AfficherResultat(String nomJ) {
		try {
			Connection con = AccesBd.getInstance();
			Statement requete = con.createStatement();
			ResultSet resultat = requete.executeQuery("select * from resultat");
			while (resultat.next()) {
				System.out.println(resultat.getString(1)+" "+resultat.getString(2)+" "+resultat.getString(3)+" "+resultat.getString(4));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
				e.printStackTrace();
		}
	}
}
