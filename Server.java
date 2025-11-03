package ProjetJava;

import java.util.*;

public class Server extends Utilisateur {

    private int idServer;
    private List<Commande> commandes = new ArrayList<>();

    public Server(int idUser, int idServer) {
        super(idUser);
        this.idServer = idServer;
    }

    public void prendreCommande() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== Nouvelle Commande ===");
        System.out.print("Nom du client : ");
        String nomClient = sc.nextLine();
        Commande commande = new Commande(nomClient);

        while (true) {
            System.out.print("Plat (ou 'fin' pour terminer) : ");
            String plat = sc.nextLine();
            if (plat.equalsIgnoreCase("fin")) break;
            System.out.print("Prix du plat : ");
            double prix = Double.parseDouble(sc.nextLine());
            commande.ajouterPlat(plat, prix);
        }

        commandes.add(commande);
        System.out.println("✅ Commande enregistrée pour " + nomClient);
    }

    public void envoyerCuisine() {
        for (Commande c : commandes) {
            if (c.getEtat().equalsIgnoreCase("En attente")) {
                c.setEtat();
                System.out.println("🍳 Commande de " + c.getNomClient() + " envoyée en cuisine !");
            }
        }
    }

    public void consulterEtatPlat() {
        if (commandes.isEmpty()) {
            System.out.println("Aucune commande en cours.");
            return;
        }
        System.out.println("\n=== État des Commandes ===");
        for (Commande c : commandes) {
            System.out.println("Client : " + c.getNomClient() + " | État : " + c.getEtat());
        }
    }

    public void encaisserPayement() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nom du client : ");
        String nomClient = sc.nextLine();

        for (Commande c : commandes) {
            if (c.getNomClient().equalsIgnoreCase(nomClient)) {
                System.out.println("Total : " + c.getTotal());
                System.out.print("Montant reçu : ");
                double montant = Double.parseDouble(sc.nextLine());
                if (montant >= c.getTotal()) {
                    System.out.println("✅ Paiement validé. Rendu : " + (montant - c.getTotal()));
                    c.setEtat();
                } else {
                    System.out.println("❌ Montant insuffisant !");
                }
                return;
            }
        }
        System.out.println("Aucune commande trouvée pour " + nomClient);
    }
}

