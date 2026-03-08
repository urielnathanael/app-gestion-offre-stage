package interfaces;

import bdd.Connecter;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;

public class GestionDesOffres extends JFrame {
    // Composants graphiques
    private JPanel jPanel1;
    private JLabel jLabel1, txtId, txtIdRecupere;
    private JButton boutonSaisir, boutonCreer, boutonModifier, boutonConsulter, bontonAnnuler;

    // Connexion à la base de données
    private Connection con;

    //Constructeur
    public GestionDesOffres() {
        // Connexion à la BDD dès l'ouverture de la fenêtre
        //con = Connecter.connecter();

        // Initialisation des éléments de l'interface
        initComponents();

        // Titre de la fenêtre
        this.setTitle("Administration des offres de stage");

        // Fermer l'app lors de la fermeture de la fenêtre
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Ajouter le contenu principal
        setContentPane(jPanel1);

        // Adapter la taille automatiquement
        this.pack();

        // Centrer la fenêtre à l'écran
        this.setLocationRelativeTo(null);

        //Afficher la fenêtre
        this.setVisible(true);
    }
    // Création de tous les éléments graphiques
    private void initComponents() {
        // Fenêtre principale, dimension et couleur de fond
        jPanel1 = new JPanel(null);
        jPanel1.setBackground(new Color(51, 255, 255));
        jPanel1.setPreferredSize(new Dimension(700, 450));

        //Les zones de texte
        jLabel1 = new JLabel("Administration des offres de stage");
        jLabel1.setFont(new Font("Verdana", Font.BOLD, 14));
        jLabel1.setBounds(180, 20, 350, 30);
        jPanel1.add(jLabel1);

        txtId = new JLabel("identifiant:");
        txtId.setBounds(10, 60, 100, 20);
        jPanel1.add(txtId);

        txtIdRecupere = new JLabel("apprendreacoder");
        txtIdRecupere.setBounds(100, 60, 200, 20);
        jPanel1.add(txtIdRecupere);

        // Boutons
        boutonSaisir = new JButton("Saisir une offre");
        boutonSaisir.setBounds(80, 140, 150, 30);
        jPanel1.add(boutonSaisir);

        boutonCreer = new JButton("Créer une entreprise");
        boutonCreer.setBounds(280, 140, 180, 30);
        jPanel1.add(boutonCreer);

        boutonConsulter = new JButton("Consulter les offres");
        boutonConsulter.setBounds(80, 220, 150, 30);
        jPanel1.add(boutonConsulter);

        boutonModifier = new JButton("Modifier une entreprise");
        boutonModifier.setBounds(280, 220, 180, 30);
        jPanel1.add(boutonModifier);

        bontonAnnuler = new JButton("Annuler");
        bontonAnnuler.setBounds(200, 300, 150, 30);
        jPanel1.add(bontonAnnuler);

        // Gestion des évènements (actions des boutons
        boutonSaisir.addActionListener(e -> saisirOffre());
        boutonCreer.addActionListener(e -> creerEntreprise());
        boutonConsulter.addActionListener(e -> consulterOffres());
        boutonModifier.addActionListener(e -> modifierEntreprise());
        bontonAnnuler.addActionListener(e -> this.dispose());
    }
    // Méthodes liées aux évènements
    // Ouvrir la fenêtre de saisie d'une nouvelle offre
    private void saisirOffre() {
        new AdminCreerOffre(); // Affiche la fenêtre pour l’admin
        this.setVisible(false);
    }

    //Ouvrir la fenêtre de création d'entreprise
    private void creerEntreprise() {
        new CreerEntreprise();
        this.setVisible(false);
    }

    // Ouvrir la fenêtre de consultation des offres
    private void consulterOffres() {
        new ConsulterOffre(); // Affiche la liste des offres
        this.setVisible(false);
    }

    // Ouvrir la fenêtre de modification d'entreprise
    private void modifierEntreprise() {
        new ModifierEntreprise(); // Fenêtre pour modifier
        this.setVisible(false);
    }

    // Méthode principale pour exécuter cette fenêtre
    public static void main(String[] args) {
        SwingUtilities.invokeLater(GestionDesOffres::new);
    }
}
