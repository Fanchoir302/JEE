package com.jee.entity;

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
	
	public Personne(String adressePostale, String email, String nom, String prenom) {
		super(adressePostale, email);
		this.nom = nom;
		this.prenom = prenom;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	@Override
	public String toString() {
		return "Personne [nom=" + nom + ", prenom=" + prenom + "]";
	}

}
