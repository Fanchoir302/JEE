package com.jee.DAO;
import com.jee.entity.Photographe;
import java.sql.*;
import java.util.ArrayList;

public class PhotographeDAO {
	
	private static GestionnaireBDD gestionnaireBDD;
	
	public static ArrayList<Photographe> listerPhotographeDAO() throws SQLException {

	    String sql = """
	        SELECT p.id, p.nom, p.email, p.estActif, es.specialite
	        FROM Photographe p
	        LEFT JOIN EstSpecialiste es ON p.id = es.photographe
	        ORDER BY p.id
	    """;

	    PreparedStatement pstmt = gestionnaireBDD.getConnection().prepareStatement(sql);
	    ResultSet rs = pstmt.executeQuery();

	    ArrayList<Photographe> photographes = new ArrayList<>();

	    Photographe photographe = null;
	    int lastId = -1;

	    while (rs.next()) {

	        int id = rs.getInt("id");

	        // Si on change de photographe → on en crée un nouveau
	        if (id != lastId) {

	            // Si ce n'est pas le premier, on ajoute le précédent à la liste
	            if (photographe != null) {
	                photographes.add(photographe);
	            }

	            // Nouveau photographe
	            photographe = new Photographe(
	                rs.getString("nom"),
	                rs.getString("email"),
	                new ArrayList<>(),
	                rs.getBoolean("estActif")
	            );

	            lastId = id;
	        }

	        // Ajouter la spécialité si elle existe
	        String spe = rs.getString("specialite");
	        if (spe != null) {
	            photographe.getSpecialites().add(spe);
	        }
	    }

	    // Ajouter le dernier photographe
	    if (photographe != null) {
	        photographes.add(photographe);
	    }

	    return photographes;
	}

	
	public static void creerPhotographeDAO(String nom, String mail, Boolean estActif) throws SQLException {
    String sql = "INSERT INTO Photographe (nom, mail, estActif) VALUES (?, ?, ?)";
    PreparedStatement pstmt = gestionnaireBDD.getConnection().prepareStatement(sql);
    pstmt.setString(1, nom);
    pstmt.setString(2, mail);
    pstmt.setBoolean(3, estActif);
    pstmt.executeUpdate();
}

	
	
	public static void modifierPhotographeDAO(int id, String nom, String mail) throws SQLException {

	    StringBuilder sql = new StringBuilder("UPDATE Photographe SET ");
	    ArrayList<Object> params = new ArrayList<>();

	    if (nom != null) {
	        sql.append("nom = ?, ");
	        params.add(nom);
	    }

	    if (mail != null) {
	        sql.append("email = ?, ");
	        params.add(mail);
	    }

	    // Vérifier qu'il y a au moins un champ à modifier
	    if (params.isEmpty()) {
	        throw new IllegalArgumentException("Aucun champ à modifier");
	    }

	    // Retirer la dernière virgule + espace
	    sql.setLength(sql.length() - 2);

	    sql.append(" WHERE id = ?");
	    params.add(id);

	    PreparedStatement pstmt = gestionnaireBDD.getConnection().prepareStatement(sql.toString());

	    // Remplir les paramètres
	    for (int i = 0; i < params.size(); i++) {
	        pstmt.setObject(i + 1, params.get(i));
	    }

	    pstmt.executeUpdate();
	}

	
	public static void supprimerPhotographeDAO(int id) throws SQLException {
		String sql = "DELETE FROM Photographe WHERE id = ?";
		PreparedStatement pstmt = gestionnaireBDD.getConnection().prepareStatement(sql);
		pstmt.setInt(1, id);
		pstmt.executeUpdate();
		
		/*String sql = "DELETE FROM Seance WHERE Photographe = ?";
		PreparedStatement pstmt = gestionnaireBDD.getConnection().prepareStatement(sql);
		pstmt.setInt(1, id);
		pstmt.executeUpdate();*/
		
	}
	
	/*public static void changerStatutPhotographeDAO(int id) {
		String sql = "SELECT estActif FROM Photographe WHERE id = ?";
		PreparedStatement pstmt = gestionnaireBDD.getConnection().prepareStatement(sql);
		pstmt.setInt(1, id);
		ResultSet rs = pstmt.executeQuery();
		Boolean activite = rs.getBoolean("estActif");
		if (activite) {
			String sql = "UPDATE Seance SET estActif = inactif";
		}
		else {
			String sql = "UPDATE Seance SET estActif = actif";
		}
		pstmt.executeUpdate();
	}*/

	public static void ajouterSpecialitePhotographeDAO(int id_photographe, String specialite) throws SQLException {
		String sql = "INSERT INTO EstSpecialiste (specialite, photographe) VALUES (?, ?)";
		PreparedStatement pstmt = gestionnaireBDD.getConnection().prepareStatement(sql);
		pstmt.setString(1, specialite);
		pstmt.setInt(2, id_photographe);
		pstmt.executeUpdate();
	}

	public static void supprimerSpecialitePhotographeDAO(int id_photographe, String specialite) throws SQLException {
		String sql = "DELETE FROM EstSpecialite WHERE photographe = ? and specialite = ?";
		PreparedStatement pstmt = gestionnaireBDD.getConnection().prepareStatement(sql);
		pstmt.setInt(1, id_photographe);
		pstmt.setString(2, specialite);
		pstmt.executeUpdate();
		}

	public static Photographe photographeParId(int id) throws SQLException {

		String sql = """
			SELECT p.id, p.nom, p.email, p.estActif, es.specialite
			FROM Photographe p
			LEFT JOIN EstSpecialiste es ON p.id = es.photographe
			WHERE p.id = ?
		""";

		PreparedStatement pstmt = gestionnaireBDD.getConnection().prepareStatement(sql);
		pstmt.setInt(1, id);

		ResultSet rs = pstmt.executeQuery();

		Photographe photographe = null;
		ArrayList<String> specialites = new ArrayList<>();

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
	public static ArrayList<Integer> listerIdPhotographeDAO() throws SQLException{
		String sql = "SELECT id FROM Photographe";
		PreparedStatement pstmt = gestionnaireBDD.getConnection().prepareStatement(sql);
		ResultSet rs = pstmt.executeQuery();
		ArrayList<Integer> listeId = new ArrayList<>();
		while (rs.next()) {
			int id = rs.getInt("id");
			listeId.add(id);
		}
		return listeId;
	}

}
