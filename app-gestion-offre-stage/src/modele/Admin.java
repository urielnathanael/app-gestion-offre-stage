package modele; // Le package dans lequel se trouve cette classe

public class Admin {
    // Attributs (ou variables d'instance) privés = accessibles uniquement dans cette classe
    private String id_admin;   // Identifiant de l'administrateur
    private String mdp_admin;  // Mot de passe de l'administrateur
    private boolean isAdmin = false; // Statut : est-ce un admin ou pas (par défaut : non)

    // Constructeur par défaut (sans paramètre)
    public Admin() {
    }

    //Getters et Setters

    // Méthode pour obtenir l'identifiant
    public String getId_admin() {
        return id_admin;
    }

    // Méthode pour définir l'identifiant
    public void setId_admin(String id_admin) {
        this.id_admin = id_admin;
    }

    // Méthode pour obtenir le mot de passe
    public String getMdp_admin() {
        return mdp_admin;
    }

    // Méthode pour définir le mot de passe
    public void setMdp_admin(String mdp_admin) {
        this.mdp_admin = mdp_admin;
    }

    // Méthode pour vérifier si c’est un admin
    public boolean isAdmin() {
        return isAdmin;
    }

    // Méthode pour changer le statut admin
    public void setAdmin(boolean isAdmin) {
        this.isAdmin = isAdmin;
    }
}