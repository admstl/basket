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
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.filechooser.FileNameExtensionFilter;

import basketcopie.Lieu;
import basketcopie.Matchs;
import basketcopie.Resultat;

public class AjoutMatchView {

    private JFrame frame;
    private JTextField txtAdversaire;
    private JTextField txtDate;
    private JComboBox<String> cbLieu;
    private JComboBox<String> cbResultat;
    private JTextField txtDiffScore;
    private JLabel lblNomFichier;
    private File fichierXml = null;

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
                    AjoutMatchView window = new AjoutMatchView();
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
    public AjoutMatchView() {
        initialize();
    }

    /**
     * Initialize the contents of the frame.
     * @wbp.parser.entryPoint
     */
    private void initialize() {
        frame = new JFrame();
        frame.setTitle("SPURS - Ajouter un match");
        frame.setBounds(100, 100, 520, 490);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setLayout(new BorderLayout(0, 0));

        // --- EN-TÊTE ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.BLACK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        frame.getContentPane().add(headerPanel, BorderLayout.NORTH);

        JLabel lblTitle = new JLabel("AJOUTER UN MATCH");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(lblTitle);

        // --- CENTRE (Formulaire + Import XML) ---
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(245, 245, 245));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        frame.getContentPane().add(centerPanel, BorderLayout.CENTER);
        centerPanel.setLayout(new GridBagLayout());

        // 1. Adversaire
        JLabel lblAdversaire = new JLabel("Adversaire :");
        lblAdversaire.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblAdversaire = new GridBagConstraints();
        gbc_lblAdversaire.anchor = GridBagConstraints.EAST;
        gbc_lblAdversaire.insets = new Insets(0, 0, 12, 10);
        gbc_lblAdversaire.gridx = 0;
        gbc_lblAdversaire.gridy = 0;
        centerPanel.add(lblAdversaire, gbc_lblAdversaire);

        txtAdversaire = new JTextField();
        txtAdversaire.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtAdversaire.setPreferredSize(new Dimension(210, 30));
        GridBagConstraints gbc_txtAdversaire = new GridBagConstraints();
        gbc_txtAdversaire.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtAdversaire.insets = new Insets(0, 0, 12, 0);
        gbc_txtAdversaire.gridx = 1;
        gbc_txtAdversaire.gridy = 0;
        centerPanel.add(txtAdversaire, gbc_txtAdversaire);

        // 2. Date
        JLabel lblDate = new JLabel("Date (AAAA-MM-JJ) :");
        lblDate.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblDate = new GridBagConstraints();
        gbc_lblDate.anchor = GridBagConstraints.EAST;
        gbc_lblDate.insets = new Insets(0, 0, 12, 10);
        gbc_lblDate.gridx = 0;
        gbc_lblDate.gridy = 1;
        centerPanel.add(lblDate, gbc_lblDate);

        txtDate = new JTextField();
        txtDate.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtDate.setPreferredSize(new Dimension(210, 30));
        GridBagConstraints gbc_txtDate = new GridBagConstraints();
        gbc_txtDate.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtDate.insets = new Insets(0, 0, 12, 0);
        gbc_txtDate.gridx = 1;
        gbc_txtDate.gridy = 1;
        centerPanel.add(txtDate, gbc_txtDate);

        // 3. Lieu (Clé étrangère I / E)
        JLabel lblLieu = new JLabel("Lieu :");
        lblLieu.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblLieu = new GridBagConstraints();
        gbc_lblLieu.anchor = GridBagConstraints.EAST;
        gbc_lblLieu.insets = new Insets(0, 0, 12, 10);
        gbc_lblLieu.gridx = 0;
        gbc_lblLieu.gridy = 2;
        centerPanel.add(lblLieu, gbc_lblLieu);

        cbLieu = new JComboBox<String>();
        cbLieu.setModel(new DefaultComboBoxModel<String>(new String[] { "I - Intérieur", "E - Extérieur" }));
        cbLieu.setFont(new Font("SansSerif", Font.PLAIN, 13));
        cbLieu.setPreferredSize(new Dimension(210, 30));
        GridBagConstraints gbc_cbLieu = new GridBagConstraints();
        gbc_cbLieu.fill = GridBagConstraints.HORIZONTAL;
        gbc_cbLieu.insets = new Insets(0, 0, 12, 0);
        gbc_cbLieu.gridx = 1;
        gbc_cbLieu.gridy = 2;
        centerPanel.add(cbLieu, gbc_cbLieu);

        // 4. Résultat (Clé étrangère V / D)
        JLabel lblResultat = new JLabel("Résultat :");
        lblResultat.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblResultat = new GridBagConstraints();
        gbc_lblResultat.anchor = GridBagConstraints.EAST;
        gbc_lblResultat.insets = new Insets(0, 0, 12, 10);
        gbc_lblResultat.gridx = 0;
        gbc_lblResultat.gridy = 3;
        centerPanel.add(lblResultat, gbc_lblResultat);

        cbResultat = new JComboBox<String>();
        cbResultat.setModel(new DefaultComboBoxModel<String>(new String[] { "V - Victoire", "D - Défaite" }));
        cbResultat.setFont(new Font("SansSerif", Font.PLAIN, 13));
        cbResultat.setPreferredSize(new Dimension(210, 30));
        GridBagConstraints gbc_cbResultat = new GridBagConstraints();
        gbc_cbResultat.fill = GridBagConstraints.HORIZONTAL;
        gbc_cbResultat.insets = new Insets(0, 0, 12, 0);
        gbc_cbResultat.gridx = 1;
        gbc_cbResultat.gridy = 3;
        centerPanel.add(cbResultat, gbc_cbResultat);

        // 5. Différence de score
        JLabel lblDiffScore = new JLabel("Différence score :");
        lblDiffScore.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblDiffScore = new GridBagConstraints();
        gbc_lblDiffScore.anchor = GridBagConstraints.EAST;
        gbc_lblDiffScore.insets = new Insets(0, 0, 15, 10);
        gbc_lblDiffScore.gridx = 0;
        gbc_lblDiffScore.gridy = 4;
        centerPanel.add(lblDiffScore, gbc_lblDiffScore);

        txtDiffScore = new JTextField();
        txtDiffScore.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtDiffScore.setPreferredSize(new Dimension(210, 30));
        GridBagConstraints gbc_txtDiffScore = new GridBagConstraints();
        gbc_txtDiffScore.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtDiffScore.insets = new Insets(0, 0, 15, 0);
        gbc_txtDiffScore.gridx = 1;
        gbc_txtDiffScore.gridy = 4;
        centerPanel.add(txtDiffScore, gbc_txtDiffScore);

        // 6. Pièce jointe XML
        JLabel lblXml = new JLabel("Fichier XML :");
        lblXml.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblXml = new GridBagConstraints();
        gbc_lblXml.anchor = GridBagConstraints.EAST;
        gbc_lblXml.insets = new Insets(0, 0, 5, 10);
        gbc_lblXml.gridx = 0;
        gbc_lblXml.gridy = 5;
        centerPanel.add(lblXml, gbc_lblXml);

        JButton btnParcourir = new JButton("Joindre un fichier XML...");
        btnParcourir.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnParcourir.setPreferredSize(new Dimension(210, 32));
        btnParcourir.setBackground(new Color(220, 220, 220));
        btnParcourir.setFocusPainted(false);
        btnParcourir.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnParcourir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setDialogTitle("Sélectionner le fichier XML du match");
                fileChooser.setFileFilter(new FileNameExtensionFilter("Fichiers XML (*.xml)", "xml"));

                int choix = fileChooser.showOpenDialog(frame);
                if (choix == JFileChooser.APPROVE_OPTION) {
                    fichierXml = fileChooser.getSelectedFile();
                    lblNomFichier.setText(fichierXml.getName());
                    lblNomFichier.setForeground(new Color(0, 128, 0));
                }
            }
        });
        GridBagConstraints gbc_btnParcourir = new GridBagConstraints();
        gbc_btnParcourir.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnParcourir.insets = new Insets(0, 0, 5, 0);
        gbc_btnParcourir.gridx = 1;
        gbc_btnParcourir.gridy = 5;
        centerPanel.add(btnParcourir, gbc_btnParcourir);

        // Nom du fichier sélectionné
        lblNomFichier = new JLabel("Aucun fichier sélectionné");
        lblNomFichier.setFont(new Font("SansSerif", Font.ITALIC, 11));
        lblNomFichier.setForeground(Color.GRAY);
        GridBagConstraints gbc_lblNomFichier = new GridBagConstraints();
        gbc_lblNomFichier.anchor = GridBagConstraints.WEST;
        gbc_lblNomFichier.gridx = 1;
        gbc_lblNomFichier.gridy = 6;
        centerPanel.add(lblNomFichier, gbc_lblNomFichier);

        // --- BAS (Boutons) ---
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
                MatchView.main(null);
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
                String adversaire = txtAdversaire.getText().trim();
                String dateStr = txtDate.getText().trim();
                String diffScore = txtDiffScore.getText().trim();

                if (adversaire.isEmpty() || dateStr.isEmpty() || diffScore.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs du match.", "Champs manquants", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (fichierXml == null) {
                    JOptionPane.showMessageDialog(frame, "Veuillez joindre un fichier XML.", "Fichier manquant", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                try {
                    LocalDate date = LocalDate.parse(dateStr);

                    String choixLieu = cbLieu.getSelectedItem().toString();
                    Lieu lieu = new Lieu(choixLieu.substring(0, 1), choixLieu.substring(4));

                    String choixRes = cbResultat.getSelectedItem().toString();
                    Resultat resultat = new Resultat(choixRes.substring(0, 1), choixRes.substring(4));

                    Matchs nouveauMatch = new Matchs(adversaire, date, lieu, resultat, diffScore);

                    if (Matchs.ajouterMatch(nouveauMatch)) {
                        Matchs.importerStatsXml(fichierXml, nouveauMatch.getIdMatch());
                        JOptionPane.showMessageDialog(frame, "Match n°" + nouveauMatch.getIdMatch() + " et statistiques XML enregistrés !");
                        MatchView.main(null);
                        frame.dispose();
                    } else {
                        JOptionPane.showMessageDialog(frame, "Erreur lors de l'enregistrement en base.", "Erreur BDD", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(frame, "La date doit être au format AAAA-MM-JJ (ex: 2026-11-30).", "Date invalide", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        footerPanel.add(btnEnregistrer);
    }
}