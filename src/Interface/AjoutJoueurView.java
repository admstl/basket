package Interface;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

import basketcopie.Joueur;

public class AjoutJoueurView {

    private JFrame frame;
    private JTextField txtNom;
    private JTextField txtPrenom;
    private JTextField txtAge;
    private JTextField txtPoid;
    private JTextField txtTaille;

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AjoutJoueurView window = new AjoutJoueurView();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public AjoutJoueurView() {
        initialize();
    }

    /**
     * @wbp.parser.entryPoint
     */
    private void initialize() {
        frame = new JFrame();
        frame.setTitle("SPURS - Ajouter un joueur");
        frame.setBounds(100, 100, 480, 440);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setLayout(new BorderLayout(0, 0));

        // --- EN-TÊTE ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.BLACK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        frame.getContentPane().add(headerPanel, BorderLayout.NORTH);

        JLabel lblTitle = new JLabel("AJOUTER UN JOUEUR");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(lblTitle);

        // --- CENTRE ---
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(245, 245, 245));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        frame.getContentPane().add(centerPanel, BorderLayout.CENTER);
        centerPanel.setLayout(new GridBagLayout());

        // 1. Nom
        JLabel lblNom = new JLabel("Nom :");
        lblNom.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblNom = new GridBagConstraints();
        gbc_lblNom.anchor = GridBagConstraints.EAST;
        gbc_lblNom.insets = new Insets(0, 0, 12, 10);
        gbc_lblNom.gridx = 0;
        gbc_lblNom.gridy = 0;
        centerPanel.add(lblNom, gbc_lblNom);

        txtNom = new JTextField();
        txtNom.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtNom.setPreferredSize(new Dimension(200, 30));
        GridBagConstraints gbc_txtNom = new GridBagConstraints();
        gbc_txtNom.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtNom.insets = new Insets(0, 0, 12, 0);
        gbc_txtNom.gridx = 1;
        gbc_txtNom.gridy = 0;
        centerPanel.add(txtNom, gbc_txtNom);

        // 2. Prénom
        JLabel lblPrenom = new JLabel("Prénom :");
        lblPrenom.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblPrenom = new GridBagConstraints();
        gbc_lblPrenom.anchor = GridBagConstraints.EAST;
        gbc_lblPrenom.insets = new Insets(0, 0, 12, 10);
        gbc_lblPrenom.gridx = 0;
        gbc_lblPrenom.gridy = 1;
        centerPanel.add(lblPrenom, gbc_lblPrenom);

        txtPrenom = new JTextField();
        txtPrenom.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtPrenom.setPreferredSize(new Dimension(200, 30));
        GridBagConstraints gbc_txtPrenom = new GridBagConstraints();
        gbc_txtPrenom.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtPrenom.insets = new Insets(0, 0, 12, 0);
        gbc_txtPrenom.gridx = 1;
        gbc_txtPrenom.gridy = 1;
        centerPanel.add(txtPrenom, gbc_txtPrenom);

        // 3. Âge
        JLabel lblAge = new JLabel("Âge :");
        lblAge.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblAge = new GridBagConstraints();
        gbc_lblAge.anchor = GridBagConstraints.EAST;
        gbc_lblAge.insets = new Insets(0, 0, 12, 10);
        gbc_lblAge.gridx = 0;
        gbc_lblAge.gridy = 2;
        centerPanel.add(lblAge, gbc_lblAge);

        txtAge = new JTextField();
        txtAge.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtAge.setPreferredSize(new Dimension(200, 30));
        GridBagConstraints gbc_txtAge = new GridBagConstraints();
        gbc_txtAge.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtAge.insets = new Insets(0, 0, 12, 0);
        gbc_txtAge.gridx = 1;
        gbc_txtAge.gridy = 2;
        centerPanel.add(txtAge, gbc_txtAge);

        // 4. Poids
        JLabel lblPoid = new JLabel("Poids (kg) :");
        lblPoid.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblPoid = new GridBagConstraints();
        gbc_lblPoid.anchor = GridBagConstraints.EAST;
        gbc_lblPoid.insets = new Insets(0, 0, 12, 10);
        gbc_lblPoid.gridx = 0;
        gbc_lblPoid.gridy = 3;
        centerPanel.add(lblPoid, gbc_lblPoid);

        txtPoid = new JTextField();
        txtPoid.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtPoid.setPreferredSize(new Dimension(200, 30));
        GridBagConstraints gbc_txtPoid = new GridBagConstraints();
        gbc_txtPoid.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtPoid.insets = new Insets(0, 0, 12, 0);
        gbc_txtPoid.gridx = 1;
        gbc_txtPoid.gridy = 3;
        centerPanel.add(txtPoid, gbc_txtPoid);

        // 5. Taille
        JLabel lblTaille = new JLabel("Taille (cm) :");
        lblTaille.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblTaille = new GridBagConstraints();
        gbc_lblTaille.anchor = GridBagConstraints.EAST;
        gbc_lblTaille.insets = new Insets(0, 0, 0, 10);
        gbc_lblTaille.gridx = 0;
        gbc_lblTaille.gridy = 4;
        centerPanel.add(lblTaille, gbc_lblTaille);

        txtTaille = new JTextField();
        txtTaille.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtTaille.setPreferredSize(new Dimension(200, 30));
        GridBagConstraints gbc_txtTaille = new GridBagConstraints();
        gbc_txtTaille.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtTaille.gridx = 1;
        gbc_txtTaille.gridy = 4;
        centerPanel.add(txtTaille, gbc_txtTaille);

        // --- BAS ---
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(245, 245, 245));
        footerPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        frame.getContentPane().add(footerPanel, BorderLayout.SOUTH);

        JButton btnRetour = new JButton("Retour");
        btnRetour.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnRetour.setPreferredSize(new Dimension(110, 35));
        btnRetour.setBackground(new Color(192, 192, 192));
        btnRetour.setFocusPainted(false);
        btnRetour.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRetour.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JoueurView.main(null);
                frame.dispose();
            }
        });
        footerPanel.add(btnRetour);

        JButton btnEnregistrer = new JButton("Enregistrer");
        btnEnregistrer.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnEnregistrer.setPreferredSize(new Dimension(110, 35));
        btnEnregistrer.setBackground(new Color(192, 192, 192));
        btnEnregistrer.setFocusPainted(false);
        btnEnregistrer.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnEnregistrer.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nom = txtNom.getText().trim();
                String prenom = txtPrenom.getText().trim();

                // 1. Vérification des champs vides
                if (nom.isEmpty() || prenom.isEmpty()
                        || txtAge.getText().trim().isEmpty()
                        || txtPoid.getText().trim().isEmpty()
                        || txtTaille.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs.", "Champs manquants", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // 2. Vérification de la longueur (VARCHAR(30) en BDD) et format texte
                if (nom.length() > 30 || prenom.length() > 30) {
                    JOptionPane.showMessageDialog(frame, "Le nom et le prénom ne doivent pas dépasser 30 caractères.", "Texte trop long", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (!nom.matches("[a-zA-ZÀ-ÿ\\s'-]+") || !prenom.matches("[a-zA-ZÀ-ÿ\\s'-]+")) {
                    JOptionPane.showMessageDialog(frame, "Le nom et le prénom ne doivent contenir que des lettres.", "Format invalide", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                try {
                    int age = Integer.parseInt(txtAge.getText().trim());
                    int poid = Integer.parseInt(txtPoid.getText().trim());
                    int taille = Integer.parseInt(txtTaille.getText().trim());

                    // 3. Vérification des valeurs cohérentes (> 0)
                    if (age <= 0 || poid <= 0 || taille <= 0) {
                        JOptionPane.showMessageDialog(frame, "L'âge, le poids et la taille doivent être strictement positifs.", "Valeurs invalides", JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    Joueur nouveauJoueur = new Joueur(nom, prenom, age, poid, taille);
                    if (Joueur.ajouterJoueur(nouveauJoueur)) {
                        JOptionPane.showMessageDialog(frame, "Joueur ajouté avec succès !");
                        JoueurView.main(null);
                        frame.dispose();
                    } else {
                        JOptionPane.showMessageDialog(frame, "Erreur lors de l'ajout en base.", "Erreur BDD", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "L'âge, le poids et la taille doivent être des nombres entiers.", "Format invalide", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        footerPanel.add(btnEnregistrer);
    }
}