package com.jee.entity;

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

	public Entreprise(String adressePostale, String email, String raisonSociale) {
		super(adressePostale, email);
		this.raisonSociale = raisonSociale;
	}

	public String getRaisonSociale() {
		return raisonSociale;
	}

	public void setRaisonSociale(String raisonSociale) {
		this.raisonSociale = raisonSociale;
	}

	@Override
	public String toString() {
		return "Entreprise [raisonSociale=" + raisonSociale + "]";
	}
	
}
