package basketcopie;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Statistique {
	String idStat;
	Joueur idJoueur;
	int tdJeu;
	int point;
	int rebonds;
	int passe;
	Matchs idMatch;
	
	public String getIdStat() {
		return idStat;
	}
	public void setIdStat(String idStat) {
		this.idStat = idStat;
	}
	public Joueur getIdJoueur() {
		return idJoueur;
	}
	public void setIdJoueur(Joueur idJoueur) {
		this.idJoueur = idJoueur;
	}
	public int getTdJeu() {
		return tdJeu;
	}
	public void setTdJeu(int tdJeu) {
		this.tdJeu = tdJeu;
	}
	public int getPoint() {
		return point;
	}
	public void setPoint(int point) {
		this.point = point;
	}
	public int getRebonds() {
		return rebonds;
	}
	public void setRebonds(int rebonds) {
		this.rebonds = rebonds;
	}
	public int getPasse() {
		return passe;
	}
	public void setPasse(int passe) {
		this.passe = passe;
	}
	public Matchs getIdMatch() {
		return idMatch;
	}
	public void setIdMatch(Matchs idMatch) {
		this.idMatch = idMatch;
	}
	public Statistique(String idStat, Joueur idJoueur, int tdJeu, int point, int rebonds, int passe, Matchs idMatch) {
		super();
		this.idStat = idStat;
		this.idJoueur = idJoueur;
		this.tdJeu = tdJeu;
		this.point = point;
		this.rebonds = rebonds;
		this.passe = passe;
		this.idMatch = idMatch;
	}
	@Override
    public String toString() {
        return "Statistique [idStat=" + idStat + ", idJoueur=" + idJoueur + ", tdJeu=" + tdJeu + ", point=" + point
                + ", rebonds=" + rebonds + ", passe=" + passe + ", idMatch=" + idMatch + "]";
    }

	/**
     * Récupère toutes les statistiques de la base de données, triées par date de match
     * décroissante puis par points décroissants
     * Chaque ligne contient : match, joueur, minutes, points, rebonds, passes
     * @return la liste des lignes (vide s'il n'y en a pas ou en cas d'erreur)
     */
    public static List<Object[]> getToutesLesStats() {
        List<Object[]> lignes = new ArrayList<>();
        String sql = "SELECT m.adversaire, m.date, j.prenom, j.nom, s.tdJeu, s.point, s.rebonds, s.passe "
                   + "FROM statistique s "
                   + "INNER JOIN joueur j ON s.idJoueur = j.idJoueur "
                   + "INNER JOIN matchs m ON s.idMatch = m.idMatch "
                   + "ORDER BY m.date DESC, s.point DESC";
        try {
            Connection con = AccesBd.getInstance();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                String match = "vs " + rs.getString("adversaire") + " (" + rs.getDate("date") + ")";
                String joueur = rs.getString("prenom") + " " + rs.getString("nom");
                lignes.add(new Object[] {
                    match,
                    joueur,
                    rs.getInt("tdJeu") + " min",
                    rs.getInt("point"),
                    rs.getInt("rebonds"),
                    rs.getInt("passe")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lignes;
    }

    /**
     * Calcule les moyennes de chaque joueur, triées par moyenne de points décroissante.
     * Chaque ligne contient : joueur, nombre de matchs, minutes, points, rebonds, passes (moyennes).
     * @return la liste des lignes (vide s'il n'y en a pas ou en cas d'erreur)
     */
    public static List<Object[]> getMoyennesParJoueur() {
        List<Object[]> lignes = new ArrayList<>();
        String sql = "SELECT j.prenom, j.nom, COUNT(s.idMatch) AS nbMatchs, "
                   + "ROUND(AVG(s.tdJeu), 1) AS moyMin, "
                   + "ROUND(AVG(s.point), 1) AS moyPts, "
                   + "ROUND(AVG(s.rebonds), 1) AS moyReb, "
                   + "ROUND(AVG(s.passe), 1) AS moyPas "
                   + "FROM statistique s "
                   + "INNER JOIN joueur j ON s.idJoueur = j.idJoueur "
                   + "GROUP BY j.idJoueur, j.prenom, j.nom "
                   + "ORDER BY moyPts DESC";
        try {
            Connection con = AccesBd.getInstance();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                String joueur = rs.getString("prenom") + " " + rs.getString("nom");
                lignes.add(new Object[] {
                    joueur,
                    rs.getInt("nbMatchs"),
                    rs.getDouble("moyMin") + " min",
                    rs.getDouble("moyPts"),
                    rs.getDouble("moyReb"),
                    rs.getDouble("moyPas")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lignes;
    }

    /**
     * Récupère le joueur le plus efficace de chaque match
     * L'efficacité se calcule avec (points + rebonds + passes) / minutes jouées
     * Chaque ligne contient : match, joueur, statistiques, efficacité
     * @return la liste des lignes (vide s'il n'y en a pas ou en cas d'erreur)
     */
    public static List<Object[]> getMeilleurJoueurParMatch() {
        List<Object[]> lignes = new ArrayList<>();
        String sql = "SELECT s.idMatch, m.adversaire, m.date, j.prenom, j.nom, s.point, s.rebonds, s.passe, "
                   + "ROUND(((s.point + s.rebonds + s.passe) / NULLIF(s.tdJeu, 0)), 2) AS efficacite "
                   + "FROM statistique s "
                   + "INNER JOIN joueur j ON s.idJoueur = j.idJoueur "
                   + "INNER JOIN matchs m ON s.idMatch = m.idMatch "
                   + "ORDER BY s.idMatch ASC, efficacite DESC";
        try {
            Connection con = AccesBd.getInstance();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            int matchPrecedent = -1;
            while (rs.next()) {
                int idMatch = rs.getInt("idMatch");
                if (idMatch != matchPrecedent) {
                    String match = "vs " + rs.getString("adversaire") + " (" + rs.getDate("date") + ")";
                    String joueur = rs.getString("prenom") + " " + rs.getString("nom");
                    String ligneStats = rs.getInt("point") + " pts / " + rs.getInt("rebonds") + " reb / " + rs.getInt("passe") + " pas";
                    lignes.add(new Object[] {
                        match,
                        joueur,
                        ligneStats,
                        rs.getDouble("efficacite")
                    });
                    matchPrecedent = idMatch;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lignes;
    }
}