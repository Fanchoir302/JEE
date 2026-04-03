package entity;

/** 
 * @swagger
 * components:
 *   schemas:
 *     Entreprise:
 *       type: object
 *       required:
 *         - raisonSociale
 *       properties:
 *         raisonSociale:
 *           type: string
 *           description: raison sociale de l'entreprise
 *       example:
 *         	raisonSociale: "Les Lannionnaises"
 */
public class Entreprise extends Client{
	
	private String raisonSociale;

	/**
	 * Constructeur de la classe Entreprise.
	 * 
	 * @param adressePostale l'adresse postale de l'entreprise
	 * @param email l'adresse email de l'entreprise
	 * @param raisonSociale la raison sociale de l'entreprise
	 */
	public Entreprise(String adressePostale, String email, String raisonSociale) {
		super(adressePostale, email);
		this.raisonSociale = raisonSociale;
	}

	/**
	 * Retourne la raison sociale de l'entreprise.
	 * 
	 * @return la raison sociale de l'entreprise
	 */
	public String getRaisonSociale() {
		return raisonSociale;
	}

	/**
	 * Définit la raison sociale de l'entreprise.
	 * 
	 * @param raisonSociale la raison sociale de l'entreprise
	 */
	public void setRaisonSociale(String raisonSociale) {
		this.raisonSociale = raisonSociale;
	}

	/**
	 * Retourne une représentation sous forme de chaîne de caractères de l'entreprise.
	 * 
	 * @return une chaîne décrivant l'entreprise
	 */
	@Override
	public String toString() {
		return "Entreprise [raisonSociale=" + raisonSociale + "]";
	}
	
}
