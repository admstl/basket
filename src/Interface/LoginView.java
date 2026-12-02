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

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

import basketcopie.Utilisateur;

public class LoginView {

    private JFrame frame;
    private JTextField txtLogin;
    private JPasswordField txtMdp;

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
                    LoginView window = new LoginView();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public LoginView() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Connexion - SPURS");
        frame.setSize(420, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.getContentPane().setLayout(new BorderLayout(0, 0));

        // --- EN-TÊTE ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.BLACK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        frame.getContentPane().add(headerPanel, BorderLayout.NORTH);

        JLabel lblTitle = new JLabel("SPURS BASKETBALL");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(lblTitle);

        // --- CENTRE ---
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(245, 245, 245));
        centerPanel.setLayout(new GridBagLayout());
        frame.getContentPane().add(centerPanel, BorderLayout.CENTER);

        // Label Login
        JLabel lblLogin = new JLabel("Login");
        lblLogin.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbcLblLogin = new GridBagConstraints();
        gbcLblLogin.anchor = GridBagConstraints.WEST;
        gbcLblLogin.insets = new Insets(5, 0, 2, 0);
        gbcLblLogin.gridx = 0;
        gbcLblLogin.gridy = 0;
        centerPanel.add(lblLogin, gbcLblLogin);

        // Champ Login
        txtLogin = new JTextField();
        txtLogin.setPreferredSize(new Dimension(240, 32));
        GridBagConstraints gbcTxtLogin = new GridBagConstraints();
        gbcTxtLogin.fill = GridBagConstraints.HORIZONTAL;
        gbcTxtLogin.insets = new Insets(0, 0, 10, 0);
        gbcTxtLogin.gridx = 0;
        gbcTxtLogin.gridy = 1;
        centerPanel.add(txtLogin, gbcTxtLogin);

        // Label Mot de passe
        JLabel lblMdp = new JLabel("Mot de passe");
        lblMdp.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbcLblMdp = new GridBagConstraints();
        gbcLblMdp.anchor = GridBagConstraints.WEST;
        gbcLblMdp.insets = new Insets(5, 0, 2, 0);
        gbcLblMdp.gridx = 0;
        gbcLblMdp.gridy = 2;
        centerPanel.add(lblMdp, gbcLblMdp);

        // Champ Mot de passe
        txtMdp = new JPasswordField();
        txtMdp.setPreferredSize(new Dimension(240, 32));
        txtMdp.addActionListener(e -> seConnecter());
        GridBagConstraints gbcTxtMdp = new GridBagConstraints();
        gbcTxtMdp.fill = GridBagConstraints.HORIZONTAL;
        gbcTxtMdp.insets = new Insets(0, 0, 20, 0);
        gbcTxtMdp.gridx = 0;
        gbcTxtMdp.gridy = 3;
        centerPanel.add(txtMdp, gbcTxtMdp);

        // Bouton Connexion
        JButton btnConnexion = new JButton("Se connecter");
        btnConnexion.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnConnexion.setPreferredSize(new Dimension(220, 42));
        btnConnexion.setBackground(new Color(192, 192, 192));
        btnConnexion.setFocusPainted(false);
        btnConnexion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnConnexion.addActionListener(e -> seConnecter());
        GridBagConstraints gbcBtn = new GridBagConstraints();
        gbcBtn.fill = GridBagConstraints.HORIZONTAL;
        gbcBtn.insets = new Insets(5, 0, 5, 0);
        gbcBtn.gridx = 0;
        gbcBtn.gridy = 4;
        centerPanel.add(btnConnexion, gbcBtn);

        frame.getRootPane().setDefaultButton(btnConnexion);
    }

    /**
     * Vérifie le login / mdp avec Utilisateur.verifConnexion et ouvre l'accueil si c'est bon
     */
    private void seConnecter() {
        String login = txtLogin.getText().trim();
        String mdp = new String(txtMdp.getPassword());

        if (login.isEmpty() || mdp.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs.",
                    "Champs manquants", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (Utilisateur.verifConnexion(login, mdp)) {
            frame.dispose();
            AccueilView.main(null);
        } else {
            JOptionPane.showMessageDialog(frame, "Login ou mot de passe incorrect.",
                    "Échec de connexion", JOptionPane.ERROR_MESSAGE);
            txtMdp.setText("");
            txtMdp.requestFocus();
        }
    }
}