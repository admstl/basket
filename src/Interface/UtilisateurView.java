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
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;

import basketcopie.*;

public class UtilisateurView {

    private JFrame frame;
    private JTable tableUsers;
    private DefaultTableModel tableModel;
    private List<Utilisateur> listeUtilisateurs;

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    UtilisateurView window = new UtilisateurView();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public UtilisateurView() {
        initialize();
    }

    /**
     * @wbp.parser.entryPoint
     */
    private void initialize() {
        frame = new JFrame();
        frame.setTitle("SPURS - Gestion des Utilisateurs");
        frame.setBounds(100, 100, 680, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setLayout(new BorderLayout(0, 0));

        // --- EN-TÊTE ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.BLACK);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        frame.getContentPane().add(headerPanel, BorderLayout.NORTH);

        JLabel lblTitle = new JLabel("GESTION DES UTILISATEURS");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(lblTitle);

        // --- CENTRE ---
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(245, 245, 245));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));
        centerPanel.setLayout(new BorderLayout(0, 0));
        frame.getContentPane().add(centerPanel, BorderLayout.CENTER);

        String[] colonnes = { "ID", "Nom", "Prénom", "Login", "Rôle" };
        tableModel = new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableUsers = new JTable(tableModel);
        tableUsers.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tableUsers.setRowHeight(25);
        tableUsers.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        tableUsers.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(tableUsers);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        chargerDonnees();

        // --- BAS ---
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(245, 245, 245));
        footerPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 12, 15));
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

        JButton btnAjouter = new JButton("Ajouter");
        btnAjouter.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnAjouter.setPreferredSize(new Dimension(110, 35));
        btnAjouter.setBackground(new Color(192, 192, 192));
        btnAjouter.setFocusPainted(false);
        btnAjouter.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnAjouter.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                AjoutUtilisateurView.main(null);
                frame.dispose();
            }
        });
        footerPanel.add(btnAjouter);

        JButton btnModifier = new JButton("Modifier");
        btnModifier.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnModifier.setPreferredSize(new Dimension(110, 35));
        btnModifier.setBackground(new Color(192, 192, 192));
        btnModifier.setFocusPainted(false);
        btnModifier.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnModifier.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int ligne = tableUsers.getSelectedRow();
                if (ligne == -1) {
                    JOptionPane.showMessageDialog(frame, "Veuillez sélectionner un utilisateur à modifier.", "Aucune sélection", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                Utilisateur userSelectionne = listeUtilisateurs.get(ligne);
                new ModifierUtilisateurView(userSelectionne);
                frame.dispose();
            }
        });
        footerPanel.add(btnModifier);

        JButton btnSupprimer = new JButton("Supprimer");
        btnSupprimer.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnSupprimer.setPreferredSize(new Dimension(110, 35));
        btnSupprimer.setBackground(new Color(192, 192, 192));
        btnSupprimer.setFocusPainted(false);
        btnSupprimer.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSupprimer.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int ligne = tableUsers.getSelectedRow();
                if (ligne == -1) {
                    JOptionPane.showMessageDialog(frame, "Veuillez sélectionner un utilisateur.", "Aucune sélection", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int idUser = Integer.parseInt(tableModel.getValueAt(ligne, 0).toString());
                String login = tableModel.getValueAt(ligne, 3).toString();

                int confirm = JOptionPane.showConfirmDialog(
                    frame,
                    "Supprimer l'utilisateur \"" + login + "\" (ID : " + idUser + ") ?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    if (Utilisateur.supprimerUtilisateur(idUser)) {
                        chargerDonnees();
                    } else {
                        JOptionPane.showMessageDialog(frame, "Erreur lors de la suppression en base.", "Erreur BDD", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        footerPanel.add(btnSupprimer);
    }

    private void chargerDonnees() {
        tableModel.setRowCount(0);
        listeUtilisateurs = Utilisateur.getTousLesUtilisateurs();
        for (Utilisateur u : listeUtilisateurs) {
            tableModel.addRow(new Object[] {
                u.getIdUser(),
                u.getNomUser(),
                u.getPrenomUser(),
                u.getLogin(),
                u.getLibelleRole()
            });
        }
    }
}