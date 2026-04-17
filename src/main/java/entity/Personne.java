package entity;

import jakarta.xml.bind.annotation.XmlRootElement;
import io.swagger.v3.oas.annotations.media.Schema;

@XmlRootElement
@Schema(description = "Représentation d'une personne cliente")
public class Personne extends Client{
	
	
	@Schema(description = "Nom de famille de la personne", example = "De Monaco", requiredMode = Schema.RequiredMode.REQUIRED)
	private String nom;
	@Schema(description = "Prénom de la personne", example = "Stéphanie", requiredMode = Schema.RequiredMode.REQUIRED)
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
