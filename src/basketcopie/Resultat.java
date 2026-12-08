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
}
