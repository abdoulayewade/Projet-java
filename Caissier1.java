package ProjetJava;

import java.util.Scanner;

public class Caissier1 extends Utilisateur {

    private int idCaissier;

    public Caissier1(int idUser, int idCaissier) {
        super(idUser);
        this.idCaissier = idCaissier;
    }

    // Exemple simple : encaissement depuis le caissier (console)
    public void encaisser(double montantAttendu) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- CAISSIER : Encaissement ---");
        System.out.println("Montant attendu : " + montantAttendu + " FCFA");
        System.out.print("Montant reçu : ");
        String s = sc.nextLine();
        try {
            double recu = Double.parseDouble(s);
            if (recu >= montantAttendu) {
                System.out.println("Paiement OK. Rendu : " + (recu - montantAttendu) + " FCFA");
            } else {
                System.out.println("Montant insuffisant.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrée invalide.");
            
        }
    }
    public int getIdCaissier() {
    	return idCaissier;
    }
    }
