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

import basketcopie.Joueur;
import basketcopie.Utilisateur;

public class JoueurView {

    private JFrame frame;
    private DefaultListModel<Joueur> listModel;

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
                    JoueurView window = new JoueurView();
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
    public JoueurView() {
        initialize();
    }

    /**
     * Initialize the contents of the frame.
     * @wbp.parser.entryPoint
     */
    private void initialize() {
        frame = new JFrame();
        frame.setTitle("SPURS - Gestion des Joueurs");
        frame.setBounds(100, 100, 500, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setLayout(new BorderLayout(0, 0));

        // --- EN-TÊTE (Titre) ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.BLACK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        frame.getContentPane().add(headerPanel, BorderLayout.NORTH);

        JLabel lblTitle = new JLabel("MES JOUEURS");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(lblTitle);

        // --- CENTRE (Liste des joueurs) ---
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(245, 245, 245));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));
        centerPanel.setLayout(new BorderLayout(0, 0));
        frame.getContentPane().add(centerPanel, BorderLayout.CENTER);

        JScrollPane scrollPane = new JScrollPane();
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        listModel = new DefaultListModel<Joueur>();

        List<Joueur> joueursDeLaBase = Joueur.getTousLesJoueurs();
        if (joueursDeLaBase != null) {
            for (Joueur j : joueursDeLaBase) {
                listModel.addElement(j);
            }
        }

        JList<Joueur> list = new JList<Joueur>(listModel);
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

        // -- Bouton Ajouter --
        JButton btnAjouter = new JButton("Ajouter");
        btnAjouter.setVisible(Utilisateur.getIdRoleConnecte() == 1);
        btnAjouter.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnAjouter.setPreferredSize(new Dimension(100, 35));
        btnAjouter.setBackground(new Color(192, 192, 192));
        btnAjouter.setFocusPainted(false);
        btnAjouter.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnAjouter.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                AjoutJoueurView.main(null);
                frame.dispose();
            }
        });
        footerPanel.add(btnAjouter);

        // -- Bouton Afficher --
        JButton btnAfficher = new JButton("Afficher");
        btnAfficher.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnAfficher.setPreferredSize(new Dimension(100, 35));
        btnAfficher.setBackground(new Color(192, 192, 192));
        btnAfficher.setFocusPainted(false);
        btnAfficher.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnAfficher.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Joueur joueurSelectionne = list.getSelectedValue();

                if (joueurSelectionne != null) {
                    new DetailJoueurView(joueurSelectionne);
                    frame.dispose();
                } else {
                    JOptionPane.showMessageDialog(
                        frame,
                        "Veuillez d'abord sélectionner un joueur dans la liste.",
                        "Aucune sélection",
                        JOptionPane.WARNING_MESSAGE
                    );
                }
            }
        });
        footerPanel.add(btnAfficher);
    }
}