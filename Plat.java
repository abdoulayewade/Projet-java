package ProjetJava;

public class Plat {

    private int idPlat;       // Identifiant unique du plat
    private String nomPlat;   // Nom du plat (ex : "Pizza")
    private String typePlat;  // Type de plat (ex : "Entrée", "Plat principal", "Dessert")
    private int prix;         // Prix du plat en FCFA

    // Constructeur
    public Plat(int idPlat, String nomPlat, String typePlat, int prix) {
        this.idPlat = idPlat;
        this.nomPlat = nomPlat;
        this.typePlat = typePlat;
        this.prix = prix;
    }

    // Getters et Setters
    public int getIdPlat() {
        return idPlat;
    }

    public void setIdPlat(int idPlat) {
        this.idPlat = idPlat;
    }

    public String getNomPlat() {
        return nomPlat;
    }

    public void setNomPlat(String nomPlat) {
        this.nomPlat = nomPlat;
    }

    public String getTypePlat() {
        return typePlat;
    }

    public void setTypePlat(String typePlat) {
        this.typePlat = typePlat;
    }

    public int getPrix() {
        return prix;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }

    // Méthode pour modifier le prix
    public void modifierPrix(int nouveauPrix) {
        if (nouveauPrix > 0) {
            this.prix = nouveauPrix;
            System.out.println(" Prix du plat \"" + nomPlat + "\" mis à jour à " + prix + " FCFA");
        } else {
            System.out.println(" Le prix doit être supérieur à 0.");
        }
    }

    // Afficher les informations du plat
    public void afficherPlat() {
        System.out.println("Plat #" + idPlat);
        System.out.println("Nom : " + nomPlat);
        System.out.println("Type : " + typePlat);
        System.out.println("Prix : " + prix + " FCFA");
    }

    // Méthode main pour tester la classe
    public static void main(String[] args) {
        Plat plat1 = new Plat(1, "Pizza", "Plat principal", 4000);
        Plat plat2 = new Plat(2, "Chawarma", "Plat rapide", 2500);

        System.out.println("=== Plats disponibles ===");
        plat1.afficherPlat();
        System.out.println();
        plat2.afficherPlat();
        System.out.println();

        // Modifier le prix
        plat1.modifierPrix(4500);
        System.out.println();

        // Afficher à nouveau
        plat1.afficherPlat();
    }
}