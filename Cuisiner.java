package ProjetJava;

import java.util.*;

public class Cuisiner extends Utilisateur {

    private int iDcuisinier;
    private static final Scanner sc = new Scanner(System.in);

    // Constructeur
    public Cuisiner(int iDcuisinier, int idUser, String prenom, String nom, String email, String motsPasse, String role) {
        super(idUser);
        this.iDcuisinier = iDcuisinier;
        this.prenom = prenom;
        this.nom = nom;
        this.email = email;
        this.motsPasse= motsPasse;
        this.role = role;
    }

    // Consulter les demandes en cours
    public void consulterDemande() {
        System.out.println("\n Liste des commandes reçues :");
        System.out.println("1. Plat : Pizza, Quantité : 2");
        System.out.println("2. Plat : Salade, Quantité : 1");
    }

    // Préparer le plat correspondant
    public void preparerPlatCorrespondant() {
        System.out.print("\nEntrez le nom du plat à préparer : ");
        String plat = sc.nextLine();
        System.out.println(" Préparation du plat : " + plat + " en cours...");
    }

    // Indiquer l'état du plat
    public Boolean indiquerEtatPlat() {
        System.out.print("\nLe plat est-il prêt ? (oui/non) : ");
        String reponse = sc.nextLine();
        if(reponse.equalsIgnoreCase("oui")) {
            System.out.println(" Plat prêt !");
            return true;
        } else {
            System.out.println(" Plat encore en préparation.");
            return false;
        }
    }

    // Signaler le manque d'ingrédients
    public void signalerManqueIng() {
        System.out.print("\nEntrez l'ingrédient manquant : ");
        String ing = sc.nextLine();
        System.out.println(" Signalement : il manque " + ing + " en cuisine !");
    }

    // Assurer le stock des ingrédients
    public void assurerStock() {
        System.out.println("\n Vérification du stock des ingrédients...");
        System.out.println("Tous les ingrédients sont disponibles.");
    }

    // Consulter la liste des plats disponibles
    public void consulterPlat() {
        System.out.println("\n🍽️ Plats disponibles :");
        System.out.println("1. Pizza");
        System.out.println("2. Salade");
        System.out.println("3. Burger");
        System.out.println("4. Soupe");
    }

    // Getters et setters pour iDcuisinier
    public int getiDcuisinier() {
        return iDcuisinier;
    }

    public void setiDcuisinier(int iDcuisinier) {
        this.iDcuisinier = iDcuisinier;
    }



}
