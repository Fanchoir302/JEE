package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import DAO.GestionnaireBDD;
import entity.Client;
import entity.Photographe;
import DAO.SpecialiteDAO;

public class PhotographeDAO {
	
	/**
	 * Récupère un photographe par son ID.
	 * 
	 * @param id l'ID du photographe à récupérer
	 * @return l'objet Photographe correspondant à l'ID, ou null si aucun photographe trouvé
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static Photographe obtenirPhotographeParIdDAO(int id) {
		// Récupérer le Photographe par son ID
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "SELECT * FROM Photographe WHERE id = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setInt(1, id);
			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				ArrayList<String> specialites = SpecialiteDAO.listerSpecialites(id);
				return new Photographe(
					rs.getString("nom"),
					rs.getString("email"),
					specialites,
					rs.getBoolean("estActif")
				);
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
	 * Récupère la liste de tous les photographes.
	 * 
	 * @return ArrayList contenant tous les photographes de la base de données
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static ArrayList<Photographe> listerPhotographeDAO() {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "SELECT * FROM Photographe";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery();
			ArrayList<Photographe> photographes = new ArrayList<>();
			while (rs.next()) {
				int id = rs.getInt("id");
				ArrayList<String> specialites = SpecialiteDAO.listerSpecialites(id);
				Photographe photographe = new Photographe(
					rs.getString("nom"),
					rs.getString("email"),
					specialites,
					rs.getBoolean("estActif")
				);
				photographe.setId(rs.getInt("id"));
				photographes.add(photographe);
			}
			return photographes;
		}
		catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur BDD", e);
        }
	}
	
	/**
	 * Récupère la liste de tous les IDs des photographes.
	 * 
	 * @return ArrayList contenant tous les IDs des photographes
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static ArrayList<Integer> listerIdPhotographeDAO() {
		String sql = "SELECT id FROM Photographe";
		Connection connexion;
		try {
			connexion = GestionnaireBDD.getConnection();
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery();
			ArrayList<Integer> listeId = new ArrayList<>();
			while (rs.next()) {
				int id = rs.getInt("id");
				listeId.add(id);
			}
			return listeId;			
		} 
		catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur BDD", e);
        }
	}
	
	/**
	 * Crée un nouveau photographe dans la base de données.
	 * Insère le photographe et ajoute ses spécialités.
	 * 
	 * @param nom le nom du photographe
	 * @param email l'email du photographe
	 * @param specialites la liste des spécialités du photographe (peut être null)
	 * @param estActif le statut d'activité du photographe
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void creerPhotographeDAO(String nom, String email, ArrayList<String> specialites, boolean estActif) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "INSERT INTO Photographe (nom, mail, estActif) VALUES (?, ?, ?)";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setString(1, nom);
			pstmt.setString(2, email);
			pstmt.setBoolean(3, estActif);
			pstmt.executeUpdate();
			
			// Récupérer l'id du photographe créé
			String sqlId = "SELECT id FROM Photographe WHERE nom = ? AND email = ?";
			PreparedStatement pstmtId = connexion.prepareStatement(sqlId);
			pstmtId.setString(1, nom);
			pstmtId.setString(2, email);
			ResultSet rs = pstmtId.executeQuery();
			
			if (rs.next()) {
				int id = rs.getInt("id");
				// Ajouter les spécialités
				if (specialites != null) {
					for (String specialite : specialites) {
						SpecialiteDAO.ajouterSpecialite(id, specialite);
					}
				}
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	/**
	 * Modifie les informations d'un photographe existant.
	 * Met à jour le nom et l'email, et remplace les spécialités.
	 * 
	 * @param id l'ID du photographe à modifier
	 * @param nom le nouveau nom (null pour ne pas modifier)
	 * @param email le nouvel email (null pour ne pas modifier)
	 * @param specialites la nouvelle liste de spécialités (null pour ne pas modifier)
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void modifierPhotographeDAO(int id, String nom, String email, ArrayList<String> specialites) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "UPDATE Photographe SET";
			if (nom != null) {
				sql += " nom = ?,";
			}
			if (email != null) {
				sql += " email = ?,";
			}
			sql = sql.substring(0, sql.length() - 1); // Supprimer la dernière virgule
			sql += " WHERE id = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			int paramIndex = 1;
			if (nom != null) {
				pstmt.setString(paramIndex++, nom);
			}
			if (email != null) {
				pstmt.setString(paramIndex++, email);
			}
			pstmt.setInt(paramIndex, id);
			pstmt.executeUpdate();
			
			// Supprimer les anciennes spécialités
			ArrayList<String> anciennesSpecialites = SpecialiteDAO.listerSpecialites(id);
			for (String specialite : anciennesSpecialites) {
				SpecialiteDAO.supprimerSpecialite(id, specialite);
			}
			
			// Ajouter les nouvelles spécialités
			if (specialites != null) {
				for (String specialite : specialites) {
					SpecialiteDAO.ajouterSpecialite(id, specialite);
				}
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	/**
	 * Supprime un photographe de la base de données.
	 * Supprime d'abord ses spécialités et ses séances associées.
	 * 
	 * @param id l'ID du photographe à supprimer
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void supprimerPhotographeDAO(int id) {
		try {
			// Supprimer les spécialités du photographe
			ArrayList<String> specialites = SpecialiteDAO.listerSpecialites(id);
			for (String specialite : specialites) {
				SpecialiteDAO.supprimerSpecialite(id, specialite);
			}
			
			Connection connexion = GestionnaireBDD.getConnection();
			String sql1 = "DELETE FROM Photographe WHERE id = ?";
			PreparedStatement pstmt1 = connexion.prepareStatement(sql1);
			pstmt1.setInt(1, id);
			pstmt1.executeUpdate();
			
			String sql2 = "DELETE FROM Seance WHERE Photographe = ?";
			PreparedStatement pstmt2 = connexion.prepareStatement(sql2);
			pstmt2.setInt(1, id);
			pstmt2.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	/**
	 * Change le statut d'activité d'un photographe.
	 * Bascule entre actif et inactif.
	 * 
	 * @param id l'ID du photographe dont changer le statut
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void changerStatutPhotographeDAO(int id) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "SELECT estActif FROM Photographe WHERE id = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setInt(1, id);
			ResultSet rs = pstmt.executeQuery();
			String activite = rs.getString("estActif");
			if (activite.equals("actif")) {
				String sql1 = "UPDATE Seance SET estActif = 'inactif'";
				PreparedStatement pstmt1 = connexion.prepareStatement(sql1);
				pstmt1.executeUpdate();
			}
			else {
				String sql2 = "UPDATE Seance SET estActif = 'actif'";
				PreparedStatement pstmt2 = connexion.prepareStatement(sql2);
				pstmt2.executeUpdate();
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}
}
