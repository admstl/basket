package Interface;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

import basketcopie.Matchs;
import basketcopie.Utilisateur;

public class MatchView {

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
                    MatchView window = new MatchView();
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
    public MatchView() {
        initialize();
    }

    /**
     * Initialize the contents of the frame.
     * @wbp.parser.entryPoint
     */
    private DefaultListModel<Matchs> listModel;
    
    private void initialize() {
        frame = new JFrame();
        frame.setTitle("SPURS - Gestion des Matchs");
        frame.setBounds(100, 100, 520, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setLayout(new BorderLayout(0, 0));

        // --- EN-TÊTE (Titre) ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.BLACK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        frame.getContentPane().add(headerPanel, BorderLayout.NORTH);

        JLabel lblTitle = new JLabel("LES MATCHS");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(lblTitle);

        // --- CENTRE (Liste des matchs) ---
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(245, 245, 245));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));
        centerPanel.setLayout(new BorderLayout(0, 0));
        frame.getContentPane().add(centerPanel, BorderLayout.CENTER);

        JScrollPane scrollPane = new JScrollPane();
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        listModel = new DefaultListModel<Matchs>();

        List<Matchs> joueursDeLaBase = Matchs.getTousLesMatchs();
        if (joueursDeLaBase != null) {
            for (Matchs m : joueursDeLaBase) {
                listModel.addElement(m);
            }
        }
        
        JList<Matchs> list = new JList<Matchs>(listModel);
        scrollPane.setViewportView(list);

        // --- BAS (Boutons d'action) ---
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(245, 245, 245));
        footerPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        frame.getContentPane().add(footerPanel, BorderLayout.SOUTH);

        // -- Bouton Retour --
        JButton btnRetour = new JButton("Retour");
        btnRetour.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnRetour.setPreferredSize(new Dimension(100, 35));
        btnRetour.setBackground(new Color(192, 192, 192));
        btnRetour.setFocusPainted(false);
        btnRetour.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRetour.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                AccueilView.main(null);
                frame.dispose();
            }
        });
        footerPanel.add(btnRetour);

        // -- Bouton Ajouter match --
        JButton btnAjouterMatch = new JButton("Ajouter match");
        btnAjouterMatch.setVisible(Utilisateur.getIdRoleConnecte() == 1 || Utilisateur.getIdRoleConnecte() == 2);
        btnAjouterMatch.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnAjouterMatch.setPreferredSize(new Dimension(130, 35));
        btnAjouterMatch.setBackground(new Color(192, 192, 192));
        btnAjouterMatch.setFocusPainted(false);
        btnAjouterMatch.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnAjouterMatch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                AjoutMatchView.main(null);
                frame.dispose();
            }
        });
        footerPanel.add(btnAjouterMatch);

        // -- Bouton Afficher match --
        JButton btnAfficherMatch = new JButton("Afficher match");
        btnAfficherMatch.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnAfficherMatch.setPreferredSize(new Dimension(130, 35));
        btnAfficherMatch.setBackground(new Color(192, 192, 192));
        btnAfficherMatch.setFocusPainted(false);
        btnAfficherMatch.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnAfficherMatch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	Matchs matchSelectionne = list.getSelectedValue();

            	if (matchSelectionne != null) {
            	    new DetailMatchView(matchSelectionne);
            	    frame.dispose();
            	} else {
                    JOptionPane.showMessageDialog(
                        frame,
                        "Veuillez d'abord sélectionner un match dans la liste.",
                        "Aucune sélection",
                        JOptionPane.WARNING_MESSAGE
                    );
                }
            }
        });
        footerPanel.add(btnAfficherMatch);
    }
}