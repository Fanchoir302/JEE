package DAO;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.ArrayList;
import entity.Client;
import entity.Entreprise;
import entity.Personne;
import entity.Photographe;
import entity.Seance;
import entity.Statuts;

public class SeanceDAO {
	
		
	/**
	 * Récupère la liste de toutes les séances.
	 * 
	 * @return ArrayList de toutes les séances
	 */
	public static ArrayList<Seance> listerSeanceDAO() {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return listerSeanceDAO(connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}



	/**
	 * Récupère la liste de toutes les séances.
	 * Utilise une connexion existante (utile pour les tests ou les transactions).
	 *
	 * @param connexion la connexion à la base de données à utiliser
	 * @return ArrayList de toutes les séances
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static ArrayList<Seance> listerSeanceDAO(Connection connexion) {
		try {
			
			String sql = "SELECT * FROM Seance";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery();
			ArrayList<Seance> seances = new ArrayList<>();
			while (rs.next()) {
				int photographeId = rs.getInt("photographe");
				int clientId = rs.getInt("client");
				
				Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(photographeId);
				Client client = ClientDAO.obtenirClientParIdDAO(clientId);
				
				Seance seance = new Seance(
					rs.getObject("date", LocalDateTime.class),
					rs.getInt("duree"),
					rs.getString("lieu"),
					photographe,
					client,
					rs.getString("type"),
					rs.getBigDecimal("prix")
				);
				seance.setStatut(Statuts.valueOf(rs.getString("status")));
				seances.add(seance);
			}
			return seances;
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	/**
	 * Récupère la liste de toutes les séances terminées.
	 * 
	 * @return ArrayList de toutes les séances terminées
	 */

	public static ArrayList<Seance> listerSeanceTermineeDAO() {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return listerSeanceTermineeDAO(connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}

	public static ArrayList<Seance> listerSeanceTermineeDAO(Connection connexion) {
		try {
			
			String sql = "SELECT * FROM Seance WHERE status = 'TERMINEE'";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery();
			ArrayList<Seance> seances = new ArrayList<>();
			while (rs.next()) {
				int photographeId = rs.getInt("photographe");
				int clientId = rs.getInt("client");
				
				Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(photographeId);
				Client client = ClientDAO.obtenirClientParIdDAO(clientId);
				
				Seance seance = new Seance(
					rs.getObject("date", LocalDateTime.class),
					rs.getInt("duree"),
					rs.getString("lieu"),
					photographe,
					client,
					rs.getString("type"),
					rs.getBigDecimal("prix")
				);
				seance.setStatut(Statuts.valueOf(rs.getString("status")));
				seances.add(seance);
			}
			return seances;
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	/**
	 * Récupère une séance d'une date et d'un photographe donné
	 * 
	 * @param date
	 * @param photographeId
	 * 
	 * */
	/**
	 * Récupère une séance d'une date et d'un photographe donné.
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @param date la date et heure de la séance
	 * @param photographeId l'identifiant du photographe
	 * @return la séance correspondante, ou null si non trouvée
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static Seance obtenirSeanceParDateEtPhotographeIdDAO(LocalDateTime date, int photographeId) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return obtenirSeanceParDateEtPhotographeIdDAO(date, photographeId, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}




	public static Seance obtenirSeanceParDateEtPhotographeIdDAO(LocalDateTime date, int photographeId, Connection connexion) {
		try {
			String sql = "SELECT * FROM Seance WHERE status = 'TERMINEE' AND date = ? AND photographe = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setTimestamp(1, java.sql.Timestamp.valueOf(date));
			pstmt.setInt(2, photographeId);
			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				Seance seance = new Seance(
						date,
						rs.getInt("duree"),
						rs.getString("lieu"),
						PhotographeDAO.obtenirPhotographeParIdDAO(rs.getInt("photographe")),
						ClientDAO.obtenirClientParIdDAO(rs.getInt("client")),
						rs.getString("type"),
						rs.getBigDecimal("prix")
					);
				seance.setStatut(Statuts.CONFIRMEE); // euh c'est pas très propre pardon, mais je sais pas trop comment faire sans tout casser
				seance.setStatut(Statuts.TERMINEE);
				return seance;
			}
			else {
				return null; // Aucun photographe trouvé avec cet ID
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}


	

	/**
	 * Crée une nouvelle séance avec les paramètres donnés.
	 * Vérifie que la date n'est pas dans le passé et que le photographe est disponible à cette date et heure.
	 * 
	 * @param date
	 * @param duree
	 * @param lieu
	 * @param type
	 * @param photographe
	 * @param client
	 * @throws IllegalArgumentException si date dans le passé ou si le photographe a déjà une séance à la même date et heure
	 */
	/**
	 * Crée une nouvelle séance dans la base de données.
	 * Effectue une connexion automatique à la base de données.
	 * Vérifie que la date n'est pas dans le passé et que le photographe est disponible.
	 *
	 * @param date la date et heure de la séance
	 * @param duree la durée de la séance en minutes
	 * @param lieu le lieu de la séance
	 * @param type le type de séance
	 * @param photographe le photographe de la séance
	 * @param client le client de la séance
	 * @throws IllegalArgumentException si date dans le passé ou si le photographe a déjà une séance à la même date et heure
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void creerSeanceDAO(LocalDateTime date, int duree, String lieu, String type, Photographe photographe, Client client) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			creerSeanceDAO(date, duree, lieu, type, photographe, client, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}


	public static void creerSeanceDAO(LocalDateTime date, int duree, String lieu, String type, Photographe photographe, Client client, Connection connexion) {
		// Vérifier que la date n'est pas dans le passé
		if (date.isBefore(LocalDateTime.now())) {
			throw new IllegalArgumentException("La date de la séance ne peut pas être dans le passé.");
		}
		// Vérifier que le photographe n'a pas une autre séance au même moment
		if (!photographeDisponibleDAO(photographe, date, duree)) {
			throw new IllegalArgumentException("Le photographe n'est pas disponible à cette date et heure.");
		}
		//Vérifier que le Photographe n'est pas inactif
		if (!photographe.isEstActif()) {
			throw new IllegalArgumentException("Le photographe est inactif.");
		}
		try {
			String sql = "INSERT INTO Seance (date, duree, lieu, status, prix, photographe, type, client) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setTimestamp(1, java.sql.Timestamp.valueOf(date));
			pstmt.setInt(2, duree);
			pstmt.setString(3, lieu);
			pstmt.setString(7, type);
			pstmt.setInt(6, photographe.getId());
			pstmt.setInt(8, client.getId());
			pstmt.setString(4, "PLANIFIEE");
			pstmt.setFloat(5, Math.max((duree/60)*40, 40));//en mode tu payes 40 euros l'heure, et si tu fais moins de 1h c'est 40 balles
			pstmt.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	

	/**
	 * Supprime la séance avec le LocalDateTime et le photographe donnés.
	 * 
	 * @param date
	 * @param photographe
	 */
	/**
	 * Supprime la séance avec le LocalDateTime et le photographe donnés.
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @param date la date et heure de la séance à supprimer
	 * @param photographe le photographe de la séance à supprimer
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void supprimerSeanceDAO(LocalDateTime date, Photographe photographe) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			supprimerSeanceDAO(date, photographe, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}



	public static void supprimerSeanceDAO(LocalDateTime date, Photographe photographe, Connection connexion) {
		try {
			
			String sql = "DELETE FROM Seance WHERE date = ? AND photographe = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setTimestamp(1, java.sql.Timestamp.valueOf(date));
			pstmt.setInt(2, photographe.getId());
			pstmt.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	/**
	 * Met à jour les paramètres d'une séance existante.
	 * On peut rentrer des paramètres null pour les champs que l'on ne souhaite pas modifier.
	 * 
	 * 
	 * @param dateActuelle date actuelle de la séance à modifier
	 * @param photographeActuel photographe actuel de la séance à modifier
	 * @param date nouvelle date (peut être null)
	 * @param duree nouvelle durée (peut être null)
	 * @param lieu nouveau lieu (peut être null)
	 * @param type nouveau type (peut être null)
	 * @param photographe nouveau photographe (peut être null)
	 * @param client nouveau client (peut être null)
	 * @throws IllegalArgumentException si date dans le passé ou si le photographe a déjà une séance à la même date et heure
	 */
	public static void modifierSeanceDAO(LocalDateTime dateActuelle, Photographe photographeActuel, LocalDateTime date, Integer duree, String lieu, String type, Photographe photographe, Client client) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			modifierSeanceDAO(dateActuelle, photographeActuel, date, duree, lieu, type, photographe, client, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}




	public static void modifierSeanceDAO(LocalDateTime dateActuelle, Photographe photographeActuel, LocalDateTime date, Integer duree, String lieu, String type, Photographe photographe, Client client, Connection connexion) {
		try {
			String sql = "UPDATE Seance SET";
			if (date != null) {
				// Vérifier que la date n'est pas dans le passé
				if (date.isBefore(LocalDateTime.now())) {
					throw new IllegalArgumentException("La date de la séance ne peut pas être dans le passé.");
				}
				sql += " date = ?,";
			}
			if (duree != null) {
				sql += " duree = ?,";
			}
			if (lieu != null) {
				sql += " lieu = ?,";
			}
			if (type != null) {
				sql += " type = ?,";
			}
			if (photographe != null) {
				// Vérifier que le photographe n'a pas une autre séance au même moment
				LocalDateTime dateVerif = date != null ? date : dateActuelle;
				int dureeVerif = duree != null ? duree : 0;
				if (!photographeDisponibleDAO(photographe, dateVerif, dureeVerif, dateActuelle, photographeActuel)) {
					throw new IllegalArgumentException("Le photographe n'est pas disponible à cette date et heure.");
				}
				//Vérifier que le Photographe n'est pas inactif
				if (!photographe.isEstActif()) {
					throw new IllegalArgumentException("Le photographe est inactif.");
				}
				sql += " photographe = ?,";
			}
			if (client != null) {
				sql += " client = ?,";
			}
			sql = sql.substring(0, sql.length() - 1); // Supprimer la dernière virgule
			sql += " WHERE date = ? AND photographe = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			int paramIndex = 1;
			if (date != null) {
				pstmt.setTimestamp(paramIndex++, java.sql.Timestamp.valueOf(date));
			}
			if (duree != null) {
				pstmt.setInt(paramIndex++, duree);
			}
			if (lieu != null) {
				pstmt.setString(paramIndex++, lieu);
			}
			if (type != null) {
				pstmt.setString(paramIndex++, type);
			}
			if (photographe != null) {
				pstmt.setInt(paramIndex++, photographe.getId());
			}
			if (client != null) {
				pstmt.setInt(paramIndex++, client.getId());
			}
			pstmt.setTimestamp(paramIndex++, java.sql.Timestamp.valueOf(dateActuelle));
			pstmt.setInt(paramIndex, photographeActuel.getId());
			pstmt.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}

	/**
	 *
	 * @param date
	 * @param photographe
	 */
	public static void changerStatutSeanceConfirmeeDAO(LocalDateTime date, Photographe photographe) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			changerStatutSeanceConfirmeeDAO(date, photographe, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}



	public static void changerStatutSeanceConfirmeeDAO(LocalDateTime date, Photographe photographe, Connection connexion) {
		try {
			
			String sql = "SELECT status FROM Seance WHERE date = ? AND photographe = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setTimestamp(1, java.sql.Timestamp.valueOf(date));
			pstmt.setInt(2, photographe.getId());
			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				String statut = rs.getString("status");
				if (!statut.equals("PLANIFIEE")) {
					throw new IllegalArgumentException("La séance n'est pas PLANIFIEE");
				}
				String sql2 = "UPDATE Seance SET status = 'CONFIRMEE' WHERE date = ? AND photographe = ?";
				PreparedStatement pstmt2 = connexion.prepareStatement(sql2);
			pstmt2.setTimestamp(1, java.sql.Timestamp.valueOf(date));
				pstmt2.setInt(2, photographe.getId());
				pstmt2.executeUpdate();
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}

	/**
	 *
	 * @param date
	 * @param photographe
	 */
	public static void changerStatutSeanceAnnuleeDAO(LocalDateTime date, Photographe photographe) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			changerStatutSeanceAnnuleeDAO(date, photographe, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}


	public static void changerStatutSeanceAnnuleeDAO(LocalDateTime date, Photographe photographe, Connection connexion) {
		try {
			String sql = "SELECT status FROM Seance WHERE date = ? AND photographe = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setTimestamp(1, java.sql.Timestamp.valueOf(date));
			pstmt.setInt(2, photographe.getId());
			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				String statut = rs.getString("status");
				if (!statut.equals("PLANIFIEE") && !statut.equals("CONFIRMEE")) {
					throw new IllegalArgumentException("La séance n'est pas PLANIFIEE ou CONFIRMEE");
				}
				String sql2 = "UPDATE Seance SET status = 'ANNULEE' WHERE date = ? AND photographe = ?";
				PreparedStatement pstmt2 = connexion.prepareStatement(sql2);
			pstmt2.setTimestamp(1, java.sql.Timestamp.valueOf(date));
				pstmt2.setInt(2, photographe.getId());
				pstmt2.executeUpdate();
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	/**
	 *
	 * @param date
	 * @param photographe
	 */
	public static void changerStatutSeanceTermineeDAO(LocalDateTime date, Photographe photographe) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			changerStatutSeanceTermineeDAO(date, photographe, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}

	public static void changerStatutSeanceTermineeDAO(LocalDateTime date, Photographe photographe, Connection connexion) {
		try {
			// Vérifier que la séance n'est pas dans le futur (comparer juste les dates)
			if (date.toLocalDate().isAfter(LocalDate.now())) {
				throw new IllegalArgumentException("Impossible de terminer une séance future");
			}
			
			String sql = "SELECT status FROM Seance WHERE date = ? AND photographe = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setTimestamp(1, java.sql.Timestamp.valueOf(date));
			pstmt.setInt(2, photographe.getId());
			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				String statut = rs.getString("status");
				if (!statut.equals("CONFIRMEE")) {
					throw new IllegalArgumentException("La séance n'est pas CONFIRMEE");
				}
				String sql2 = "UPDATE Seance SET status = 'TERMINEE' WHERE date = ? AND photographe = ?";
				PreparedStatement pstmt2 = connexion.prepareStatement(sql2);
			pstmt2.setTimestamp(1, java.sql.Timestamp.valueOf(date));
				pstmt2.setInt(2, photographe.getId());
				pstmt2.executeUpdate();
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}

	/**
	 * Vérifie si un photographe est disponible à une date et heure données, en tenant compte de la durée de la séance.
	 * Si dateActuelle et photographeActuel sont fournis, la séance avec ces identifiants sera ignorée dans la vérification (utile pour la modification d'une séance existante).
	 * 
	 * @param photographe
	 * @param date
	 * @param duree
	 * @return true si le photographe est disponible, false sinon
	 */
	public static boolean photographeDisponibleDAO(Photographe photographe, LocalDateTime date, int duree) {
		return photographeDisponibleDAO(photographe, date, duree, null, null);
	}//elle je la teste pas hein
	
	/**
	 * Vérifie si un photographe est disponible à une date et heure données, en tenant compte de la durée de la séance.
	 * Si dateActuelle et photographeActuel sont fournis, la séance avec ces identifiants sera ignorée dans la vérification (utile pour la modification d'une séance existante).
	 * 
	 * @param photographe
	 * @param date
	 * @param duree
	 * @param dateActuelle date de la séance à ignorer (null si aucune)
	 * @param photographeActuel photographe de la séance à ignorer (null si aucun)
	 * @throws RuntimeException si erreur SQL
	 * @return true si le photographe est disponible, false sinon
	 */
	public static boolean photographeDisponibleDAO(Photographe photographe, LocalDateTime date, int duree, LocalDateTime dateActuelle, Photographe photographeActuel) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return photographeDisponibleDAO(photographe, date, duree, dateActuelle, photographeActuel, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}



	public static boolean photographeDisponibleDAO(Photographe photographe, LocalDateTime date, int duree, LocalDateTime dateActuelle, Photographe photographeActuel, Connection connexion) {
		try {
			String sql = "SELECT date, duree FROM Seance WHERE photographe = ? AND DATE(date) = DATE(?) ";
			if (dateActuelle != null && photographeActuel != null) {
				sql += "AND NOT (date = ? AND photographe = ?)";
			}
			
			try (PreparedStatement pstmt = connexion.prepareStatement(sql)) {
				pstmt.setInt(1, photographe.getId());
				pstmt.setTimestamp(2, java.sql.Timestamp.valueOf(date));
				
				int paramIndex = 3;
				if (dateActuelle != null && photographeActuel != null) {
				pstmt.setTimestamp(paramIndex++, java.sql.Timestamp.valueOf(dateActuelle));
					pstmt.setInt(paramIndex, photographeActuel.getId());
				}

				try (ResultSet rs = pstmt.executeQuery()) {
					while (rs.next()) {
						LocalDateTime debutExistant = rs.getObject("date", LocalDateTime.class);
						int dureeExistante = rs.getInt("duree");
						LocalDateTime finExistant = debutExistant.plusMinutes(dureeExistante);
						LocalDateTime finNouveau = date.plusMinutes(duree);

						if (date.isBefore(finExistant) && debutExistant.isBefore(finNouveau)) {
							return false; // Chevauchement trouvé, le photographe n'est pas disponible
						}
					}
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException("Erreur lors de la verification de disponibilite du photographe", e);
		}

		return true; // Aucun chevauchement trouvé, le photographe est disponible
	}
	
	/**
	 * Récupère la liste de toutes les séances d'un client.
	 * 
	 * @param client le client dont on souhaite récupérer les séances
	 * @return ArrayList des séances du client
	 */
	public static ArrayList<Seance> listerSeancesParClientDAO(Client client){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return listerSeancesParClientDAO(client, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}


	public static ArrayList<Seance> listerSeancesParClientDAO(Client client, Connection connexion) {
		try {
			
			String sql = "SELECT * FROM Seance WHERE client = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setInt(1, client.getId());
			ResultSet rs = pstmt.executeQuery();
			ArrayList<Seance> seances = new ArrayList<>();
			while (rs.next()) {
				int photographeId = rs.getInt("photographe");
				Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(photographeId);
				
				Seance seance = new Seance(
					rs.getObject("date", LocalDateTime.class),
					rs.getInt("duree"),
					rs.getString("lieu"),
					photographe,
					client,
					rs.getString("type"),
					rs.getBigDecimal("prix")
				);
				seance.setStatut(Statuts.valueOf(rs.getString("status")));
				seances.add(seance);
			}
			return seances;
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	/**
	 * Récupère la liste de toutes les séances d'un photographe.
	 * 
	 * @param photographe le photographe dont on souhaite récupérer les séances
	 * @return ArrayList des séances du photographe
	 */
	public static ArrayList<Seance> listerSeancesParPhotographeDAO(Photographe photographe){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return listerSeancesParPhotographeDAO(photographe, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}


	public static ArrayList<Seance> listerSeancesParPhotographeDAO(Photographe photographe, Connection connexion) {
		try {
			String sql = "SELECT * FROM Seance WHERE photographe = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setInt(1, photographe.getId());
			ResultSet rs = pstmt.executeQuery();
			ArrayList<Seance> seances = new ArrayList<>();
			while (rs.next()) {
				int clientId = rs.getInt("client");
				Client client = ClientDAO.obtenirClientParIdDAO(clientId);
				
				Seance seance = new Seance(
					rs.getObject("date", LocalDateTime.class),
					rs.getInt("duree"),
					rs.getString("lieu"),
					photographe,
					client,
					rs.getString("type"),
					rs.getBigDecimal("prix")
				);
				seance.setStatut(Statuts.valueOf(rs.getString("status")));
				seances.add(seance);
			}
			return seances;
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}


	public static ArrayList<Seance> listerSeanceDAOParPersonneEntreprise(){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return listerSeanceDAOParPersonneEntreprise(connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}

	public static ArrayList<Seance> listerSeanceDAOParPersonneEntreprise(Connection connexion) {
	    ArrayList<Seance> seances = new ArrayList<>();

	    try {
	        

	        String sql = 
	            "SELECT s.date, s.duree, s.lieu, s.type, s.status, s.photographe, " +
	            "c.id AS client_id, c.email, c.adresse, " +
	            "p.nom AS p_nom, p.prenom AS p_prenom, " +
	            "e.raisonSociale AS e_raison " +
	            "FROM Seance s " +
	            "INNER JOIN Client c ON s.client = c.id " +
	            "LEFT JOIN Personne p ON c.id = p.id " +
	            "LEFT JOIN Entreprise e ON c.id = e.id";

	        PreparedStatement pstmt = connexion.prepareStatement(sql);
	        ResultSet rs = pstmt.executeQuery();

	        while (rs.next()) {

	            Client client;

	            // Cas Personne
	            if (rs.getString("p_nom") != null) {
	                Personne personne = new Personne(
	                    rs.getString("adresse"),
	                    rs.getString("email"),
	                    rs.getString("p_nom"),
	                    rs.getString("p_prenom")
	                );
	                personne.setId(rs.getInt("client_id"));
	                client = personne;
	            }
	            // Cas Entreprise
	            else {
	                Entreprise entreprise = new Entreprise(
	                    rs.getString("adresse"),
	                    rs.getString("email"),
	                    rs.getString("e_raison")
	                );
	                entreprise.setId(rs.getInt("client_id"));
	                client = entreprise;
	            }

	            // Photographe
	            int photographeId = rs.getInt("photographe");
	            Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(photographeId);

	            // Séance
	            Seance seance = new Seance(
	                rs.getObject("date", LocalDateTime.class),
	                rs.getInt("duree"),
	                rs.getString("lieu"),
	                photographe,
	                client,
	                rs.getString("type"),null
	            );

	            seance.setStatut(Statuts.valueOf(rs.getString("status")));

	            seances.add(seance);
	        }

	        return seances;

	    } catch (SQLException e) {
	        e.printStackTrace();
	        throw new RuntimeException("Erreur BDD", e);
	    }
	}
	
	
}
