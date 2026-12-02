package Interface;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;

import basketcopie.AccesBd;
import basketcopie.Matchs;

public class DetailMatchView {

    private JFrame frame;
    private Matchs matchActuel;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    DetailMatchView window = new DetailMatchView();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Constructeur par défaut (pour WindowBuilder).
     */
    public DetailMatchView() {
        initialize();
    }

    /**
     * Constructeur appelé depuis MatchView avec le match sélectionné.
     */
    public DetailMatchView(Matchs m) {
        this.matchActuel = m;
        initialize();
        this.frame.setVisible(true);
    }

    /**
     * Initialize the contents of the frame.
     * @wbp.parser.entryPoint
     */
    private void initialize() {
        frame = new JFrame();
        String titreFenetre = (matchActuel != null)
                ? "Détails : Spurs vs " + matchActuel.getAdversaire()
                : "Détails du match";
        frame.setTitle(titreFenetre);
        frame.setBounds(100, 100, 620, 480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setLayout(new BorderLayout(0, 0));

        // --- EN-TÊTE ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.BLACK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        frame.getContentPane().add(headerPanel, BorderLayout.NORTH);

        JLabel lblTitle = new JLabel("FEUILLE DE MATCH");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        headerPanel.add(lblTitle);

        // --- CENTRE (Infos du match en haut + Tableau des stats en bas) ---
        JPanel centerPanel = new JPanel(new BorderLayout(0, 15));
        centerPanel.setBackground(new Color(245, 245, 245));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 15, 30));
        frame.getContentPane().add(centerPanel, BorderLayout.CENTER);

        // 1. Bloc Informations générales du match
        JPanel infoPanel = new JPanel(new GridLayout(3, 4, 10, 8));
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));

        String adversaire = (matchActuel != null) ? matchActuel.getAdversaire() : "-";
        String date = (matchActuel != null && matchActuel.getDate() != null) ? matchActuel.getDate().toString() : "-";
        String lieu = (matchActuel != null && matchActuel.getIdLieu() != null) ? matchActuel.getIdLieu().getLibelle() : "-";
        String resultat = (matchActuel != null && matchActuel.getIdResultat() != null) ? matchActuel.getIdResultat().getLibelle() : "-";
        String diffScore = (matchActuel != null) ? matchActuel.getDiffScore() : "-";

        ajouterInfo(infoPanel, "Adversaire :", adversaire);
        ajouterInfo(infoPanel, "Date :", date);
        ajouterInfo(infoPanel, "Lieu :", lieu);
        ajouterInfo(infoPanel, "Résultat :", resultat);
        ajouterInfo(infoPanel, "Écart :", diffScore);
        ajouterInfo(infoPanel, "", "");

        centerPanel.add(infoPanel, BorderLayout.NORTH);

        // 2. Tableau des statistiques des joueurs sur ce match
        String[] colonnes = { "Joueur", "Temps de jeu (min)", "Points", "Rebonds", "Passes" };
        DefaultTableModel tableModel = new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Empêche la modification des cellules
            }
        };

        if (matchActuel != null) {
            chargerStatsMatch(tableModel, matchActuel.getIdMatch());
        }

        JTable tableStats = new JTable(tableModel);
        tableStats.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tableStats.setRowHeight(25);
        tableStats.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(tableStats);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        // --- BAS (Bouton Retour) ---
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        footerPanel.setBackground(new Color(245, 245, 245));
        frame.getContentPane().add(footerPanel, BorderLayout.SOUTH);

        JButton btnRetour = new JButton("Retour à la liste");
        btnRetour.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnRetour.setPreferredSize(new Dimension(150, 35));
        btnRetour.setBackground(new Color(192, 192, 192));
        btnRetour.setFocusPainted(false);
        btnRetour.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRetour.addActionListener(e -> {
            MatchView.main(null);
            frame.dispose();
        });
        footerPanel.add(btnRetour);
    }

    private void ajouterInfo(JPanel panel, String titre, String valeur) {
        JLabel lblTitre = new JLabel(titre);
        lblTitre.setFont(new Font("Arial", Font.BOLD, 13));
        lblTitre.setHorizontalAlignment(SwingConstants.RIGHT);

        JLabel lblValeur = new JLabel(valeur);
        lblValeur.setFont(new Font("Arial", Font.PLAIN, 13));

        panel.add(lblTitre);
        panel.add(lblValeur);
    }

    private void chargerStatsMatch(DefaultTableModel model, int idMatch) {
        String sql = "SELECT j.prenom, j.nom, s.tdJeu, s.point, s.rebonds, s.passe "
                   + "FROM statistique s "
                   + "INNER JOIN joueur j ON s.idJoueur = j.idJoueur "
                   + "WHERE s.idMatch = ?";
        try (PreparedStatement ps = AccesBd.getInstance().prepareStatement(sql)) {
            ps.setInt(1, idMatch);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String nomComplet = rs.getString("prenom") + " " + rs.getString("nom");
                int tdJeu = rs.getInt("tdJeu");
                int points = rs.getInt("point");
                int rebonds = rs.getInt("rebonds");
                int passes = rs.getInt("passe");

                model.addRow(new Object[] { nomComplet, tdJeu, points, rebonds, passes });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}