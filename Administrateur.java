package ProjetJava;

import java.util.*;

/**
 * Classe Administrateur : gestion simplifiée du restaurant depuis la console.
 */
public class Administrateur extends Utilisateur {

    private int idAdmin;
    private Collection<Server> serveurs;
    private Collection<Caissier> caissiers;
    private Map<String, Double> menu;
    private double totalVentes;

    public Administrateur(int idUser, int idAdmin) {
        super(idUser);
        this.idAdmin = idAdmin;
        this.serveurs = new HashSet<>();
        this.caissiers = new HashSet<>();
        this.menu = new LinkedHashMap<>();
        this.totalVentes = 0.0;
    }

    // -------- Gestion du personnel --------

    public void ajouterEmploye() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- AJOUT D'UN EMPLOYÉ ---");
        System.out.print("Type (serveur/caissier) : ");
        String type = sc.nextLine().trim();

        System.out.print("ID utilisateur (entier) : ");
        String idStr = sc.nextLine().trim();
        int idUser;
        try {
            idUser = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            System.out.println("ID invalide. Annulation.");
            return;
        }

        if (type.equalsIgnoreCase("serveur")) {
            int idServer = new Random().nextInt(9000) + 100; // id aléatoire
            Server s = new Server(idUser, idServer);
            System.out.println("Remplissez les informations du serveur :");
            s.creerCompte();
            serveurs.add(s);
            System.out.println("✅ Serveur ajouté : " + s.getPrenom());
        } else if (type.equalsIgnoreCase("caissier")) {
            int idCaissier = new Random().nextInt(9000) + 100;
            Caissier c = new Caissier(idUser, idCaissier);
            System.out.println("Remplissez les informations du caissier :");
            c.creerCompte();
            caissiers.add(c);
            System.out.println("✅ Caissier ajouté : " + c.getPrenom());
        } else {
            System.out.println("Type inconnu. Utilisez 'serveur' ou 'caissier'.");
        }
    }

    public void supprimerEmploye() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- SUPPRESSION D'UN EMPLOYÉ ---");
        System.out.print("Type (serveur/caissier) : ");
        String type = sc.nextLine().trim();

        System.out.print("Prénom de l'employé à supprimer : ");
        String prenom = sc.nextLine().trim();

        boolean supprime = false;
        if (type.equalsIgnoreCase("serveur")) {
            Iterator<Server> it = serveurs.iterator();
            while (it.hasNext()) {
                Server s = it.next();
                if (s.getPrenom() != null && s.getPrenom().equalsIgnoreCase(prenom)) {
                    it.remove();
                    supprime = true;
                    break;
                }
            }
        } else if (type.equalsIgnoreCase("caissier")) {
            Iterator<Caissier> it = caissiers.iterator();
            while (it.hasNext()) {
                Caissier c = it.next();
                if (c.getPrenom() != null && c.getPrenom().equalsIgnoreCase(prenom)) {
                    it.remove();
                    supprime = true;
                    break;
                }
            }
        } else {
            System.out.println("Type inconnu. Annulation.");
            return;
        }

        System.out.println(supprime ? "✅ Employé supprimé." : "❌ Aucun employé trouvé avec ce prénom.");
    }

    public void modifierEmploye() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- MODIFICATION D'UN EMPLOYÉ ---");
        System.out.print("Type (serveur/caissier) : ");
        String type = sc.nextLine().trim();

        System.out.print("Prénom de l'employé à modifier : ");
        String prenom = sc.nextLine().trim();

        if (type.equalsIgnoreCase("serveur")) {
            for (Server s : serveurs) {
                if (s.getPrenom() != null && s.getPrenom().equalsIgnoreCase(prenom)) {
                    System.out.print("Nouveau prénom (laisser vide pour conserver) : ");
                    String np = sc.nextLine().trim();
                    if (!np.isEmpty()) s.prenom = np;

                    System.out.print("Nouveau nom (laisser vide pour conserver) : ");
                    String nn = sc.nextLine().trim();
                    if (!nn.isEmpty()) s.nom = nn;

                    System.out.println("✅ Serveur modifié.");
                    return;
                }
            }
            System.out.println("❌ Serveur non trouvé.");
        } else if (type.equalsIgnoreCase("caissier")) {
            for (Caissier c : caissiers) {
                if (c.getPrenom() != null && c.getPrenom().equalsIgnoreCase(prenom)) {
                    System.out.print("Nouveau prénom (laisser vide pour conserver) : ");
                    String np = sc.nextLine().trim();
                    if (!np.isEmpty()) c.prenom = np;

                    System.out.print("Nouveau nom (laisser vide pour conserver) : ");
                    String nn = sc.nextLine().trim();
                    if (!nn.isEmpty()) c.nom = nn;

                    System.out.println("✅ Caissier modifié.");
                    return;
                }
            }
            System.out.println("❌ Caissier non trouvé.");
        } else {
            System.out.println("Type inconnu.");
        }
    }

    // -------- Gestion du menu --------

    public void gererMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- GESTION DU MENU ---");
            System.out.println("1. Ajouter plat");
            System.out.println("2. Supprimer plat");
            System.out.println("3. Afficher menu");
            System.out.println("0. Retour");
            System.out.print("Choix : ");
            String choix = sc.nextLine().trim();

            if (choix.equals("1")) {
                System.out.print("Nom du plat : ");
                String nom = sc.nextLine().trim();
                System.out.print("Prix (ex: 2500.0) : ");
                String prixS = sc.nextLine().trim();
                try {
                    double prix = Double.parseDouble(prixS);
                    menu.put(nom, prix);
                    System.out.println("✅ Plat ajouté.");
                } catch (NumberFormatException e) {
                    System.out.println("Prix invalide.");
                }
            } else if (choix.equals("2")) {
                System.out.print("Nom du plat à supprimer : ");
                String nom = sc.nextLine().trim();
                if (menu.remove(nom) != null) System.out.println("✅ Plat supprimé.");
                else System.out.println("❌ Plat non trouvé.");
            } else if (choix.equals("3")) {
                System.out.println("\n--- MENU ---");
                if (menu.isEmpty()) System.out.println("(vide)");
                for (Map.Entry<String, Double> entry : menu.entrySet()) {
                    System.out.println(entry.getKey() + " - " + entry.getValue() + " FCFA");
                }
            } else if (choix.equals("0")) {
                break;
            } else {
                System.out.println("Choix invalide.");
            }
        }
    }

    // -------- Ventes & statistiques --------

    public void consulterVentes() {
        System.out.println("\nTotal ventes : " + totalVentes + " FCFA");
    }

    public void ajouterVente(double montant) {
        if (montant > 0) totalVentes += montant;
    }

    public void consulterStats() {
        System.out.println("\n--- STATISTIQUES ---");
        System.out.println("Serveurs : " + serveurs.size());
        System.out.println("Caissiers : " + caissiers.size());
        System.out.println("Plats au menu : " + menu.size());
        System.out.println("Total ventes : " + totalVentes + " FCFA");
    }

    // -------- Réservations / livraisons (simples placeholders) --------

    public void superviserReservations() {
        System.out.println("Supervision des réservations (à implémenter).");
    }

    public void superviserLivraisons() {
        System.out.println("Supervision des livraisons (à implémenter).");
    }

    // -------- Getters utilitaires --------

    public Collection<Server> getServeurs() { return serveurs; }
    public Collection<Caissier> getCaissiers() { return caissiers; }
    public Map<String, Double> getMenu() { return menu; }
    public double getTotalVentes() { return totalVentes;}
}
