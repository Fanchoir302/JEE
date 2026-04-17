package entity;

import jakarta.xml.bind.annotation.XmlRootElement;
import io.swagger.v3.oas.annotations.media.Schema;

@XmlRootElement
@Schema(description = "Représentation d'un client dans le système")
public abstract class Client {
	
	@Schema(description = "Identifiant unique du client", example = "45", accessMode = Schema.AccessMode.READ_ONLY)
	private int id;

	@Schema(description = "Adresse postale du client", example = "9 rue Enssat 22300 Lannion", requiredMode = Schema.RequiredMode.REQUIRED)
	private String adressePostale;

	@Schema(description = "Adresse email du client", example = "stephanie2monaco@enssat.fr", format = "email", requiredMode = Schema.RequiredMode.REQUIRED)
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
