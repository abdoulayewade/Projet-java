package ProjetJava;

import java.util.Date;
import java.text.SimpleDateFormat;

public class Paiement {
    private int idPaiement;
    private double montant;
    private Date datePaiement;
    private String modePaiement;

    // --- Constructeur ---
    public Paiement(int idPaiement, double montant, String modePaiement) {
        this.idPaiement = idPaiement;
        this.montant = montant;
        this.modePaiement = modePaiement;
        this.datePaiement = new Date(); // date actuelle
    }

    // --- Méthode pour afficher les infos du paiement ---
    public void afficherPaiement() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        System.out.println("=== Détails du paiement ===");
        System.out.println("ID Paiement : " + idPaiement);
        System.out.println("Montant payé : " + montant + " €");
        System.out.println("Mode de paiement : " + modePaiement);
        System.out.println("Date du paiement : " + sdf.format(datePaiement));
    }

    // --- Méthode pour modifier le mode de paiement ---
    public void changerModePaiement(String nouveauMode) {
        this.modePaiement = nouveauMode;
        System.out.println("✅ Mode de paiement mis à jour : " + nouveauMode);
    }

    // --- Getters et setters ---
    public int getIdPaiement() {
        return idPaiement;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public Date getDatePaiement() {
        return datePaiement;
    }

    public String getModePaiement() {
        return modePaiement;
    }

    public void setModePaiement(String modePaiement) {
        this.modePaiement = modePaiement;
    }
}
