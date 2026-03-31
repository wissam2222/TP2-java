package parties;

public class CompteBancaire {
	private int numero;
	private String titulaire;
	private double solde;
	private double decouvertAutorise;
	
	static int nbComptes;
	static double tauxInteretAnnuel= 0.03 ;
	
	  //Constructeur par défaut
	public CompteBancaire() {
		nbComptes++;
		this.numero = nbComptes;
		this.solde = 0;
		this.decouvertAutorise = 0;
		this.titulaire = "titulaire";
	}
		
     // Constructeur paramétré
	public CompteBancaire(String titulaire, double solde, double decouvertAutorise) {

	    if (titulaire != null && !titulaire.isEmpty()) {
	        this.titulaire = titulaire;
	    } else {
	        this.titulaire = "Inconnu";
	    }

	    if (decouvertAutorise >= 0) {
	        this.decouvertAutorise = decouvertAutorise;
	    } else {
	        this.decouvertAutorise = 0;
	    }

	    this.solde = solde;

	    nbComptes++;
	    this.numero = nbComptes;
	}

		    // Getters
		    public int getNumero() {
		        return numero;
		    }

		    public String getTitulaire() {
		        return titulaire;
		    }

		    public double getSolde() {
		        return solde;
		    }

		    public double getDecouvertAutorise() {
		        return decouvertAutorise;
		    }

		    public static int getNbComptes() {
		        return nbComptes;
		    }

		    public static double getTauxInteretAnnuel() {
		        return tauxInteretAnnuel;
		    }

		    // Setter taux
		    public static void setTauxInteretAnnuel(double taux) {
		        if (taux >= 0)
		            tauxInteretAnnuel= taux;
		    }

		    // Affichage
		    public void afficher() {
		        System.out.println("Compte N°: " + numero);
		        System.out.println("Titulaire: " + titulaire);
		        System.out.println("Solde: " + solde);
		        System.out.println("Découvert autorisé: " + decouvertAutorise);
		    }

		    // Déposer
		    public void deposer(double montant) {

		        if (montant > 0)
		            solde += montant;
		        else
		            System.out.println("Montant de dépôt invalide.");
		    }

		    // Retirer
		    public void retirer(double montant) {

		        if (montant > 0 && solde - montant >= -decouvertAutorise)
		            solde -= montant;
		        else
		            System.out.println("Retrait refusé.");
		    }

		    // Virement
		    public void virementVers(CompteBancaire autre, double montant) {

		        if (montant > 0 && solde - montant >= -decouvertAutorise) {

		            this.retirer(montant);
		            autre.deposer(montant);

		        } else {

		            System.out.println("Virement impossible : montant ou solde insuffisant.");
		        }
		    }

		    // Calcul intérêts sans bonus
		    public double calculerSoldeAvecInterets() {

		        solde = solde + solde * tauxInteretAnnuel;
		        return solde;
		    }

		    // Calcul intérêts avec bonus
		    public double calculerSoldeAvecInterets(double bonus) {

		        solde = solde + solde * (tauxInteretAnnuel + bonus);
		        return solde;
			
	}

}
