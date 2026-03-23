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

	
	
	public static void modifierPhotographeDAO(Int id, String nom, String mail) {
		String sql = "UPDATE Photographe SET";
		(if nom != null) {
			sql += " nom = ?,";
		}
		(if mail != null) {
			sql += " mail = ?,";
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
		pstmt.setString(paramIndex, id);
		pstmt.executeUpdate();
	}
	
	public static void supprimerPhotographeDAO(Int id) {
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

	public static void ajouterSpecialitePhotographeDAO(int id_photographe, String specialite) throws SQLException {
		String sql = "INSERT INTO EstSpecialiste (specialite, photographe) VALUES (?, ?)";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, specialite);
		pstmt.setInt(2, id_photographe);
		pstmt.executeUpdate();
	}

	public static void supprimerSpecialitePhotgrapheDAO(Int id_photographe, String specialite) {
		String sql = "DELETE FROM EstSpecialite WHERE photographe = ? and specialite = ?";
		pstmt.setInt(1, id_photographe);
		pstmt.setString(2, specialite);
		pstmt.executeUpdate();
		}

	public static Photographe photographeParId(int id) {

		String sql = """
			SELECT p.id, p.nom, p.email, p.estActif, es.specialite
			FROM Photographe p
			LEFT JOIN EstSpecialiste es ON p.id = es.photographe
			WHERE p.id = ?
		""";

		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setInt(1, id);

		ResultSet rs = pstmt.executeQuery();

		Photographe photographe = null;
		List<String> specialites = new ArrayList<>();

		while (rs.next()) {

			if (photographe == null) {
				photographe = new Photographe(
					rs.getString("nom"),
					rs.getString("email"),
					specialites,
					rs.getBoolean("estActif")
				);
			}

			// Ajouter la spécialité si elle existe
			String spe = rs.getString("specialite");
			if (spe != null) {
				specialites.add(spe);
			}
		}

    	return photographe;
}
	public static Arraylist<Integer> listerIdPhotographeDAO(){
		String sql = "SELECT id FROM Photographe";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		ResultSet rs = pstmt.executeQuery();
		ArrayList<Integer> listeId = new ArrayList<>();
		while (rs.next()) {
			int id = rs.getInt("id");
			listeId.add(id);
		}
		return listeId;
	}

}
