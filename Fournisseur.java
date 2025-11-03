package ProjetJava;
import java.util.*;

public class Fournisseur {
    private int idFournisseur;
    private String nom;
    private String telephone;
    private String adresse;

    // ✅ Constructeur
    public Fournisseur(int idFournisseur, String nom, String telephone, String adresse) {
        this.idFournisseur = idFournisseur;
        this.nom = nom;
        this.telephone = telephone;
        this.adresse = adresse;
    }

    // ✅ Getters et Setters
    public int getIdFournisseur() {
        return idFournisseur;
    }

    public void setIdFournisseur(int idFournisseur) {
        this.idFournisseur = idFournisseur;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    // ✅ Méthodes de comportement

    // Consulter les commandes du restaurant
    public void consulterCommande() {
        System.out.println("Le fournisseur " + nom + " consulte les commandes en attente.");
    }

    // Livrer les produits commandés
    public void livraisProduit() {
        System.out.println("Le fournisseur " + nom + " livre les produits commandés.");
    }

    // Fournir une facture après livraison
    public void fournirFacture() {
        System.out.println("Le fournisseur " + nom + " fournit une facture pour la commande livrée.");
    }

    // Fournir un bon de livraison
    public void fournirBonLivraison() {
        System.out.println("Le fournisseur " + nom + " fournit le bon de livraison.");
    }

    // ✅ Pour afficher les infos du fournisseur
    public void afficherInfos() {
        System.out.println("=== Informations Fournisseur ===");
        System.out.println("ID : " + idFournisseur);
        System.out.println("Nom : " + nom);
        System.out.println("Téléphone : " + telephone);
        System.out.println("Adresse : " + adresse);
    }

    // ✅ Méthode main de test
    public static void main(String[] args) {
        Fournisseur f1 = new Fournisseur(1, "Sénégra Alimentaire", "77 123 45 67", "Dakar, Sénégal");
        f1.afficherInfos();
        f1.consulterCommande();
        f1.livraisProduit();
        f1.fournirBonLivraison();
        f1.fournirFacture();
    }
}
