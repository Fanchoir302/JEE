package entity;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @swagger
 * 
 */
public class Photographe {
	/**
	 * Un photographe est caractérisé par un nom, un email, une ou plusieurs spécialités (Reportage, mariage et fêtes, famille), un statut (actif / inactif).
	 */
	private int id;
	private String nom;
	private String email;
	private List<String> specialites;
	private boolean estActif;
	
	public Photographe(int id, String nom, String email, List<String> specialites, boolean estActif) {
		super();
		this.id = id;
		this.nom = nom;
		this.email = email;
		this.specialites = specialites;
		this.estActif = estActif;
	}

	//si on connait deja les specialites du photographe
	public Photographe(String nom, String email, List<String> specialites, boolean estActif) {
		super();
		this.id = 0;
		this.nom = nom;
		this.email = email;
		this.specialites = specialites;
		this.estActif = estActif;
	}

	//le photographe n'a aucune specialite
	public Photographe(String nom, String email, boolean estActif) {
		super();
		this.id = 0;
		this.nom = nom;
		this.email = email;
		this.estActif = estActif;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<String> getSpecialites() {
		return specialites;
	}

	public void setSpecialites(List<String> specialites) {
		this.specialites = specialites;
	}

	public boolean isEstActif() {
		return estActif;
	}

	public void setEstActif(boolean estActif) {
		/**
		 * L’inactivation d’un photographe demandera à l’utilisateur de confirmer 
		 * cette action si des séances à venir sont programmées. Ces séances 
		 * seront dans ce cas annulées. 
		 */
		/*if(estActif == false && this.seancesFuturesPrevues()) {
			
			System.out.println("Vous confirmez vouloir rendre inactif ce photographe alors que ya des seances prevues ?");
			
		}*/
		this.estActif = estActif;
	} 
	
	
	public boolean aDejaUneSeance(LocalDateTime dateSeance, int dureeEnMinutes) {
		//je pense qu'il faut aller voir dans la bdd tout ca tout ca et en verite cette methode est surement a faire dans le controller et pas ici
		// TODO: implémenter une méthode
		return false;
	}
	
	/*public boolean seancesFuturesPrevues() {
		//je pense qu'il faut aller voir dans la bdd tout ca tout ca et en verite cette methode est surement a faire dans le controller et pas ici
		return false;
	}*/
	
	

}
