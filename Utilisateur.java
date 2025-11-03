package ProjetJava;

import java.util.Scanner;

public class Utilisateur {
    private int idUser;
    protected String prenom;
    protected String nom;
    protected String motsPasse;
    protected String email;
    protected String role;
    protected boolean estConnecte;

    public Utilisateur(int idUser) {
        this.idUser = idUser;
    }

    public void creerCompte() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Prénom : ");
        prenom = sc.nextLine();
        System.out.print("Nom : ");
        nom = sc.nextLine();
        System.out.print("Email : ");
        email = sc.nextLine();
        System.out.print("Mot de passe : ");
        motsPasse = sc.nextLine();
        System.out.print("Rôle : ");
        role = sc.nextLine();
        System.out.println("✅ Compte créé avec succès pour " + prenom + " " + nom);
    }

    public void seConnecter() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Email : ");
        String e = sc.nextLine();
        System.out.print("Mot de passe : ");
        String m = sc.nextLine();

        if (e.equals(email) && m.equals(motsPasse)) {
            estConnecte = true;
            System.out.println("✅ Connexion réussie !");
        } else {
            System.out.println("❌ Email ou mot de passe incorrect.");
        }
    }

    public void consulterInfos() {
        if (!estConnecte) {
            System.out.println("❌ Vous devez vous connecter.");
            return;
        }
        System.out.println("👤 Informations de l’utilisateur :");
        System.out.println("Nom complet : " + prenom + " " + nom);
        System.out.println("Email : " + email);
        System.out.println("Rôle : " + role);
    }

    public void seDeconnecter() {
        if (!estConnecte) {
            System.out.println("❌ Vous n’êtes pas connecté.");
            return;
        }
        estConnecte = false;
        System.out.println(prenom + " " + nom + " s’est déconnecté(e).");
    }

    // Getters optionnels
    public String getPrenom() {
    	return prenom ; 
    
    
    }
}
