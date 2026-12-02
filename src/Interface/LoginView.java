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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

import basketcopie.Login;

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

    /**
     * Create the application.
     */
    public LoginView() {
        initialize();
    }

    /**
     * Initialise le contenu de la fenetre
     * @wbp.parser.entryPoint
     */
    private void initialize() {
        frame = new JFrame();
        frame.setTitle("SPURS - Connexion");
        frame.setBounds(100, 100, 450, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setLayout(new BorderLayout(0, 0));

        // --- EN-TÊTE ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.BLACK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        frame.getContentPane().add(headerPanel, BorderLayout.NORTH);

        JLabel lblTitle = new JLabel("CONNEXION SPURS");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(lblTitle);

        // --- CENTRE (Formulaire) ---
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(245, 245, 245));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        frame.getContentPane().add(centerPanel, BorderLayout.CENTER);
        centerPanel.setLayout(new GridBagLayout());

        // Label Login
        JLabel lblLogin = new JLabel("Identifiant :");
        lblLogin.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblLogin = new GridBagConstraints();
        gbc_lblLogin.anchor = GridBagConstraints.EAST;
        gbc_lblLogin.insets = new Insets(0, 0, 15, 10);
        gbc_lblLogin.gridx = 0;
        gbc_lblLogin.gridy = 0;
        centerPanel.add(lblLogin, gbc_lblLogin);

        // Champ Login
        txtLogin = new JTextField();
        txtLogin.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtLogin.setPreferredSize(new Dimension(180, 30));
        GridBagConstraints gbc_txtLogin = new GridBagConstraints();
        gbc_txtLogin.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtLogin.insets = new Insets(0, 0, 15, 0);
        gbc_txtLogin.gridx = 1;
        gbc_txtLogin.gridy = 0;
        centerPanel.add(txtLogin, gbc_txtLogin);

        // Label Mot de passe
        JLabel lblMdp = new JLabel("Mot de passe :");
        lblMdp.setFont(new Font("SansSerif", Font.BOLD, 13));
        GridBagConstraints gbc_lblMdp = new GridBagConstraints();
        gbc_lblMdp.anchor = GridBagConstraints.EAST;
        gbc_lblMdp.insets = new Insets(0, 0, 25, 10);
        gbc_lblMdp.gridx = 0;
        gbc_lblMdp.gridy = 1;
        centerPanel.add(lblMdp, gbc_lblMdp);

        // Champ Mot de passe (masqué avec des points)
        txtMdp = new JPasswordField();
        txtMdp.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtMdp.setPreferredSize(new Dimension(180, 30));
        GridBagConstraints gbc_txtMdp = new GridBagConstraints();
        gbc_txtMdp.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtMdp.insets = new Insets(0, 0, 25, 0);
        gbc_txtMdp.gridx = 1;
        gbc_txtMdp.gridy = 1;
        centerPanel.add(txtMdp, gbc_txtMdp);

        // Bouton Se connecter
        JButton btnConnexion = new JButton("Se connecter");
        btnConnexion.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnConnexion.setPreferredSize(new Dimension(160, 40));
        btnConnexion.setBackground(new Color(192, 192, 192));
        btnConnexion.setFocusPainted(false);
        btnConnexion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnConnexion.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
        	//récupération des données saisies
        	String login = txtLogin.getText();
        	String mdp = String.copyValueOf(txtMdp.getPassword()) ;// Si mdp chiffré - à voir plus tard
        	// récupération de l'utilisateur dans la base
        	String role = Login.verifConnexion(login, mdp);
        	if (role != null) {
        	    
        	    AccueilView.main(null);
        	    frame.dispose();
        	} else {
        	    JOptionPane.showMessageDialog(frame, "Authentification erronée");
        	}
        }});

        GridBagConstraints gbc_btnConnexion = new GridBagConstraints();
        gbc_btnConnexion.gridwidth = 2;
        gbc_btnConnexion.gridx = 0;
        gbc_btnConnexion.gridy = 2;
        centerPanel.add(btnConnexion, gbc_btnConnexion);
    }
}
        
