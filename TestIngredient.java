package ProjetJava;

public class TestIngredient {
    public static void main(String[] args) {
        System.out.println("=== TEST DE LA CLASSE INGREDIENT ===");

        // Création d’un ingrédient
        Ingredient sucre = new Ingredient(1, "Sucre", 10.5, "kg");
        sucre.afficherIngredient();

        // Mise à jour du stock (ajout)
        System.out.println("\n🟢 Réception de 5 kg supplémentaires...");
        sucre.mettreAJourStock(5); // variation positive → ajoute au stock
        sucre.afficherIngredient();

        // Mise à jour du stock (retrait)
        System.out.println("\n🔴 Utilisation de 3 kg pour la cuisine...");
        sucre.mettreAJourStock(-3); // variation négative → retire du stock
        sucre.afficherIngredient();

        // Vérification du stock final
        System.out.println("\n✅ Stock final de l’ingrédient : " + sucre.getQuantiteStock() + " " + sucre.getUnite());
    }
}
