package basketcopie;

import java.sql.*;
import java.util.List;

public class InsertionBDD {
	/**
     * Insère une liste de joueurs dans la table joueur
     * Les joueurs déjà présents sont ignorés
     * @param cn connexion à la base de données
     * @param joueurs liste des joueurs à insérer
     * @throws SQLException si une requête échoue
     */
    public static void insererJoueurs(Connection cn, List<Joueur> joueurs) throws SQLException {
        String sql = "INSERT IGNORE INTO joueur (idJoueur, nom, prenom, age, poid, taille) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            for (Joueur j : joueurs) {
                ps.setInt(1, j.getIdJoueur());
                ps.setString(2, j.getNom());
                ps.setString(3, j.getPrenom());
                ps.setInt(4, j.getAge());
                ps.setInt(5, j.getPoid());
                ps.setInt(6, j.getTaille());
                ps.executeUpdate();
            }
        }
    }
    
    /**
     * Insère une liste de matchs dans la table matchs.
     * Le résultat est mis à 'V' et l'écart de score à '+0' par défaut
     * le lieu est 'E' s'il n'est pas renseigné.
     * @param cn connexion à la base de données
     * @param matchs liste des matchs à insérer
     * @throws SQLException si une requête échoue
     */
    public static void insererMatchs(Connection cn, List<Matchs> matchs) throws SQLException {
        String sql = "INSERT IGNORE INTO matchs (idMatch, adversaire, date, idLieu, idResultat, diffScore) VALUES (?, ?, ?, ?, 'V', '+0')";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            for (Matchs m : matchs) {
                ps.setInt(1, m.getIdMatch());
                ps.setString(2, m.getAdversaire());
                ps.setDate(3, java.sql.Date.valueOf(m.getDate())); 
                ps.setString(4, m.getIdLieu() != null ? m.getIdLieu().getIdLieu() : "E");
                ps.executeUpdate();
            }
        }
    }
    
    /**
     * Insère une liste de statistiques dans la table statistique
     * Les statistiques déjà présentes sont ignorées
     * @param cn connexion à la base de données
     * @param stats liste des statistiques à insérer
     * @throws SQLException si une requête échoue
     */
    public static void insererStatistiques(Connection cn, List<Statistique> stats) throws SQLException {
        String sql = "INSERT IGNORE INTO statistique (idStat, idJoueur, tdJeu, point, rebonds, passe, idMatch) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            for (Statistique s : stats) {
                ps.setString(1, s.getIdStat());
                ps.setInt(2, s.getIdJoueur().getIdJoueur());
                ps.setInt(3, s.getTdJeu());
                ps.setInt(4, s.getPoint());
                ps.setInt(5, s.getRebonds());
                ps.setInt(6, s.getPasse());
                ps.setInt(7, s.getIdMatch().getIdMatch());
                ps.executeUpdate();
            }
        }
    }
}