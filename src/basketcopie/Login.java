package basketcopie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import basketcopie.AccesBd;

public class Login {
    String login;
    String mdp;
    int role;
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
	public int getRole() {
		return role;
	}
	public void setRole(int role) {
		this.role = role;
	}
	public Login(String login, String mdp, int role) {
		super();
		this.login = login;
		this.mdp = mdp;
		this.role = role;
	}
	@Override
	public String toString() {
		return "Login [login=" + login + ", mdp=" + mdp + ", role=" + role + "]";
	}
	public static String roleConnecte = null;
	
	
	/**
	 * @param login
	 * 		login entrés de l'utilisateur
	 * @param mdp
	 * 		mdp entrés de l'utilisateur
	 * @return roleConnecte ou null
	 */
	public static String verifConnexion(String login, String mdp)
	{
		try {
			Connection con = AccesBd.getInstance();
			String query = "SELECT login, mdp, user.idrole, role.libelle FROM user INNER JOIN role ON user.idrole = role.idrole WHERE user.login = ? AND user.mdp = ?;";
			PreparedStatement requete = con.prepareStatement(query);
            requete.setString(1, login);
            requete.setString(2, mdp);
            ResultSet resultat = requete.executeQuery();
            
            if (resultat.next()) {
                roleConnecte = resultat.getString("libelle"); // On sauvegarde le libelle
                return roleConnecte;
            }
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}