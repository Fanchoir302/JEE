package com.jee.entity;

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
	
	public Client(String adressePostale, String email) {
		super();
		this.id = 0;
		this.adressePostale = adressePostale;
		this.email = email;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAdressePostale() {
		return adressePostale;
	}

	public void setAdressePostale(String adressePostale) {
		this.adressePostale = adressePostale;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Client [adressePostale=" + adressePostale + ", email=" + email + "]";
	}
	
}
