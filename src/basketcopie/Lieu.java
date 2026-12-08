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
}
