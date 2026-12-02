package basketcopie;

import java.sql.*;
import java.util.List;

public class InsertionBDD {
    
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