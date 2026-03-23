package gestionnaire;

import java.sql.*;
import java.util.ArrayList;

public class PhotographeDAO {
	
	public static ArrayList<Photographe> listerPhotgrapheDAO() {
		String sql = "SELECT * FROM Photographe";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		ResultSet rs = pstmt.executeQuery();
		ArrayList<Seance> photographes = new ArrayList<>();
		while (rs.next()) {
			Photographe photographe = new Photographe(
				rs.getString("nom"),
				rs.getString("mail"),
				rs.getString("specialite"),
				rs.getInt("statut")
			);
			photographes.add(photographe);
		}
		return photographes;
	}
	
	public static void creerPhotographeDAO(String nom, String mail, Boolean estActif) throws SQLException {
    String sql = "INSERT INTO Photographe (nom, mail, estActif) VALUES (?, ?, ?)";
    PreparedStatement pstmt = connection.prepareStatement(sql);
    pstmt.setString(1, nom);
    pstmt.setString(2, mail);
    pstmt.setBoolean(3, estActif);
    pstmt.executeUpdate();
}

	public static void ajouterSpecialitePhotographeDAO(int id, String specialite) throws SQLException {
		String sql = "INSERT INTO EstSpecialiste (specialite, photographe) VALUES (?, ?)";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, specialite);
		pstmt.setInt(2, id);
		pstmt.executeUpdate();
	}

	
	public static void modifierPhotgrapheDAO(Int id, String nom, String mail, String specialites) {
		String sql = "UPDATE Photographe JOIN  SET";
		(if nom != null) {
			sql += " nom = ?,";
		}
		(if mail != null) {
			sql += " mail = ?,";
		}
		(if specialites != null) {
			sql += " specialites = ?,";
		}
		sql = sql.substring(0, sql.length() - 1); // Supprimer la dernière virgule
		sql += " WHERE id = ?";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		int paramIndex = 1;
		if (nom != null) {
			pstmt.setString(paramIndex++, nom);
		}
		if (mail != null) {
			pstmt.setString(paramIndex++, mail);
		}
		if (specialites != null) {
			pstmt.setString(paramIndex++, specialites);
		}
		pstmt.setString(paramIndex, id);
		pstmt.executeUpdate();
	}
	
	public static void supprimerPhotgrapheDAO(Int id) {
		String sql = "DELETE FROM Photographe WHERE id = ?";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, id);
		pstmt.executeUpdate();
		
		String sql = "DELETE FROM Seance WHERE Photographe = ?";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, id);
		pstmt.executeUpdate();
	}
	
	public static void changerStatutPhotographeDAO(Int id) {
		String sql = "SELECT estActif FROM Photographe WHERE id = ?";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, id);
		ResultSet rs = pstmt.executeQuery();
		String activite = rs.getString("estActif");
		if (activite = "actif") {
			String sql = "UPDATE Seance SET estActif = inactif";
		}
		else {
			String sql = "UPDATE Seance SET estActif = actif";
		}
		pstmt.executeUpdate();
	}
}
