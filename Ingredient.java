package ProjetJava;

public class Ingredient {

    // --- Attributs ---
    private int idIngredient;
    private String nomIngredient;
    private double quantiteStock;
    private String unite; // ex : "kg", "L", "pièce", etc.

    // --- Constructeur ---
    public Ingredient(int idIngredient, String nomIngredient, double quantiteStock, String unite) {
        this.idIngredient = idIngredient;
        this.nomIngredient = nomIngredient;
        this.quantiteStock = quantiteStock;
        this.unite = unite;
    }

    // --- Getters et Setters ---
    public int getIdIngredient() {
        return idIngredient;
    }

    public void setIdIngredient(int idIngredient) {
        this.idIngredient = idIngredient;
    }

    public String getNomIngredient() {
        return nomIngredient;
    }

    public void setNomIngredient(String nomIngredient) {
        this.nomIngredient = nomIngredient;
    }

    public double getQuantiteStock() {
        return quantiteStock;
    }

    public void setQuantiteStock(double quantiteStock) {
        this.quantiteStock = quantiteStock;
    }

    public String getUnite() {
        return unite;
    }

    public void setUnite(String unite) {
        this.unite = unite;
    }

    // --- Méthode métier ---
    /**
     * Met à jour le stock après utilisation ou réapprovisionnement.
     * @param variation Quantité ajoutée (positive) ou retirée (négative)
     */
    public void mettreAJourStock(double variation) {
        this.quantiteStock += variation;
        if (this.quantiteStock < 0) {
            this.quantiteStock = 0; // empêche les stocks négatifs
        }
        System.out.println("📦 Nouveau stock de " + nomIngredient + " : " + quantiteStock + " " + unite);
    }

    // --- Affichage simple ---
    public void afficherIngredient() {
        System.out.println("ID: " + idIngredient + " | Nom: " + nomIngredient + 
                           " | Quantité: " + quantiteStock + " " + unite);
    }
}
