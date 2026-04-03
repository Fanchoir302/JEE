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

/** 
 * @swagger
 * components:
 *   schemas:
 *     SeanceDAO:
 *       type: object
 *       description: Data Access Object pour la gestion des seances en base de donnees
 *       operations:
 *         listerSeanceDAO:
 *           description: Recupere la liste de toutes les seances
 *         creerSeanceDAO:
 *           description: Cree une nouvelle seance avec verifications
 *         supprimerSeanceDAO:
 *           description: Supprime une seance
 *         modifierSeanceDAO:
 *           description: Modifie une seance existante
 *         changerStatutSeanceConfirmeeDAO:
 *           description: Confirme une seance
 *         changerStatutSeanceAnnuleeDAO:
 *           description: Annule une seance
 *         photographeDisponibleDAO:
 *           description: Verifie la disponibilite d'un photographe
 *         listerSeancesParClientDAO:
 *           description: Recupere les seances d'un client
 *         listerSeancesParPhotographeDAO:
 *           description: Recupere les seances d'un photographe
 */
public class SeanceDAO {
	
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

	public static boolean photographeDisponibleDAO(Photographe photographe, LocalDateTime dateHeure, int duree) {
		return photographeDisponibleDAO(photographe, dateHeure, duree, null, null);
	}
	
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
