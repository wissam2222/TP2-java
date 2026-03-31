package parties;
public class TestBanque {

    public static void main(String[] args) {

        // Création banque
        Banque marocBank = new Banque("MarocBank", 1500);

        // Création comptes
        CompteBancaire c1 = new CompteBancaire("Ali", 2000, 500);
        CompteBancaire c2 = new CompteBancaire("Sara", 3000, 700);
        CompteBancaire c3 = new CompteBancaire("Youssef", 1500, 300);

        // Ajouter comptes
        marocBank.ajouterCompte(c1);
        marocBank.ajouterCompte(c2);
        marocBank.ajouterCompte(c3);

        // Dépôt et retrait sur c1
        c1.deposer(500);
        c1.retirer(1000);

        // Virement c2 vers c3
        c2.virementVers(c3, 500);

        // Afficher comptes
        marocBank.afficherTous();

        // Calcul intérêts sur c2
        System.out.println("Solde avec intérêts: "
                + c2.calculerSoldeAvecInterets());

        System.out.println("Solde avec intérêts + bonus: "
                + c2.calculerSoldeAvecInterets(0.015));

        // Afficher nb comptes + taux
        System.out.println("Nombre total comptes: "
                + CompteBancaire.getNbComptes());

        System.out.println("Taux intérêt annuel: "
                + CompteBancaire.getTauxInteretAnnuel());
    }
}