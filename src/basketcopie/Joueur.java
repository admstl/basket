package basketcopie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Joueur {
    private int idJoueur;
    private String nom;
    private String prenom;
    private int age;
    private int poid;
    private int taille;

    public Joueur(int idJoueur, String nom, String prenom, int age, int poid, int taille) {
        this.idJoueur = idJoueur;
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.poid = poid;
        this.taille = taille;
    }

    public Joueur(String nom, String prenom, int age, int poid, int taille) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.poid = poid;
        this.taille = taille;
    }

    @Override
    public String toString() {
        return prenom + " " + nom;
    }

    public int getIdJoueur() {
    	return idJoueur;
    }
    public void setIdJoueur(int idJoueur) {
    	this.idJoueur = idJoueur;
    }
    public String getNom() {
    	return nom; 
    }
    public void setNom(String nom) { 
    	this.nom = nom; 
    }
    public String getPrenom() {
    	return prenom;
    }
    public void setPrenom(String prenom) {
    	this.prenom = prenom;
    }
    public int getAge() {
    	return age;
    }
    public void setAge(int age) {
    	this.age = age;
    }
    public int getPoid() {
    	return poid; 
    }
    public void setPoid(int poid) {
    	this.poid = poid;
    }
    public int getTaille() {
    	return taille;
    }
    public void setTaille(int taille) {
    	this.taille = taille;
    }

    /**
     * Méthode permettant de mettre tous les joueurs dans la liste
     * @return
     */
    public static List<Joueur> getTousLesJoueurs() {
        List<Joueur> listeJoueurs = new ArrayList<>();
        try {
            Connection con = AccesBd.getInstance();
            Statement requete = con.createStatement();
            ResultSet resultat = requete.executeQuery("SELECT * FROM joueur");

            while (resultat.next()) {
                listeJoueurs.add(new Joueur(
                    resultat.getInt(1),
                    resultat.getString(2),
                    resultat.getString(3),
                    resultat.getInt(4),
                    resultat.getInt(5),
                    resultat.getInt(6)
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listeJoueurs;
    }

    /**
     * Méthode permettant d'ajouter des joueur
     * @param j
     * Les information du nouveau joueur a ajouter
     * @return
     */
    public static boolean ajouterJoueur(Joueur j) {
        String sql = "INSERT INTO joueur(nom, prenom, age, poid, taille) VALUES(?, ?, ?, ?, ?)";
        try (PreparedStatement ps = AccesBd.getInstance().prepareStatement(sql)) {
            ps.setString(1, j.getNom());
            ps.setString(2, j.getPrenom());
            ps.setInt(3, j.getAge());
            ps.setInt(4, j.getPoid());
            ps.setInt(5, j.getTaille());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}