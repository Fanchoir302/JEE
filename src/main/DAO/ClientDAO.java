package main.DAO;

import java.sql.*;
import java.util.ArrayList;
import GestionnaireBDD;
import main.entity.Client;

public class ClientDAO {
	public static ArrayList<Client> listerClientDAO() {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "SELECT * FROM Client";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery();
			ArrayList<Client> clients = new ArrayList<>();
			while (rs.next()) {
				Client client = new Client(
					rs.getString("nom"),
					rs.getString("mail"),
					rs.getString("adresse")
				);
				clients.add(client);
			}
			return clients;
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	public static void creerClientDAO(String nom, String mail, String adresse) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "INSERT INTO Client (nom, mail, adresse) VALUES (?, ?, ?)";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setString(1, nom);
			pstmt.setString(2, mail);
			pstmt.setString(3, adresse);
			pstmt.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	public static void modifierClientDAO(Int id, String nom, String mail, String adresse) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "UPDATE Client SET";
			if (nom != null) {
				sql += " nom = ?,";
			}
			if (mail != null) {
				sql += " mail = ?,";
			}
			if (adresse != null) {
				sql += " adresse = ?,";
			}
			sql = sql.substring(0, sql.length() - 1); // Supprimer la dernière virgule
			sql += " WHERE id = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			int paramIndex = 1;
			if (nom != null) {
				pstmt.setString(paramIndex++, nom);
			}
			if (mail != null) {
				pstmt.setString(paramIndex++, mail);
			}
			if (adresse != null) {
				pstmt.setString(paramIndex++, adresse);
			}
			pstmt.setInt(paramIndex, id);
			pstmt.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	public static void supprimerClientDAO(Int id) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "DELETE FROM Client WHERE id = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setString(1, id);
			pstmt.executeUpdate();
			
			String sql2 = "DELETE FROM Seance WHERE Client = ?";
			PreparedStatement pstmt2 = connexion.prepareStatement(sql2);
			pstmt2.setString(1, id);
			pstmt2.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}
}

