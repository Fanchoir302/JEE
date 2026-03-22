package gestionnaire;

import java.sql.*;
import java.util.ArrayList;

public class ClientDAO {
	public static ArrayList<Client> listerClientDAO() {
		String sql = "SELECT * FROM Client";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		ResultSet rs = pstmt.executeQuery();
		ArrayList<Client> clients = new ArrayList<>();
		while (rs.next()) {
			Client Client = new Client(
				rs.getString("nom"),
				rs.getString("email"),
				rs.getString("adresse"),
			);
			clients.add(Client);
		}
		return clients;
	}
	
	public static void creerClientDAO(String nom, String email, String adresse) {
		String sql = "INSERT INTO Client (nom, email, adresse) VALUES (?, ?, ?)";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, nom);
		pstmt.setString(2, email);
		pstmt.setString(3, adresse);
		pstmt.executeUpdate();
	}
	
	public static void modifierClientDAO(Int id, String nom, String email, String adresse) {
		String sql = "UPDATE Client SET";
		(if nom != null) {
			sql += " nom = ?,";
		}
		(if email != null) {
			sql += " email = ?,";
		}
		(if adresse != null) {
			sql += " adresse = ?,";
		}
		sql = sql.substring(0, sql.length() - 1); // Supprimer la dernière virgule
		sql += " WHERE id = ?";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		int paramIndex = 1;
		if (nom != null) {
			pstmt.setString(paramIndex++, nom);
		}
		if (email != null) {
			pstmt.setString(paramIndex++, email);
		}
		if (adresse != null) {
			pstmt.setString(paramIndex++, adresse);
		}
		pstmt.setString(paramIndex, id);
		pstmt.executeUpdate();
	}
	
	public static void supprimerClientDAO(Int id) {
		String sql = "DELETE FROM Client WHERE id = ?";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, id);
		pstmt.executeUpdate();
		
		String sql = "DELETE FROM Client WHERE Client = ?";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, id);
		pstmt.executeUpdate();
	}

	public static Arraylist<Integer> listerIdClientDAO(){
		String sql = "SELECT id FROM Client";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		ResultSet rs = pstmt.executeQuery();
		ArrayList<Integer> listeId = new ArrayList<>();
		while (rs.next()) {
			int id = rs.getInt("id");
			listeId.add(id);
		}
		return listeId;
	}

	public static Client clientParId(Int id){
		String sql = "SELECT * FROM Client WHERE id = ?";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		ResultSet rs = pstmt.executeQuery();
		Client Client = new Client(
				rs.getString("nom"),
				rs.getString("eemail"),
				rs.getString("adresse"),
			);
		return Client; 
	}
}
