package entity;

import java.time.LocalDateTime;
import java.util.List;
import jakarta.xml.bind.annotation.XmlRootElement;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Représente un photographe du studio.
 * <p>
 * Un photographe possède un identifiant, un nom, un email, une liste de spécialités
 * et un statut d'activité.
 * </p>
 */
@XmlRootElement
@Schema(description = "Représentation d'un photographe du studio")
public class Photographe {

	@Schema(description = "Identifiant unique du photographe", example = "45", accessMode = Schema.AccessMode.READ_ONLY)
	private int id;

	@Schema(description = "Nom du photographe", example = "Stephanie Monaco", requiredMode = Schema.RequiredMode.REQUIRED)
	private String nom;

	@Schema(description = "Adresse email du photographe", example = "stephanie2monaco@enssat.fr", format = "email", requiredMode = Schema.RequiredMode.REQUIRED)
	private String email;

	@Schema(description = "Liste des spécialités du photographe", example = "[\"Reportage\", \"mariage et fêtes\"]")
	private List<String> specialites;

	@Schema(description = "Statut d'activité du photographe", example = "true")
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
	 * L'inactivation d'un photographe peut nécessiter une validation
	 * si des séances à venir sont prévues.
	 * 
	 * @param estActif le statut d'activité du photographe
	 */
	public void setEstActif(boolean estActif) {
		this.estActif = estActif;
	} 
	
	/**
	 * Indique si ce photographe est déjà engagé sur une séance à la date et
	 * durée fournies.
	 * <p>
	 * Cette méthode est actuellement une ébauche et doit être implémentée
	 * avec une vérification en base de données ou au niveau du service.
	 * </p>
	 * 
	 * @param dateSeance la date et l'heure de la séance proposée
	 * @param dureeEnMinutes la durée de la séance proposée en minutes
	 * @return false par défaut tant que la méthode n'est pas implémentée
	 */
	public boolean aDejaUneSeance(LocalDateTime dateSeance, int dureeEnMinutes) {
		return false;
	}
	
	/*public boolean seancesFuturesPrevues() {
		//je pense qu'il faut aller voir dans la bdd tout ca tout ca et en verite cette methode est surement a faire dans le controller et pas ici
		return false;
	}*/
	
	

}

