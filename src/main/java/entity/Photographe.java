package entity;

import java.time.LocalDateTime;
import java.util.List;

/** 
 * @swagger
 * components:
 *   schemas:
 *     Photographe:
 *       type: object
 *       description : photographe du studio de photographie
 *       required:
 *         - nom
 *         - email
 * 		   - specialites
 * 	       - estActif
 *       properties:
 *         nom:
 *           type: string
 *           description: le nom du photographe
 *         email:
 *           type: string
 *           description: l'adresse mail du photographe
 * 	       specialites:
 *           type: array
 *           items:
 *             type: string
 *           description: la liste des spécialités du photographe (Reportage, mariage et fêtes, famille...)
 * 	       estActif:
 * 		     type: boolean
 * 	         description: le statut d'activité du photographe (true pour actif, false pour inactif)
 *       example:
 *          nom: "Stephanie Monaco"
 *          email: "stephanie2monaco@enssat.fr"
 * 		    specialites: ["Reportage", "mariage et fêtes"]
 * 		    estActif: true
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
	/**
	 * Constructeur de la classe Photographe avec spécialités.
	 * 
	 * @param nom le nom du photographe
	 * @param email l'adresse email du photographe
	 * @param specialites la liste des spécialités du photographe
	 * @param estActif le statut d'activité du photographe
	 */
	public Photographe(String nom, String email, List<String> specialites, boolean estActif) {
		super();
		this.id = 0;
		this.nom = nom;
		this.email = email;
		this.specialites = specialites;
		this.estActif = estActif;
	}

	//le photographe n'a aucune specialite
	/**
	 * Constructeur de la classe Photographe sans spécialités.
	 * 
	 * @param nom le nom du photographe
	 * @param email l'adresse email du photographe
	 * @param estActif le statut d'activité du photographe
	 */
	public Photographe(String nom, String email, boolean estActif) {
		super();
		this.id = 0;
		this.nom = nom;
		this.email = email;
		this.estActif = estActif;
	}

	/**
	 * Retourne l'ID du photographe.
	 * 
	 * @return l'ID du photographe
	 */
	public int getId() {
		return id;
	}

	/**
	 * Définit l'ID du photographe.
	 * 
	 * @param id l'ID du photographe
	 */
	public void setId(int id) {
		this.id = id;
	}
	
	/**
	 * Retourne le nom du photographe.
	 * 
	 * @return le nom du photographe
	 */
	public String getNom() {
		return nom;
	}

	/**
	 * Définit le nom du photographe.
	 * 
	 * @param nom le nom du photographe
	 */
	public void setNom(String nom) {
		this.nom = nom;
	}

	/**
	 * Retourne l'adresse email du photographe.
	 * 
	 * @return l'adresse email du photographe
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Définit l'adresse email du photographe.
	 * 
	 * @param email l'adresse email du photographe
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * Retourne la liste des spécialités du photographe.
	 * 
	 * @return la liste des spécialités du photographe
	 */
	public List<String> getSpecialites() {
		return specialites;
	}

	/**
	 * Définit la liste des spécialités du photographe.
	 * 
	 * @param specialites la liste des spécialités du photographe
	 */
	public void setSpecialites(List<String> specialites) {
		this.specialites = specialites;
	}

	/**
	 * Vérifie si le photographe est actif.
	 * 
	 * @return true si le photographe est actif, false sinon
	 */
	public boolean isEstActif() {
		return estActif;
	}

	/**
	 * Définit le statut d'activité du photographe.
	 * L'inactivation d'un photographe demandera à l'utilisateur de confirmer 
	 * cette action si des séances à venir sont programmées. Ces séances 
	 * seront dans ce cas annulées.
	 * 
	 * @param estActif le statut d'activité du photographe
	 */
	public void setEstActif(boolean estActif) {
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
