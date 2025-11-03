package ProjetJava;

import java.util.Scanner;

public class TestAdminiatrateur {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== SYSTÈME DE GESTION DU RESTAURANT =====");
        Administrateur admin = new Administrateur(1, 101); // idUser=1, idAdmin=101

        boolean continuer = true;

        while (continuer) {
            System.out.println("\n--- MENU ADMINISTRATEUR ---");
            System.out.println("1  - Créer un compte administrateur");
            System.out.println("2  - Se connecter");
            System.out.println("3  - Consulter mes informations");
            System.out.println("4  - Gérer les employés");
            System.out.println("5  - Gérer le menu (plats)");
            System.out.println("6  - Consulter les ventes");
            System.out.println("7  - Consulter les statistiques");
            System.out.println("8  - Superviser les réservations");
            System.out.println("9  - Superviser les livraisons");
            System.out.println("0  - Quitter");

            System.out.print("👉 Choisissez une option : ");
            String ligne = sc.nextLine().trim();
            if (ligne.isEmpty()) {
                System.out.println("⚠ Entrée vide — réessaye.");
                continue;
            }

            int choix;
            try {
                choix = Integer.parseInt(ligne);
            } catch (NumberFormatException e) {
                System.out.println("⚠ Choix invalide — entre un nombre.");
                continue;
            }

            switch (choix) {
                case 1:
                    admin.creerCompte();
                    break;

                case 2:
                    admin.seConnecter();
                    break;

                case 3:
                    admin.consulterInfos();
                    break;

                case 4:
                    gestionEmployesMenu(admin, sc);
                    break;

                case 5:
                    admin.gererMenu();
                    break;

                case 6:
                    admin.consulterVentes();
                    break;

                case 7:
                    admin.consulterStats();
                    break;

                case 8:
                    admin.superviserReservations();
                    break;

                case 9:
                    admin.superviserLivraisons();
                    break;

                case 0:
                    continuer = false;
                    System.out.println("👋 Fermeture du programme. À bientôt !");
                    break;

                default:
                    System.out.println("⚠ Option inconnue.");
            }
        }

        sc.close();
    }

    // Sous-menu pour la gestion des employés
    private static void gestionEmployesMenu(Administrateur admin, Scanner sc) {
        while (true) {
            System.out.println("\n--- GESTION DES EMPLOYÉS ---");
            System.out.println("1 - Ajouter un employé");
            System.out.println("2 - Supprimer un employé");
            System.out.println("3 - Modifier un employé");
            System.out.println("0 - Retour");

            System.out.print("Choix : ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("⚠ Entrée vide — réessaye.");
                continue;
            }

            int c;
            try {
                c = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("⚠ Choix invalide — entre un nombre.");
                continue;
            }

            switch (c) {
                case 1:
                    admin.ajouterEmploye();
                    break;
                case 2:
                    admin.supprimerEmploye();
                    break;
                case 3:
                    admin.modifierEmploye();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("⚠ Option inconnue.");
            }
        }
    }
}

