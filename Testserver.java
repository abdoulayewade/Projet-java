package ProjetJava;

public class Testserver {
    public static void main(String[] args) {
        System.out.println("=== TEST CLASSE SERVER ===");

        // Création du serveur
        Server serveur = new Server(1, 101);

        // Simulation de session
        serveur.prendreCommande();
        serveur.envoyerCuisine();
        serveur.consulterEtatPlat();
        serveur.encaisserPayement();

        System.out.println("\n Test terminé avec succès !");
    }
}
