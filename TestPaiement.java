package ProjetJava;

public class TestPaiement {
    public static void main(String[] args) {
        System.out.println("=== TEST DE LA CLASSE PAIEMENT ===");

        // Création d’un paiement
        Paiement p1 = new Paiement(1, 2500.0, "Carte bancaire");

        // Affichage des détails
        p1.afficherPaiement();

        // Modification du mode de paiement
        p1.changerModePaiement("Espèces");

        // Réaffichage
        p1.afficherPaiement();
    }
}
