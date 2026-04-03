package entity;

/** 
 * @swagger
 * components:
 *   schemas:
 *     Client:
 *       type: object
 *       description : client du studio de photographie
 *       required:
 *         - adressePostale
 *         - email
 *       properties:
 *         adressePostale:
 *           type: string
 *           description: l'adresse postale du client
 *         email:
 *           type: string
 *           description: l'adresse mail du client
 *       example:
 *          adressePostale: "9 rue Enssat 22300 Lannion"
 *          email: "stephanie2monaco@enssat.fr"
 */

public abstract class Client {
	
	private int id;
	private String adressePostale;
	private String email;
	
	/**
	 * Constructeur de la classe Client.
	 * 
	 * @param adressePostale l'adresse postale du client
	 * @param email l'adresse email du client
	 */
	public Client(String adressePostale, String email) {
		super();
		this.id = 0;
		this.adressePostale = adressePostale;
		this.email = email;
	}

	/**
	 * Retourne l'ID du client.
	 * 
	 * @return l'ID du client
	 */
	public int getId() {
		return id;
	}

	/**
	 * Définit l'ID du client.
	 * 
	 * @param id l'ID du client
	 */
	public void setId(int id) {
		this.id = id;
	}

	/**
	 * Retourne l'adresse postale du client.
	 * 
	 * @return l'adresse postale du client
	 */
	public String getAdressePostale() {
		return adressePostale;
	}

	/**
	 * Définit l'adresse postale du client.
	 * 
	 * @param adressePostale l'adresse postale du client
	 */
	public void setAdressePostale(String adressePostale) {
		this.adressePostale = adressePostale;
	}

	/**
	 * Retourne l'adresse email du client.
	 * 
	 * @return l'adresse email du client
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Définit l'adresse email du client.
	 * 
	 * @param email l'adresse email du client
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * Retourne une représentation sous forme de chaîne de caractères du client.
	 * 
	 * @return une chaîne décrivant le client
	 */
	@Override
	public String toString() {
		return "Client [adressePostale=" + adressePostale + ", email=" + email + "]";
	}
	
}
