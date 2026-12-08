package basketcopie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Utilisateur {
    int idUser;
    String nomUser;
    String prenomUser;
    String login;
    String mdp;
    int idRole;
    String libelleRole;

    // Utilisateur actuellement connecté (null si personne)
    private static Utilisateur utilisateurConnecte = null;

    public Utilisateur(String nomUser, String prenomUser, String login, String mdp, int idRole) {
        this.nomUser = nomUser;
        this.prenomUser = prenomUser;
        this.login = login;
        this.mdp = mdp;
        this.idRole = idRole;
    }

    public Utilisateur(int idUser, String nomUser, String prenomUser, String login, String mdp, int idRole, String libelleRole) {
        this.idUser = idUser;
        this.nomUser = nomUser;
        this.prenomUser = prenomUser;
        this.login = login;
        this.mdp = mdp;
        this.idRole = idRole;
        this.libelleRole = libelleRole;
    }

    public int getIdUser() { 
    	return idUser; 
    }
    
    public void setIdUser(int idUser) { 
    	this.idUser = idUser; 
    }

    public String getNomUser() { 
    	return nomUser; 
    }
    
    public void setNomUser(String nomUser) { 
    	this.nomUser = nomUser; 
    }

    public String getPrenomUser() { 
    	return prenomUser; 
    }
    
    public void setPrenomUser(String prenomUser) { 
    	this.prenomUser = prenomUser; 
    }

    public String getLogin() { 
    	return login; 
    }
    
    public void setLogin(String login) { 
    	this.login = login; 
    }

    public String getMdp() {
    	return mdp;
    }
    
    public void setMdp(String mdp) {
    	this.mdp = mdp;
    }

    public int getIdRole() {
    	return idRole;
    }
    
    public void setIdRole(int idRole) { 
    	this.idRole = idRole; 
    }
    
    public String getLibelleRole() { 
    	return libelleRole; 
    }
    
    public void setLibelleRole(String libelleRole) {
    	this.libelleRole = libelleRole;
    }
    
    /**
     * Vérifie le login et le mdp en base. Si c'est bon, l'utilisateur est mémorisé comme connecté.
     * @param login
     *      login entré par l'utilisateur
     * @param mdp
     *      mdp entré par l'utilisateur
     * @return true si la connexion est réussie, false sinon
     */
    public static boolean verifConnexion(String login, String mdp) {
        String sql = "SELECT u.idUser, u.nomUser, u.prenomUser, u.login, u.mdp, u.idrole, r.libelle "
                   + "FROM user u "
                   + "INNER JOIN role r ON u.idrole = r.idrole "
                   + "WHERE u.login = ? AND u.mdp = ?";
        try (PreparedStatement ps = AccesBd.getInstance().prepareStatement(sql)) {
            ps.setString(1, login);
            ps.setString(2, mdp);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    utilisateurConnecte = new Utilisateur(
                        rs.getInt("idUser"),
                        rs.getString("nomUser"),
                        rs.getString("prenomUser"),
                        rs.getString("login"),
                        rs.getString("mdp"),
                        rs.getInt("idrole"),
                        rs.getString("libelle")
                    );
                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * @return l'utilisateur connecté (ou null)
     */
    public static Utilisateur getUtilisateurConnecte() {
        return utilisateurConnecte;
    }

    /**
     * @return le libellé du rôle de l'utilisateur connecté (ou null)
     */
    public static String getRoleConnecte() {
        return utilisateurConnecte == null ? null : utilisateurConnecte.getLibelleRole();
    }

    /**
     * @return l'id du rôle de l'utilisateur connecté (0 si personne)
     */
    public static int getIdRoleConnecte() {
        return utilisateurConnecte == null ? 0 : utilisateurConnecte.getIdRole();
    }

    /**
     * Déconnecte l'utilisateur
     */
    public static void deconnecter() {
        utilisateurConnecte = null;
    }

    /**
     * @return la liste de tous les utilisateurs
     */
    public static List<Utilisateur> getTousLesUtilisateurs() {
        List<Utilisateur> listeUsers = new ArrayList<>();
        String sql = "SELECT u.idUser, u.nomUser, u.prenomUser, u.login, u.mdp, u.idrole, r.libelle "
                   + "FROM user u "
                   + "INNER JOIN role r ON u.idrole = r.idrole "
                   + "ORDER BY u.idUser ASC";
        try {
            Connection con = AccesBd.getInstance();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                listeUsers.add(new Utilisateur(
                    rs.getInt("idUser"),
                    rs.getString("nomUser"),
                    rs.getString("prenomUser"),
                    rs.getString("login"),
                    rs.getString("mdp"),
                    rs.getInt("idrole"),
                    rs.getString("libelle")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listeUsers;
    }

    /**
     * Ajout d'un utilisateur
     * @param u
     * @return
     */
    public static boolean ajouterUtilisateur(Utilisateur u) {
        String sql = "INSERT INTO user (nomUser, prenomUser, login, mdp, idrole) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = AccesBd.getInstance().prepareStatement(sql)) {
            ps.setString(1, u.getNomUser());
            ps.setString(2, u.getPrenomUser());
            ps.setString(3, u.getLogin());
            ps.setString(4, u.getMdp());
            ps.setInt(5, u.getIdRole());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Supprimer un utilisateur en bdd
     * @param idUser
     *      Choix de l'idUser a supprimer
     * @return
     */
    public static boolean supprimerUtilisateur(int idUser) {
        String sql = "DELETE FROM user WHERE idUser = ?";
        try (PreparedStatement ps = AccesBd.getInstance().prepareStatement(sql)) {
            ps.setInt(1, idUser);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Méthode permettant de modifier les informations d'un utilisateur en bdd
     * @param u
     *      Attend en paramètre les informations d'utilisateur
     * @return
     */
    public static boolean modifierUtilisateur(Utilisateur u) {
        String sql = "UPDATE user SET nomUser = ?, prenomUser = ?, login = ?, mdp = ?, idrole = ? WHERE idUser = ?";
        try (PreparedStatement ps = AccesBd.getInstance().prepareStatement(sql)) {
            ps.setString(1, u.getNomUser());
            ps.setString(2, u.getPrenomUser());
            ps.setString(3, u.getLogin());
            ps.setString(4, u.getMdp());
            ps.setInt(5, u.getIdRole());
            ps.setInt(6, u.getIdUser());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}