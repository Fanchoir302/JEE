package entity;

import java.time.LocalDateTime;
import java.util.Objects;

/** 
 * @swagger
 * components:
 *   schemas:
 *     Seance:
 *       type: object
 *       description: Seance de photographie avec tous les details d'une reservation
 *       required:
 *         - dateSeance
 *         - dureeEnMinutes
 *         - lieu
 *         - type
 *       properties:
 *         id:
 *           type: integer
 *           description: Identifiant unique de la seance (auto-incremente)
 *           example: 1
 *         dateSeance:
 *           type: string
 *           format: date-time
 *           description: Date et heure de debut de la seance (sans fuseau horaire)
 *           example: "2025-12-15T14:30:00"
 *         dureeEnMinutes:
 *           type: integer
 *           description: Duree de la seance en minutes (doit etre positive)
 *           example: 120
 *         lieu:
 *           type: string
 *           description: Lieu ou se deroule la seance
 *           example: "Studio Paris 16"
 *         type:
 *           type: string
 *           description: Type de seance (reportage, mariage, fete, famille, etc.)
 *           example: "mariage"
 *         statut:
 *           type: string
 *           enum: ["PLANIFIEE", "CONFIRMEE", "TERMINEE", "ANNULEE"]
 *           description: Statut actuel de la seance (PLANIFIEE par defaut)
 *           example: "PLANIFIEE"
 *         photographeAssigne:
 *           type: object
 *           description: Photographe assigne a la seance avec tous ses details
 *           $ref: "#/components/schemas/Photographe"
 *         clientAssigne:
 *           type: object
 *           description: Client ayant reserve la seance (Personne ou Entreprise)
 *           $ref: "#/components/schemas/Client"
 *       example:
 *         id: 1
 *         dateSeance: "2025-12-15T14:30:00"
 *         dureeEnMinutes: 120
 *         lieu: "Studio Paris 16"
 *         type: "mariage"
 *         statut: "PLANIFIEE"
 *         photographeAssigne:
 *           id: 3
 *           nom: "Ratatouille"
 *           email: "remy@parisgourmet.photo"
 *           estActif: true
 *           specialites: ["culinaire"]
 *         clientAssigne:
 *           id: 5
 *           email: "stephanie2monaco@enssat.fr"
 *           adressePostale: "9 rue Enssat 22300 Lannion"
 */
public class Seance {

	
	private LocalDateTime dateSeance; //heure sans fuseau horaire
	private int dureeEnMinutes;
	private String lieu;
	private Photographe photographeAssigne;
	private Client clientAssigne;
	private String type;
	private Statuts statut;
	private int id;
	
	
	//quand on cree une seance, on ne choisit pas son statut, elle est d'offfice PLANIFIEE
	//(logique de pas creer une seance terminee ou annulee) et il est necessaire d'attendre une confirmation pour la rendre CONFIRMEE
	
	//prend tous les parametres
	/**
	 * Constructeur complet de la classe Seance.
	 * Crée une séance avec tous les paramètres. Le statut est automatiquement défini à PLANIFIEE.
	 * Vérifie que la durée est positive et que la date n'est pas dans le passé.
	 * 
	 * @param dateSeance la date et heure de début de la séance
	 * @param dureeEnMinutes la durée de la séance en minutes
	 * @param lieu le lieu de la séance
	 * @param photographeAssigne le photographe assigné à la séance
	 * @param clientAssigne le client de la séance
	 * @param type le type de la séance
	 */
	public Seance(LocalDateTime dateSeance, int dureeEnMinutes, String lieu, Photographe photographeAssigne,
			Client clientAssigne, String type) {
		
		if(dureeEnMinutes <=0) {//du bon sens
			System.err.println("Impossible de créer un séance avec une durée négative ou nulle");
		}
		else {
			if(dateSeance.isBefore(LocalDateTime.now())) {//Il est impossible de planifier une séance dans le passé. 
				System.err.println("Impossible de planifier une séance dans le passé");
			}
			else {
				this.dateSeance = dateSeance;
				this.dureeEnMinutes = dureeEnMinutes;
				this.lieu = lieu;
				this.photographeAssigne = photographeAssigne;
				this.clientAssigne = clientAssigne;
				this.type = type;
				this.statut = Statuts.PLANIFIEE;
			}
		}
	}

	
	
	//si on sait pas encore qui est le client de la seance mais on connait tout le reste
	/**
	 * Constructeur de la classe Seance sans client assigné.
	 * Crée une séance sans client. Le statut est automatiquement défini à PLANIFIEE.
	 * Vérifie que la durée est positive et que la date n'est pas dans le passé.
	 * 
	 * @param dateSeance la date et heure de début de la séance
	 * @param dureeEnMinutes la durée de la séance en minutes
	 * @param lieu le lieu de la séance
	 * @param photographeAssigne le photographe assigné à la séance
	 * @param type le type de la séance
	 * @param statut le statut de la séance (paramètre ignoré, toujours PLANIFIEE)
	 */
	public Seance(LocalDateTime dateSeance, int dureeEnMinutes, String lieu, Photographe photographeAssigne,
			String type, Statuts statut) {
		if(dureeEnMinutes <=0) {//du bon sens
			System.err.println("Impossible de créer un séance avec une durée négative ou nulle");
		}
		else {
			if(dateSeance.isBefore(LocalDateTime.now())) {//Il est impossible de planifier une séance dans le passé. 
				System.err.println("Impossible de planifier une séance dans le passé");
			}
			else {
				this.dateSeance = dateSeance;
				this.dureeEnMinutes = dureeEnMinutes;
				this.lieu = lieu;
				this.photographeAssigne = photographeAssigne;
				this.type = type;
				this.statut = Statuts.PLANIFIEE;
			}
		}
	}



	//pas de client ni de photographe assigne a la seance
	/**
	 * Constructeur de base de la classe Seance.
	 * Crée une séance minimale sans client ni photographe assignés. Le statut est automatiquement défini à PLANIFIEE.
	 * Vérifie que la durée est positive et que la date n'est pas dans le passé.
	 * 
	 * @param dateSeance la date et heure de début de la séance
	 * @param dureeEnMinutes la durée de la séance en minutes
	 * @param lieu le lieu de la séance
	 * @param type le type de la séance
	 */
	public Seance(LocalDateTime dateSeance, int dureeEnMinutes, String lieu, String type) {
		if(dureeEnMinutes <=0) {
			System.err.println("Impossible de créer un séance avec une durée négative ou nulle");
		}
		else {
		
			if(dateSeance.isBefore(LocalDateTime.now())) {//Il est impossible de planifier une séance dans le passé. 
				System.err.println("Impossible de planifier une séance dans le passé");
			}
			else {
				this.dateSeance = dateSeance;
				this.dureeEnMinutes = dureeEnMinutes;
				this.lieu = lieu;
				this.type = type;
				this.statut = Statuts.PLANIFIEE;
			}
		}
		
	}




	public LocalDateTime getDateSeance() {
		return dateSeance;
	}

	public void setDateSeance(LocalDateTime dateSeance) {
		this.dateSeance=dateSeance;
	}

	/**
	 * Retourne l'ID de la séance.
	 * 
	 * @return l'ID de la séance
	 */
	public int getId() {
		return id;
	}

	/**
	 * Définit l'ID de la séance.
	 * 
	 * @param id l'ID de la séance
	 */
	public void setId(int id) {
		this.id = id;
	}

	/**
	 * Retourne la durée de la séance en minutes.
	 * 
	 * @return la durée de la séance en minutes
	 */
	public int getdureeEnMinutes() {
		return dureeEnMinutes;
	}

	public void setdureeEnMinutes(int dureeEnMinutes) {
		this.dureeEnMinutes=dureeEnMinutes;
		/*if(dureeEnMinutes <=0) {
			System.err.println("Impossible de créer un séance avec une durée négative ou nulle");
		}
		else {
			this.dureeEnMinutes = dureeEnMinutes;
		}*/
		
	}

	/**
	 * Retourne le lieu de la séance.
	 * 
	 * @return le lieu de la séance
	 */
	public String getLieu() {
		return lieu;
	}

	/**
	 * Définit le lieu de la séance.
	 * 
	 * @param lieu le lieu de la séance
	 */
	public void setLieu(String lieu) {
		this.lieu = lieu;
	}

	/**
	 * Retourne le photographe assigné à la séance.
	 * 
	 * @return le photographe assigné à la séance
	 */
	public Photographe getPhotographeAssigne() {
		return photographeAssigne;
	}

	/**
	 * Définit le photographe assigné à la séance.
	 * 
	 * @param photographeAssigne le photographe assigné à la séance
	 */
	public void setPhotographeAssigne(Photographe photographeAssigne) {
		this.photographeAssigne = photographeAssigne;

		//c'est au moment ud p_sh dans la bdd quon va regarder si les photgaraphes sont aps deja occupe
		//donc moi je verifie rien
		/*if(photographeAssigne.aDejaUneSeance(dateSeance,dureeEnMinutes) || photographeAssigne.isEstActif()==false) {
			System.err.println("Impossible de créer un séance pour ce photographe : une autre séance est déjà prévue sur ce créneau ou il est incatif");
		}
		else {
			this.photographeAssigne = photographeAssigne;
		}*/
	}

	/**
	 * Retourne le client assigné à la séance.
	 * 
	 * @return le client assigné à la séance
	 */
	public Client getClientAssigne() {
		return clientAssigne;
	}

	/**
	 * Définit le client assigné à la séance.
	 * 
	 * @param clientAssigne le client assigné à la séance
	 */
	public void setClientAssigne(Client clientAssigne) {
		this.clientAssigne = clientAssigne;
	}

	/**
	 * Retourne le type de la séance.
	 * 
	 * @return le type de la séance
	 */
	public String getType() {
		return type;
	}

	/**
	 * Définit le type de la séance.
	 * 
	 * @param type le type de la séance
	 */
	public void setType(String type) {
		this.type = type;
	}

	/**
	 * Retourne le statut de la séance.
	 * 
	 * @return le statut de la séance
	 */
	public Statuts getStatut() {
		return statut;
	}

	/**
	 * Définit le statut de la séance.
	 * Fonctionnalité de changement de statut, en tenant compte des règles suivantes : 
	 * - Une séance PLANIFIEE peut être CONFIRMEE ou ANNULEE.  
	 * - Une séance CONFIRMEE peut être TERMINEE ou ANNULEE.  
	 * - Une séance TERMINEE ou ANNULEE ne peut plus être modifiée. 
	 * - Une séance ne peut être terminée que si sa date est passée.
	 * 
	 * @param statut le nouveau statut de la séance
	 */
	public void setStatut(Statuts statut) {
		/*
		 * Fonctionnalité de changement de statut, en tenant compte des règles suivantes : 
			▪ Une séance PLANIFIEE peut être CONFIRMEE ou ANNULEE.  
			▪ Une séance CONFIRMEE peut être TERMINEE ou ANNULEE.  
			▪ Une séance TERMINEE ou ANNULEE ne peut plus être modifiée. 
			▪ Une séance ne peut être terminée que si sa date est passée.   
		 */
		
		/*switch (this.statut) {
		
		case PLANIFIEE :
			switch (statut) {
			case TERMINEE:
				System.err.println("Impossible de terminer une séance non confirmée");
				break;				
			default:
				this.statut=statut;					
			}
			break;
			
		case CONFIRMEE :
			switch (statut) {
			case PLANIFIEE:
				System.err.println("Impossible de déconfirmer une séance déjà confirmée");
				break;	
			case TERMINEE :
				if((LocalDateTime.now()).isBefore(this.dateSeance)) {
					System.err.println("Impossible de terminer une séance dont la date n'est pas passée");
				}else {
					this.statut=statut;	
				}
			default:
				this.statut=statut;					
			}
			break;
		default :
			System.err.println("Impossible de modifer le statut d'une séance déjà annulée ou terminée");
		}*/
		
		this.statut = statut;
		
			
			
		
	}




	/**
	 * Retourne une représentation sous forme de chaîne de caractères de la séance.
	 * 
	 * @return une chaîne décrivant la séance avec tous ses attributs
	 */
	@Override
	public String toString() {
		return "Seance [dateSeance=" + dateSeance + ", dureeEnMinutes=" + dureeEnMinutes + ", lieu=" + lieu
				+ ", photographeAssigne=" + photographeAssigne + ", clientAssigne=" + clientAssigne + ", type=" + type
				+ ", statut=" + statut + "]";
	}




	/**
	 * Calcule le code de hachage de la séance basé sur tous ses attributs.
	 * 
	 * @return le code de hachage de la séance
	 */
	@Override
	public int hashCode() {
		return Objects.hash(clientAssigne, dateSeance, dureeEnMinutes, lieu, photographeAssigne, statut, type);
	}




	/**
	 * Compare cette séance avec un autre objet pour l'égalité.
	 * Deux séances sont égales si tous leurs attributs sont identiques.
	 * 
	 * @param obj l'objet à comparer avec cette séance
	 * @return true si les objets sont égaux, false sinon
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Seance other = (Seance) obj;
		return Objects.equals(clientAssigne, other.clientAssigne) && Objects.equals(dateSeance, other.dateSeance)
				&& dureeEnMinutes == other.dureeEnMinutes && Objects.equals(lieu, other.lieu)
				&& Objects.equals(photographeAssigne, other.photographeAssigne) && statut == other.statut
				&& Objects.equals(type, other.type);
	}
	
	
	
	
	
	
}
