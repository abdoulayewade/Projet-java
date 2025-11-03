package ProjetJava;

import java.util.Scanner;

public class Testcuisinier {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // --- Créer un cuisinier ---
            Cuisiner cuisinier = new Cuisiner(
                1,          // iDcuisinier
                101,        // idUser
                "Abdoulaye", // prénom
                "Wade",      // nom
                "abdou@example.com", // email
                "1234",     // mot de passe
                "Cuisinier" // rôle
            );

            System.out.println("Bienvenue dans le système de gestion du restaurant !");

            boolean quitter = false;
            while (!quitter) {
                System.out.println("\nMenu :");
                System.out.println("1. Créer compte");
                System.out.println("2. Se connecter");
                System.out.println("3. Consulter infos");
                System.out.println("4. Consulter commandes");
                System.out.println("5. Préparer plat");
                System.out.println("6. Indiquer état plat");
                System.out.println("7. Signaler manque d'ingrédient");
                System.out.println("8. Assurer stock");
                System.out.println("9. Consulter plats");
                System.out.println("10. Se déconnecter");
                System.out.println("0. Quitter");

                System.out.print("Choix : ");
                int choix = sc.nextInt();
                sc.nextLine(); // consommer le retour à la ligne

                switch (choix) {
                    case 1 : cuisinier.creerCompte();
                    case 2 : cuisinier.seConnecter();
                    case 3 : cuisinier.consulterInfos();
                    case 4 : cuisinier.consulterDemande();
                    case 5 : cuisinier.preparerPlatCorrespondant();
                    case 6 : cuisinier.indiquerEtatPlat();
                    case 7 : cuisinier.signalerManqueIng();
                    case 8 : cuisinier.assurerStock();
                    case 9 : cuisinier.consulterPlat();
                    case 10 : cuisinier.seDeconnecter();
                    case 0 : {
                        System.out.println("Au revoir !");
                        quitter = true;
                    }
                    default : System.out.println("Choix invalide !");
                }
            }

            sc.close();
        }
    
}
