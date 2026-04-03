package entity;

/** 
 * @swagger
 * components:
 *   schemas:
 *     Personne:
 *       type: object
 *       required:
 *         - nom
 *         - prenom
 *       properties:
 *         nom:
 *           type: string
 *           description: nom de famille de la personne
 *         prenom:
 *           type: string
 *           description: prénom de la personne
 *       example:
 *         	nom: "De Monaco"
 *          prenom: "Stéphanie"
 */
public class Personne extends Client{
	
	
	private String nom;
	private String prenom;
	
	/**
	 * Constructeur de la classe Personne.
	 * 
	 * @param adressePostale l'adresse postale de la personne
	 * @param email l'adresse email de la personne
	 * @param nom le nom de famille de la personne
	 * @param prenom le prénom de la personne
	 */
	public Personne(String adressePostale, String email, String nom, String prenom) {
		super(adressePostale, email);
		this.nom = nom;
		this.prenom = prenom;
	}

	/**
	 * Retourne le nom de famille de la personne.
	 * 
	 * @return le nom de famille de la personne
	 */
	public String getNom() {
		return nom;
	}

	/**
	 * Définit le nom de famille de la personne.
	 * 
	 * @param nom le nom de famille de la personne
	 */
	public void setNom(String nom) {
		this.nom = nom;
	}

	/**
	 * Retourne le prénom de la personne.
	 * 
	 * @return le prénom de la personne
	 */
	public String getPrenom() {
		return prenom;
	}

	/**
	 * Définit le prénom de la personne.
	 * 
	 * @param prenom le prénom de la personne
	 */
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	/**
	 * Retourne une représentation sous forme de chaîne de caractères de la personne.
	 * 
	 * @return une chaîne décrivant la personne
	 */
	@Override
	public String toString() {
		return "Personne [nom=" + nom + ", prenom=" + prenom + "]";
	}

}
