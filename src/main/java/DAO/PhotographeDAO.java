package DAO;

import java.sql.*;
import java.util.ArrayList;
import entity.Photographe;

public class PhotographeDAO {
	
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
					id,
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
	 * Permet de renvoyer un photographe à partir de son nom
	 * @param nom du photographe
	 * @return photographe 
	 */
	
	public static Photographe obtenirPhotographeParNomDAO(String nom) {
		// Récupérer le Photographe par son ID
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "SELECT * FROM Photographe WHERE nom = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setString(1, nom);
			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				ArrayList<String> specialites = SpecialiteDAO.listerSpecialites(rs.getInt("id"));
				return new Photographe(
					rs.getInt("id"),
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
					id,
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
	
	public static void creerPhotographeDAO(String nom, String email, ArrayList<String> specialites, boolean estActif) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "INSERT INTO Photographe (nom, email, estActif) VALUES (?, ?, ?)";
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
	
	public static ArrayList<Photographe> listerPhotographeParSpecialite(String specialite) {
	    try {
	        Connection connexion = GestionnaireBDD.getConnection();

	        String sql = 
	            "SELECT p.id, p.nom, p.email, p.estActif " +
	            "FROM EstSpecialiste e " +
	            "JOIN Photographe p ON e.photographe = p.id " +
	            "WHERE e.specialite = ?";

	        PreparedStatement pstmt = connexion.prepareStatement(sql);
	        pstmt.setString(1, specialite);

	        ResultSet rs = pstmt.executeQuery();
	        ArrayList<Photographe> photographes = new ArrayList<>();

	        while (rs.next()) {
	            int id = rs.getInt("id");
	            ArrayList<String> specialites = SpecialiteDAO.listerSpecialites(id);

	            Photographe photographe = new Photographe(
	                id,
	                rs.getString("nom"),
	                rs.getString("email"),
	                specialites,
	                rs.getBoolean("estActif")
	            );

	            photographes.add(photographe);
	        }

	        return photographes;

	    } catch (SQLException e) {
	        e.printStackTrace();
	        throw new RuntimeException("Erreur BDD", e);
	    }
	}

}
