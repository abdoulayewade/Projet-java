package ProjetJava;

import java.util.*;

public class Client {

    private int idClient;
    private static final Scanner sc = new Scanner(System.in);
    private Map<String, Integer> menu = new LinkedHashMap<>();
    private int totalCommande = 0;
    private String platChoisi = "";

    // Constructeur
    public Client(int idClient) {
        this.idClient = idClient;
        initialiserMenu();
    }

    // Initialisation du menu
    private void initialiserMenu() {
        menu.put("Pizza", 4000);
        menu.put("Hamburger", 1500);
        menu.put("Chawarma", 2500);
        menu.put("Tacos", 2000);
        menu.put("Poulet Entier", 5000);
    }

    // Getters / Setters
    public int getClient() {
        return idClient;
    }

    public void setClient(int idClient) {
        this.idClient = idClient;
    }

    // Effectuer une réservation
    public void effectuerReservation() {
        System.out.print("Date de la réservation : ");
        String date = sc.nextLine();

        System.out.print("Nombre de personnes : ");
        int personne = sc.nextInt();
        sc.nextLine(); // vide le buffer

        System.out.println(" Réservation effectuée pour " + personne + " personne(s) le " + date + ".");
    }

    // Passer une commande
    public void passerCommande() {
        System.out.println("\n----- Menu du restaurant -----");
        menu.forEach((plat, prix) -> System.out.println(plat + " : " + prix + " FCFA"));

        System.out.print("\n Choisissez un plat : ");
        platChoisi = capitalize(sc.nextLine());

        if (menu.containsKey(platChoisi)) {
            totalCommande = menu.get(platChoisi);
            System.out.println("Vous avez choisi : " + platChoisi + " (" + totalCommande + " FCFA)");
        } else {
            System.out.println(" Ce plat n’existe pas dans le menu.");
            totalCommande = 0;
        }
    }

    // 💳 Payer la commande
    public void payezCommande() {
        if (totalCommande == 0) {
            System.out.println("Vous n’avez pas encore passé de commande !");
            return;
        }

        System.out.println("\n Montant à payer : " + totalCommande + " FCFA");
        System.out.print(" Montant donné : ");
        int montantDonne = sc.nextInt();
        sc.nextLine(); // vider le buffer

        if (montantDonne < totalCommande) {
            System.out.println("Montant insuffisant. Il manque " + (totalCommande - montantDonne) + " FCFA.");
        } else {
            int rendu = montantDonne - totalCommande;
            System.out.println("Paiement effectué avec succès !");
            System.out.println(" Reçu : " + platChoisi + " payé " + montantDonne + " FCFA");
            if (rendu > 0)
            	System.out.println(" Monnaie rendue : " + rendu + " FCFA");
        }
    }

    // Donner un avis
    public void donnezAvis() {
        System.out.print(" Votre avis : ");
        String avis = sc.nextLine();
        System.out.println("Merci pour votre avis : \"" + avis + "\"");
    }

    // Capitaliser la première lettre
    private String capitalize(String s) {
        return (s == null || s.isEmpty()) ? s :
                s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
    }

    // Programme principal de test
    public static void main(String[] args) {
        Client c = new Client(20);
        c.passerCommande();
        c.payezCommande();
        c.donnezAvis();
    }
}
