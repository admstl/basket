package Interface;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

import basketcopie.Login;

public class AccueilView {

    private JFrame frame;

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
                    AccueilView window = new AccueilView();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public AccueilView() {
        initialize();
    }

    /**
     * Initialize the contents of the frame.
     * @wbp.parser.entryPoint
     */
    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Gestion d'équipe - SPURS");
        frame.setBounds(100, 100, 500, 480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setLayout(new BorderLayout(0, 0));

        // --- EN-TÊTE (Titre) ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.BLACK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        frame.getContentPane().add(headerPanel, BorderLayout.NORTH);

        JLabel lblTitle = new JLabel("SPURS BASKETBALL");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(lblTitle);

        // --- CENTRE (Boutons) ---
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(245, 245, 245));
        frame.getContentPane().add(centerPanel, BorderLayout.CENTER);

        GridBagLayout gbl_centerPanel = new GridBagLayout();
        centerPanel.setLayout(gbl_centerPanel);

        JLabel lblNewLabel = new JLabel("Connecté en tant que : " + Login.roleConnecte);
        GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
        gbc_lblNewLabel.insets = new Insets(0, 0, 10, 0);
        gbc_lblNewLabel.gridx = 0;
        gbc_lblNewLabel.gridy = 0;
        centerPanel.add(lblNewLabel, gbc_lblNewLabel);

        // -- Bouton Joueur --
        JButton btnJoueur = new JButton("Gestion des Joueurs");
        btnJoueur.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnJoueur.setPreferredSize(new Dimension(220, 42));
        btnJoueur.setBackground(new Color(192, 192, 192));
        btnJoueur.setFocusPainted(false);
        btnJoueur.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnJoueur.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JoueurView.main(null);
                frame.dispose();
            }
        });
        GridBagConstraints gbc_btnJoueur = new GridBagConstraints();
        gbc_btnJoueur.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnJoueur.insets = new Insets(8, 0, 8, 0);
        gbc_btnJoueur.gridx = 0;
        gbc_btnJoueur.gridy = 1;
        centerPanel.add(btnJoueur, gbc_btnJoueur);

        // -- Bouton Match --
        JButton btnMatch = new JButton("Gestion des Matchs");
        btnMatch.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnMatch.setPreferredSize(new Dimension(220, 42));
        btnMatch.setBackground(new Color(192, 192, 192));
        btnMatch.setFocusPainted(false);
        btnMatch.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnMatch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                MatchView.main(null);
                frame.dispose();
            }
        });
        GridBagConstraints gbc_btnMatch = new GridBagConstraints();
        gbc_btnMatch.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnMatch.insets = new Insets(8, 0, 8, 0);
        gbc_btnMatch.gridx = 0;
        gbc_btnMatch.gridy = 2;
        centerPanel.add(btnMatch, gbc_btnMatch);

        // -- Bouton Stats --
        JButton btnStats = new JButton("Statistiques");
        btnStats.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnStats.setPreferredSize(new Dimension(220, 42));
        btnStats.setBackground(new Color(192, 192, 192));
        btnStats.setFocusPainted(false);
        btnStats.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnStats.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                StatsView.main(null);
                frame.dispose();
            }
        });
        GridBagConstraints gbc_btnStats = new GridBagConstraints();
        gbc_btnStats.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnStats.insets = new Insets(8, 0, 8, 0);
        gbc_btnStats.gridx = 0;
        gbc_btnStats.gridy = 3;
        centerPanel.add(btnStats, gbc_btnStats);

        // -- Bouton Utilisateur --
        JButton btnUtilisateur = new JButton("Gestion des Utilisateurs");
        if (Login. =! "Super administrateur") {
        	
        }
        btnUtilisateur.setVisible("Super administrateur".equals(Login.roleConnecte));
        btnUtilisateur.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnUtilisateur.setPreferredSize(new Dimension(220, 42));
        btnUtilisateur.setBackground(new Color(192, 192, 192));
        btnUtilisateur.setFocusPainted(false);
        btnUtilisateur.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnUtilisateur.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Décommente les 2 lignes ci-dessous une fois ta page UtilisateurView créée :
                UtilisateurView.main(null);
                frame.dispose();
            }
        });
        GridBagConstraints gbc_btnUtilisateur = new GridBagConstraints();
        gbc_btnUtilisateur.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnUtilisateur.insets = new Insets(8, 0, 8, 0);
        gbc_btnUtilisateur.gridx = 0;
        gbc_btnUtilisateur.gridy = 4;
        centerPanel.add(btnUtilisateur, gbc_btnUtilisateur);

        // -- Bouton Quitter --
        JButton btnQuitter = new JButton("Quitter");
        btnQuitter.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnQuitter.setPreferredSize(new Dimension(220, 42));
        btnQuitter.setBackground(new Color(192, 192, 192));
        btnQuitter.setFocusPainted(false);
        btnQuitter.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnQuitter.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        GridBagConstraints gbc_btnQuitter = new GridBagConstraints();
        gbc_btnQuitter.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnQuitter.insets = new Insets(8, 0, 8, 0);
        gbc_btnQuitter.gridx = 0;
        gbc_btnQuitter.gridy = 5;
        centerPanel.add(btnQuitter, gbc_btnQuitter);
    }
}