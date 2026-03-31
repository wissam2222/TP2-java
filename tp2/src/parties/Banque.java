package parties;

public class Banque {
	    private String nom;
	    private CompteBancaire[] comptes;
	    private int nbActuels;

	    // Constructeur
	    public Banque(String nom, int capacite) {

	        this.nom = nom;
	        comptes = new CompteBancaire[capacite];
	        nbActuels = 0;
	    }

	    // Ajouter compte
	    public void ajouterCompte(CompteBancaire c) {

	        if (nbActuels < comptes.length) {

	            comptes[nbActuels] = c;
	            nbActuels++;

	        } else {

	            System.out.println("Banque pleine !");
	        }
	    }

	    // Afficher tous comptes
	    public void afficherTous() {

	        System.out.println("Banque : " + nom);

	        for (int i = 0; i < nbActuels; i++) {

	            comptes[i].afficher();
	        }
	    }
	}
