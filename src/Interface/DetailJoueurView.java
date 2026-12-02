package Interface;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.net.URL;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import basketcopie.Joueur;

public class DetailJoueurView {

    private JFrame frame;
    private Joueur joueurActuel;

    public DetailJoueurView(Joueur j) {
        this.joueurActuel = j;
        initialize();
        this.frame.setVisible(true);
    }

    /**
     * @wbp.parser.entryPoint
     */
    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Détails : " + joueurActuel.getPrenom() + " " + joueurActuel.getNom());
        frame.setBounds(100, 100, 550, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setLayout(new BorderLayout(0, 0));

        // --- EN-TÊTE ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.BLACK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        frame.getContentPane().add(headerPanel, BorderLayout.NORTH);

        JLabel lblTitle = new JLabel("PROFIL DU JOUEUR");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        headerPanel.add(lblTitle);

        // --- CENTRE (Gauche = Photo, Droite = Infos) ---
        JPanel centerPanel = new JPanel(new BorderLayout(20, 0));
        centerPanel.setBackground(new Color(245, 245, 245));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        frame.getContentPane().add(centerPanel, BorderLayout.CENTER);

        // 1. ZONE GAUCHE : La Photo
        JLabel lblPhoto = new JLabel();
        lblPhoto.setPreferredSize(new Dimension(150, 200));
        lblPhoto.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));
        lblPhoto.setHorizontalAlignment(SwingConstants.CENTER);

        // Chargement sécurisé depuis src/images/ (ex: /images/1.jpg)
        String cheminImage = joueurActuel.getIdJoueur() + ".jpg";
        URL imageUrl = getClass().getResource(cheminImage);

        if (imageUrl != null) {
            ImageIcon iconOriginal = new ImageIcon(imageUrl);
            Image imageRedimensionnee = iconOriginal.getImage().getScaledInstance(150, 200, Image.SCALE_SMOOTH);
            lblPhoto.setIcon(new ImageIcon(imageRedimensionnee));
        } else {
            lblPhoto.setText("Aucune photo");
            lblPhoto.setFont(new Font("Arial", Font.ITALIC, 12));
            lblPhoto.setForeground(Color.GRAY);
        }

        centerPanel.add(lblPhoto, BorderLayout.WEST);

        // 2. ZONE DROITE : Les Informations (5 lignes, 2 colonnes)
        JPanel infoPanel = new JPanel(new GridLayout(5, 2, 5, 10));
        infoPanel.setBackground(new Color(245, 245, 245));

        ajouterLigneInfo(infoPanel, "Prénom :", joueurActuel.getPrenom());
        ajouterLigneInfo(infoPanel, "Nom :", joueurActuel.getNom());
        ajouterLigneInfo(infoPanel, "Âge :", joueurActuel.getAge() + " ans");
        ajouterLigneInfo(infoPanel, "Taille :", joueurActuel.getTaille() + " cm");
        ajouterLigneInfo(infoPanel, "Poids :", joueurActuel.getPoid() + " kg");

        centerPanel.add(infoPanel, BorderLayout.CENTER);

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
            JoueurView.main(null);
            frame.dispose();
        });

        footerPanel.add(btnRetour);
    }

    private void ajouterLigneInfo(JPanel panel, String titre, String valeur) {
        JLabel lblTitre = new JLabel(titre);
        lblTitre.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitre.setHorizontalAlignment(SwingConstants.RIGHT);

        JLabel lblValeur = new JLabel("  " + valeur);
        lblValeur.setFont(new Font("Arial", Font.PLAIN, 14));

        panel.add(lblTitre);
        panel.add(lblValeur);
    }
}