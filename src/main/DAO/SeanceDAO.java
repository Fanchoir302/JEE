package gestionnaire;

import java.sql.*;

public class SeanceDAO {
	
	public static void listerSeanceDAO() {
		
	}
	
	
	public static void creerSeanceDAO(Int id, Date date, Int heure, Int duree, String lieu, String type, Photographe photographe, Client client) {
	//pas deux séances en même tps avec le même photographe
	//pas de séances dans le passé
		String sql = "INSERT INTO Seance (date, heure, duree, lieu, type, photographe, client) VALUES (?, ?, ?, ?, ?, ?, ?)";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, date);
		pstmt.setString(2, heure);
		pstmt.setString(3, duree);
		pstmt.setString(4, lieu);
		pstmt.setString(5, type);
		pstmt.setString(6, photographe);
		pstmt.setString(7, client);
		pstmt.executeUpdate();
	}
	
	public static void supprimerSeanceDAO(Int id) {
		String sql = "DELETE FROM Seance WHERE id = ?";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, id);
		pstmt.executeUpdate();
	}
	
	public static void modifierSeanceDAO(Int id, Date date, Int heure, Int duree, String lieu, String type, Photographe photographe, Client client) {
		//pas deux séances en même tps avec le même photographe
		//pas de séances dans le passé
		String sql = "UPDATE Seance SET date = ?, heure = ?, duree = ?, lieu = ?, type = ?, photographe = ?, client = ?  WHERE id = ?";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, date);
		pstmt.setString(2, heure);
		pstmt.setString(3, duree);
		pstmt.setString(4, lieu);
		pstmt.setString(5, type);
		pstmt.setString(6, photographe);
		pstmt.setString(7, client);
		pstmt.setString(8, id);
		pstmt.executeUpdate();
	}
	
	
}
