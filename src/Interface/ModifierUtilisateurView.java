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
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

import basketcopie.Utilisateur;

public class ModifierUtilisateurView {

    private JFrame frame;
    private Utilisateur utilisateur;
    private JTextField txtNom;
    private JTextField txtPrenom;
    private JTextField txtLogin;
    private JPasswordField txtMdp;
    private JComboBox<String> cbRole;

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    ModifierUtilisateurView window = new ModifierUtilisateurView();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public ModifierUtilisateurView() {
        initialize();
    }

    public ModifierUtilisateurView(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
        initialize();
        remplirChamps();
        frame.setVisible(true);
    }

    /**
     * @wbp.parser.entryPoint
     */
    private void initialize() {
        frame = new JFrame();
        frame.setTitle("SPURS - Modifier un utilisateur");
        frame.setBounds(100, 100, 480, 430);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setLayout(new BorderLayout(0, 0));

        // --- EN-TÊTE ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.BLACK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        frame.getContentPane().add(headerPanel, BorderLayout.NORTH);

        JLabel lblTitle = new JLabel("MODIFIER UN COMPTE");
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
        txtNom.setPreferredSize(new Dimension(210, 30));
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
        txtPrenom.setPreferredSize(new Dimension(210, 30));
        GridBagConstraints gbc_txtPrenom = new GridBagConstraints();
        gbc_txtPrenom.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtPrenom.insets = new Insets(0, 0, 12, 0);
        gbc_txtPrenom.gridx = 1;
        gbc_txtPrenom.gridy = 1;
        centerPanel.add(txtPrenom, gbc_txtPrenom);

        // 3. Login
        JLabel lblLogin = new JLabel("Login :");
        lblLogin.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblLogin = new GridBagConstraints();
        gbc_lblLogin.anchor = GridBagConstraints.EAST;
        gbc_lblLogin.insets = new Insets(0, 0, 12, 10);
        gbc_lblLogin.gridx = 0;
        gbc_lblLogin.gridy = 2;
        centerPanel.add(lblLogin, gbc_lblLogin);

        txtLogin = new JTextField();
        txtLogin.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtLogin.setPreferredSize(new Dimension(210, 30));
        GridBagConstraints gbc_txtLogin = new GridBagConstraints();
        gbc_txtLogin.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtLogin.insets = new Insets(0, 0, 12, 0);
        gbc_txtLogin.gridx = 1;
        gbc_txtLogin.gridy = 2;
        centerPanel.add(txtLogin, gbc_txtLogin);

        // 4. Mot de passe
        JLabel lblMdp = new JLabel("Mot de passe :");
        lblMdp.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblMdp = new GridBagConstraints();
        gbc_lblMdp.anchor = GridBagConstraints.EAST;
        gbc_lblMdp.insets = new Insets(0, 0, 12, 10);
        gbc_lblMdp.gridx = 0;
        gbc_lblMdp.gridy = 3;
        centerPanel.add(lblMdp, gbc_lblMdp);

        txtMdp = new JPasswordField();
        txtMdp.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtMdp.setPreferredSize(new Dimension(210, 30));
        GridBagConstraints gbc_txtMdp = new GridBagConstraints();
        gbc_txtMdp.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtMdp.insets = new Insets(0, 0, 12, 0);
        gbc_txtMdp.gridx = 1;
        gbc_txtMdp.gridy = 3;
        centerPanel.add(txtMdp, gbc_txtMdp);

        // 5. Rôle (Tous les niveaux : 1, 2, 3)
        JLabel lblRole = new JLabel("Rôle :");
        lblRole.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblRole = new GridBagConstraints();
        gbc_lblRole.anchor = GridBagConstraints.EAST;
        gbc_lblRole.insets = new Insets(0, 0, 0, 10);
        gbc_lblRole.gridx = 0;
        gbc_lblRole.gridy = 4;
        centerPanel.add(lblRole, gbc_lblRole);

        cbRole = new JComboBox<String>();
        cbRole.setModel(new DefaultComboBoxModel<String>(new String[] {
            "1 - Super administrateur",
            "2 - Statisticien",
            "3 - Consultation"
        }));
        cbRole.setFont(new Font("SansSerif", Font.PLAIN, 13));
        cbRole.setPreferredSize(new Dimension(210, 30));
        GridBagConstraints gbc_cbRole = new GridBagConstraints();
        gbc_cbRole.fill = GridBagConstraints.HORIZONTAL;
        gbc_cbRole.gridx = 1;
        gbc_cbRole.gridy = 4;
        centerPanel.add(cbRole, gbc_cbRole);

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
                UtilisateurView.main(null);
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
                String login = txtLogin.getText().trim();
                String mdp = new String(txtMdp.getPassword()).trim();

                if (nom.isEmpty() || prenom.isEmpty() || login.isEmpty() || mdp.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs.", "Champs manquants", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (nom.length() > 32 || prenom.length() > 32 || login.length() > 32) {
                    JOptionPane.showMessageDialog(frame, "Le nom, le prénom et le login ne doivent pas dépasser 32 caractères.", "Texte trop long", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int idRole = Integer.parseInt(cbRole.getSelectedItem().toString().substring(0, 1));
                utilisateur.setNomUser(nom);
                utilisateur.setPrenomUser(prenom);
                utilisateur.setLogin(login);
                utilisateur.setMdp(mdp);
                utilisateur.setIdRole(idRole);

                if (Utilisateur.modifierUtilisateur(utilisateur)) {
                    JOptionPane.showMessageDialog(frame, "Compte modifié avec succès !");
                    UtilisateurView.main(null);
                    frame.dispose();
                } else {
                    JOptionPane.showMessageDialog(frame, "Erreur lors de la modification en base.", "Erreur BDD", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        footerPanel.add(btnEnregistrer);
    }

    private void remplirChamps() {
        if (utilisateur != null) {
            txtNom.setText(utilisateur.getNomUser());
            txtPrenom.setText(utilisateur.getPrenomUser());
            txtLogin.setText(utilisateur.getLogin());
            txtMdp.setText(utilisateur.getMdp());
            cbRole.setSelectedIndex(utilisateur.getIdRole() - 1);
        }
    }
}