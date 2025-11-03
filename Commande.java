package ProjetJava;

import java.util.*;

public class Commande {
    private String nomClient;
    private Map<String, Double> plats = new LinkedHashMap<>();
    private String etat; // En attente, En préparation, Payée

    public Commande(String nomClient) {
        this.nomClient = nomClient;
        this.etat = "En attente";
    }

    public void ajouterPlat(String plat, double prix) {
        plats.put(plat, prix);
    }

    public double getTotal() {
        double total = 0;
        for (double prix : plats.values()) {
            total += prix;
        }
        return total;
    }

    public void afficherCommande() {
        System.out.println("\n=== Commande de " + nomClient + " ===");
        for (Map.Entry<String, Double> e : plats.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue() + " FCFA");
        }
        System.out.println("Total : " + getTotal() + " FCFA");
        System.out.println("État : " + etat);
    }

    // Getters / Setters
    public String getNomClient() { return nomClient; }
    public String getEtat() { return etat; }
    public void setEtat() {
    	this.etat = etat ;
    }
    }
    
