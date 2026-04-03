package DAO;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import DAO.GestionnaireBDD;
import entity.Client;
import entity.Photographe;
import entity.Seance;
import entity.Statuts;
import DAO.SpecialiteDAO;

public class SeanceDAO {
	
	/**
	 * Récupère la liste de toutes les séances.
	 * 
	 * @return ArrayList de toutes les séances
	 */
	public static ArrayList<Seance> listerSeanceDAO() {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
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
					rs.getObject("dateHeure", LocalDateTime.class),
					rs.getInt("duree"),
					rs.getString("lieu"),
					photographe,
					client,
					rs.getString("type")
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
	 * Crée une nouvelle séance avec les paramètres donnés.
	 * Vérifie que la date n'est pas dans le passé et que le photographe est disponible à cette date et heure.
	 * 
	 * @param dateHeure la date et heure de la séance
	 * @param duree la durée de la séance en minutes
	 * @param lieu le lieu de la séance
	 * @param type le type de la séance
	 * @param photographe le photographe assigné
	 * @param client le client
	 * @throws IllegalArgumentException si date dans le passé ou si le photographe a déjà une séance à la même date et heure
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void creerSeanceDAO(LocalDateTime dateHeure, int duree, String lieu, String type, Photographe photographe, Client client) {
		// Vérifier que la date n'est pas dans le passé
		if (dateHeure.isBefore(LocalDateTime.now())) {
			throw new IllegalArgumentException("La date de la séance ne peut pas être dans le passé.");
		}
		// Vérifier que le photographe n'a pas une autre séance au même moment
		if (!photographeDisponibleDAO(photographe, dateHeure, duree)) {
			throw new IllegalArgumentException("Le photographe n'est pas disponible à cette date et heure.");
		}
		//Vérifier que le Photographe n'est pas inactif
		if (!photographe.isEstActif()) {
			throw new IllegalArgumentException("Le photographe est inactif.");
		}
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "INSERT INTO Seance (dateHeure, duree, lieu, type, photographe, client, statut) VALUES (?, ?, ?, ?, ?, ?, ?)";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setObject(1, dateHeure);
			pstmt.setInt(2, duree);
			pstmt.setString(3, lieu);
			pstmt.setString(4, type);
			pstmt.setInt(5, photographe.getId());
			pstmt.setInt(6, client.getId());
			pstmt.setString(7, "PLANIFIEE");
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
	 * @param dateHeure la date et heure de la séance à supprimer
	 * @param photographe le photographe de la séance à supprimer
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void supprimerSeanceDAO(LocalDateTime dateHeure, Photographe photographe) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "DELETE FROM Seance WHERE dateHeure = ? AND photographe = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setObject(1, dateHeure);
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
	 * @param dateHeureActuelle dateHeure actuelle de la séance à modifier
	 * @param photographeActuel photographe actuel de la séance à modifier
	 * @param dateHeure nouvelle dateHeure (peut être null)
	 * @param duree nouvelle durée (peut être null)
	 * @param lieu nouveau lieu (peut être null)
	 * @param type nouveau type (peut être null)
	 * @param photographe nouveau photographe (peut être null)
	 * @param client nouveau client (peut être null)
	 * @throws IllegalArgumentException si date dans le passé ou si le photographe a déjà une séance à la même date et heure
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void modifierSeanceDAO(LocalDateTime dateHeureActuelle, Photographe photographeActuel, LocalDateTime dateHeure, Integer duree, String lieu, String type, Photographe photographe, Client client) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "UPDATE Seance SET";
			if (dateHeure != null) {
				// Vérifier que la date n'est pas dans le passé
				if (dateHeure.isBefore(LocalDateTime.now())) {
					throw new IllegalArgumentException("La date de la séance ne peut pas être dans le passé.");
				}
				sql += " dateHeure = ?,";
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
				LocalDateTime dateHeureVerif = dateHeure != null ? dateHeure : dateHeureActuelle;
				int dureeVerif = duree != null ? duree : 0;
				if (!photographeDisponibleDAO(photographe, dateHeureVerif, dureeVerif, dateHeureActuelle, photographeActuel)) {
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
			sql += " WHERE dateHeure = ? AND photographe = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			int paramIndex = 1;
			if (dateHeure != null) {
				pstmt.setObject(paramIndex++, dateHeure);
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
			pstmt.setObject(paramIndex++, dateHeureActuelle);
			pstmt.setInt(paramIndex, photographeActuel.getId());
			pstmt.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}

	/**
	 * Change le statut d'une séance à CONFIRMEE.
	 * Vérifie que la séance est actuellement PLANIFIEE.
	 * 
	 * @param dateHeure la date et heure de la séance
	 * @param photographe le photographe de la séance
	 * @throws IllegalArgumentException si la séance n'est pas PLANIFIEE
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void changerStatutSeanceConfirmeeDAO(LocalDateTime dateHeure, Photographe photographe) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "SELECT status FROM Seance WHERE dateHeure = ? AND photographe = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setObject(1, dateHeure);
			pstmt.setInt(2, photographe.getId());
			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				String statut = rs.getString("status");
				if (!statut.equals("PLANIFIEE")) {
					throw new IllegalArgumentException("La séance n'est pas PLANIFIEE");
				}
				String sql2 = "UPDATE Seance SET status = 'CONFIRMEE' WHERE dateHeure = ? AND photographe = ?";
				PreparedStatement pstmt2 = connexion.prepareStatement(sql2);
				pstmt2.setObject(1, dateHeure);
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
	 * Change le statut d'une séance à ANNULEE.
	 * Vérifie que la séance est actuellement PLANIFIEE ou CONFIRMEE.
	 * 
	 * @param dateHeure la date et heure de la séance
	 * @param photographe le photographe de la séance
	 * @throws IllegalArgumentException si la séance n'est pas PLANIFIEE ou CONFIRMEE
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void changerStatutSeanceAnnuleeDAO(LocalDateTime dateHeure, Photographe photographe) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "SELECT status FROM Seance WHERE dateHeure = ? AND photographe = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setObject(1, dateHeure);
			pstmt.setInt(2, photographe.getId());
			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				String statut = rs.getString("status");
				if (!statut.equals("PLANIFIEE") && !statut.equals("CONFIRMEE")) {
					throw new IllegalArgumentException("La séance n'est pas PLANIFIEE ou CONFIRMEE");
				}
				String sql2 = "UPDATE Seance SET status = 'ANNULEE' WHERE dateHeure = ? AND photographe = ?";
				PreparedStatement pstmt2 = connexion.prepareStatement(sql2);
				pstmt2.setObject(1, dateHeure);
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
	 * Si dateHeureActuelle et photographeActuel sont fournis, la séance avec ces identifiants sera ignorée dans la vérification (utile pour la modification d'une séance existante).
	 * 
	 * @param photographe le photographe à vérifier
	 * @param dateHeure la date et heure de la séance
	 * @param duree la durée de la séance en minutes
	 * @return true si le photographe est disponible, false sinon
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static boolean photographeDisponibleDAO(Photographe photographe, LocalDateTime dateHeure, int duree) {
		return photographeDisponibleDAO(photographe, dateHeure, duree, null, null);
	}
	
	/**
	 * Vérifie si un photographe est disponible à une date et heure données, en tenant compte de la durée de la séance.
	 * Si dateHeureActuelle et photographeActuel sont fournis, la séance avec ces identifiants sera ignorée dans la vérification (utile pour la modification d'une séance existante).
	 * 
	 * @param photographe le photographe à vérifier
	 * @param dateHeure la date et heure de la séance
	 * @param duree la durée de la séance en minutes
	 * @param dateHeureActuelle dateHeure de la séance à ignorer (null si aucune)
	 * @param photographeActuel photographe de la séance à ignorer (null si aucun)
	 * @return true si le photographe est disponible, false sinon
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static boolean photographeDisponibleDAO(Photographe photographe, LocalDateTime dateHeure, int duree, LocalDateTime dateHeureActuelle, Photographe photographeActuel) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "SELECT dateHeure, duree FROM Seance WHERE photographe = ? AND DATE(dateHeure) = DATE(?) ";
			if (dateHeureActuelle != null && photographeActuel != null) {
				sql += "AND NOT (dateHeure = ? AND photographe = ?)";
			}
			
			try (PreparedStatement pstmt = connexion.prepareStatement(sql)) {
				pstmt.setInt(1, photographe.getId());
				pstmt.setObject(2, dateHeure);
				
				int paramIndex = 3;
				if (dateHeureActuelle != null && photographeActuel != null) {
					pstmt.setObject(paramIndex++, dateHeureActuelle);
					pstmt.setInt(paramIndex, photographeActuel.getId());
				}

				try (ResultSet rs = pstmt.executeQuery()) {
					while (rs.next()) {
						LocalDateTime debutExistant = rs.getObject("dateHeure", LocalDateTime.class);
						int dureeExistante = rs.getInt("duree");
						LocalDateTime finExistant = debutExistant.plusMinutes(dureeExistante);
						LocalDateTime finNouveau = dateHeure.plusMinutes(duree);

						if (dateHeure.isBefore(finExistant) && debutExistant.isBefore(finNouveau)) {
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
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static ArrayList<Seance> listerSeancesParClientDAO(Client client) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "SELECT * FROM Seance WHERE client = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setInt(1, client.getId());
			ResultSet rs = pstmt.executeQuery();
			ArrayList<Seance> seances = new ArrayList<>();
			while (rs.next()) {
				int photographeId = rs.getInt("photographe");
				Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(photographeId);
				
				Seance seance = new Seance(
					rs.getObject("dateHeure", LocalDateTime.class),
					rs.getInt("duree"),
					rs.getString("lieu"),
					photographe,
					client,
					rs.getString("type")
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
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static ArrayList<Seance> listerSeancesParPhotographeDAO(Photographe photographe) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "SELECT * FROM Seance WHERE photographe = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setInt(1, photographe.getId());
			ResultSet rs = pstmt.executeQuery();
			ArrayList<Seance> seances = new ArrayList<>();
			while (rs.next()) {
				int clientId = rs.getInt("client");
				Client client = ClientDAO.obtenirClientParIdDAO(clientId);
				
				Seance seance = new Seance(
					rs.getObject("dateHeure", LocalDateTime.class),
					rs.getInt("duree"),
					rs.getString("lieu"),
					photographe,
					client,
					rs.getString("type")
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
	
	
}
