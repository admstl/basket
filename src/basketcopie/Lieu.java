package basketcopie;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Lieu {
	String idLieu;
	String libelle;
	
	public String getIdLieu() {
		return idLieu;
	}
	public void setIdLieu(String idLieu) {
		this.idLieu = idLieu;
	}
	public String getLibelle() {
		return libelle;
	}
	public void setLibelle(String libelle) {
		this.libelle = libelle;
	}
	public Lieu(String idLieu, String libelle) {
		super();
		this.idLieu = idLieu;
		this.libelle = libelle;
	}
	@Override
	public String toString() {
		return "Lieu [idLieu=" + idLieu + ", libelle=" + libelle + "]";
	}
	
	
	/**
	 * Affichage du lieu en bdd
	 */
	public static void AfficherLieu() {
		try {
			Connection con = AccesBd.getInstance();
			Statement requete = con.createStatement();
			ResultSet resultat = requete.executeQuery("select * from lieu");
			while (resultat.next()) {
				System.out.println(resultat.getString(1)+" "+resultat.getString(2)+" "+resultat.getString(3)+" "+resultat.getString(4));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
				e.printStackTrace();
		}
	}
}
