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

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;

import basketcopie.Statistique;

public class StatsView {

    private JFrame frame;
    private JTable tableStats;
    private DefaultTableModel tableModel;
    private JComboBox<String> cbFiltre;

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
                    StatsView window = new StatsView();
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
    public StatsView() {
        initialize();
    }

    /**
     * Initialize the contents of the frame.
     * @wbp.parser.entryPoint
     */
    private void initialize() {
        frame = new JFrame();
        frame.setTitle("SPURS - Statistiques");
        frame.setBounds(100, 100, 720, 480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setLayout(new BorderLayout(0, 0));

        // --- EN-TÊTE ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.BLACK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        frame.getContentPane().add(headerPanel, BorderLayout.NORTH);

        JLabel lblTitle = new JLabel("STATISTIQUES");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(lblTitle);

        // --- CENTRE (Filtre + Tableau) ---
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(245, 245, 245));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 30, 10, 30));
        centerPanel.setLayout(new BorderLayout(0, 12));
        frame.getContentPane().add(centerPanel, BorderLayout.CENTER);

        // Barre de filtre en haut du centre
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        filterPanel.setBackground(new Color(245, 245, 245));
        centerPanel.add(filterPanel, BorderLayout.NORTH);

        JLabel lblAffichage = new JLabel("Affichage :");
        lblAffichage.setFont(new Font("SansSerif", Font.BOLD, 13));
        filterPanel.add(lblAffichage);

        cbFiltre = new JComboBox<String>();
        cbFiltre.setModel(new DefaultComboBoxModel<String>(new String[] {
            "Toutes les statistiques",
            "Moyennes par joueur",
            "Meilleur joueur (MVP) par match"
        }));
        cbFiltre.setFont(new Font("SansSerif", Font.PLAIN, 13));
        cbFiltre.setPreferredSize(new Dimension(240, 30));
        cbFiltre.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                chargerDonnees();
            }
        });
        filterPanel.add(cbFiltre);

        // Tableau des statistiques
        tableModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableStats = new JTable(tableModel);
        tableStats.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tableStats.setRowHeight(25);
        tableStats.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(tableStats);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        // Chargement initial
        chargerDonnees();

        // --- BAS (Bouton Retour) ---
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
                AccueilView.main(null);
                frame.dispose();
            }
        });
        footerPanel.add(btnRetour);
    }

    private void chargerDonnees() {
        int choix = cbFiltre.getSelectedIndex();
        tableModel.setRowCount(0);

        if (choix == 0) {
            tableModel.setColumnIdentifiers(new String[] { "Match", "Joueur", "Temps de jeu", "Points", "Rebonds", "Passes" });
            for (Object[] ligne : Statistique.getToutesLesStats()) {
                tableModel.addRow(ligne);
            }
        } else if (choix == 1) {
            tableModel.setColumnIdentifiers(new String[] { "Joueur", "Matchs joués", "Moy. Minutes", "Moy. Points", "Moy. Rebonds", "Moy. Passes" });
            for (Object[] ligne : Statistique.getMoyennesParJoueur()) {
                tableModel.addRow(ligne);
            }
        } else if (choix == 2) {
            tableModel.setColumnIdentifiers(new String[] { "Match", "Meilleur Joueur (MVP)", "Performance", "Efficacité (/min)" });
            for (Object[] ligne : Statistique.getMeilleurJoueurParMatch()) {
                tableModel.addRow(ligne);
            }
        }
    }
}