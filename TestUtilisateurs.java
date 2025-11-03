package ProjetJava;

public class TestUtilisateurs {
	 // --- Méthode principale pour tester ---
    public static void main(String[] args) {
        Utilisateur u = new Utilisateur(20);
        u.creerCompte();
        u.seConnecter();
        u.consulterInfos();
        u.seDeconnecter();

    }
}
