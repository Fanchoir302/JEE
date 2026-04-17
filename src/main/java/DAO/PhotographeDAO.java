package DAO;

import java.sql.*;
import java.util.ArrayList;

import entity.Photographe;

/**
 * Data Access Object pour la gestion des photographes en base de données.
 * Cette classe fournit des méthodes pour récupérer, créer, modifier et supprimer des photographes
 * ainsi que gérer leurs spécialités et leur statut actif/inactif.
 */

public class PhotographeDAO {

	/**
	 * Récupère un photographe à partir de son identifiant, incluant ses spécialités.
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @param id l'identifiant unique du photographe
	 * @return l'objet Photographe correspondant, ou null si non trouvé
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static Photographe obtenirPhotographeParIdDAO(int id) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return obtenirPhotographeParIdDAO(id, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}

	
	/**
	 * Récupère un photographe à partir de son identifiant, incluant ses spécialités.
	 * Utilise une connexion existante (utile pour les tests ou les transactions).
	 *
	 * @param id l'identifiant unique du photographe
	 * @param connexion la connexion à la base de données à utiliser
	 * @return l'objet Photographe correspondant, ou null si non trouvé
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static Photographe obtenirPhotographeParIdDAO(int id, Connection connexion) {
		// Récupérer le Photographe par son ID
		try {
			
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

	/**
	 * Récupère un photographe à partir de son nom, incluant ses spécialités.
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @param nom le nom du photographe
	 * @return l'objet Photographe correspondant, ou null si non trouvé
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static Photographe obtenirPhotographeParNomDAO(String nom) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return obtenirPhotographeParNomDAO(nom, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}

	
	public static Photographe obtenirPhotographeParNomDAO(String nom, Connection connexion) {
		// Récupérer le Photographe par son ID
		try {
			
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

	/**
	 * Récupère la liste complète de tous les photographes, incluant leurs spécialités.
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @return une ArrayList contenant tous les photographes
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static ArrayList<Photographe> listerPhotographeDAO() {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return listerPhotographeDAO(connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}


	public static ArrayList<Photographe> listerPhotographeDAO(Connection connexion) {
		try {
			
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
	
	public static ArrayList<Photographe> listerPhotographesActifsDAO() {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			String sql = "SELECT * FROM Photographe WHERE estActif = 1";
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

	/**
	 * Récupère la liste des identifiants de tous les photographes.
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @return une ArrayList contenant les identifiants de tous les photographes
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static ArrayList<Integer> listerIdPhotographeDAO(){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return listerIdPhotographeDAO(connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}


	public static ArrayList<Integer> listerIdPhotographeDAO(Connection connexion) {
		String sql = "SELECT id FROM Photographe";
		try {
			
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
	 * Crée un nouveau photographe avec ses spécialités dans la base de données.
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @param nom le nom du photographe
	 * @param email l'adresse email du photographe
	 * @param specialites la liste des spécialités du photographe
	 * @param estActif le statut d'activité du photographe
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void creerPhotographeDAO(String nom, String email, ArrayList<String> specialites, boolean estActif){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			creerPhotographeDAO(nom, email, specialites, estActif, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}

	
	public static void creerPhotographeDAO(String nom, String email, ArrayList<String> specialites, boolean estActif, Connection connexion) {
		try {
			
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
	


	/**
	 * Modifie les données d'un photographe existant, incluant ses spécialités.
	 * Effectue une connexion automatique à la base de données.
	 * Les paramètres null ne sont pas modifiés.
	 *
	 * @param id l'identifiant du photographe à modifier
	 * @param nom le nouveau nom (null pour ne pas modifier)
	 * @param email la nouvelle adresse email (null pour ne pas modifier)
	 * @param specialites la nouvelle liste de spécialités (null pour ne pas modifier)
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void modifierPhotographeDAO(int id, String nom, String email, ArrayList<String> specialites){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			modifierPhotographeDAO(id, nom, email, specialites, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}

	public static void modifierPhotographeDAO(int id, String nom, String email, ArrayList<String> specialites,Connection connexion) {
		try {
			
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
	 * Supprime un photographe et toutes ses spécialités de la base de données.
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @param id l'identifiant du photographe à supprimer
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void supprimerPhotographeDAO(int id){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			supprimerPhotographeDAO(id, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}
	
	public static void supprimerPhotographeDAO(int id, Connection connexion) {
		try {
			// Supprimer les spécialités du photographe
			ArrayList<String> specialites = SpecialiteDAO.listerSpecialites(id);
			for (String specialite : specialites) {
				SpecialiteDAO.supprimerSpecialite(id, specialite);
			}
			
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
	


	public static void changerStatutPhotographeDAO(int id){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			changerStatutPhotographeDAO(id, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}


	public static void changerStatutPhotographeDAO(int id, Connection connexion) {
		try {
			System.out.println("DEBUG: Tentative de changement de statut pour id=" + id);
			
			// Récupérer le statut actuel
			String sql = "SELECT estActif FROM Photographe WHERE id = ?";
			PreparedStatement pstmt = connexion.prepareStatement(sql);
			pstmt.setInt(1, id);
			ResultSet rs = pstmt.executeQuery();
			
			boolean nouveauStatut = false;
			if (rs.next()) {
				boolean estActif = rs.getBoolean("estActif");
				System.out.println("DEBUG: Statut actuel = " + estActif + ", nouveau statut = " + !estActif);
				nouveauStatut = !estActif;
			} else {
				System.out.println("DEBUG: Photographe avec id=" + id + " non trouvé!");
			}
			
			// Fermer les ressources de la première requête
			rs.close();
			pstmt.close();
			
			// Si le nouveau statut est inactif, supprimer toutes ses séances
			if (!nouveauStatut) {
				String sqlDeleteSeances = "DELETE FROM Seance WHERE Photographe = ? AND (status = ? OR status = ?)";
				PreparedStatement pstmtDeleteSeances = connexion.prepareStatement(sqlDeleteSeances);
				pstmtDeleteSeances.setInt(1, id);
				pstmtDeleteSeances.setString(2, "PLANIFIEE");
				pstmtDeleteSeances.setString(3, "CONFIRMEE");
				int seancesDeleted = pstmtDeleteSeances.executeUpdate();
				System.out.println("DEBUG: " + seancesDeleted + " séances supprimées pour le photographe id=" + id);
				pstmtDeleteSeances.close();
			}
			
			// Mettre à jour le statut du photographe
			String sqlUpdate = "UPDATE Photographe SET estActif = ? WHERE id = ?";
			PreparedStatement pstmtUpdate = connexion.prepareStatement(sqlUpdate);
			pstmtUpdate.setBoolean(1, nouveauStatut);
			pstmtUpdate.setInt(2, id);
			int rowsAffected = pstmtUpdate.executeUpdate();
			System.out.println("DEBUG: Lignes affectées par UPDATE = " + rowsAffected);
			pstmtUpdate.close();
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}




	public static ArrayList<Photographe> listerPhotographeParSpecialite(String specialite){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return listerPhotographeParSpecialite(specialite, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}
	
	public static ArrayList<Photographe> listerPhotographeParSpecialite(String specialite, Connection connexion) {
	    try {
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
	
	/**
	 * Récupère la liste des photographes actifs ayant une spécialité donnée.
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @param specialite la spécialité recherchée
	 * @return une ArrayList des photographes actifs ayant cette spécialité
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static ArrayList<Photographe> listerPhotographesActifsParSpecialite(String specialite) {
	    try {
	        Connection connexion = GestionnaireBDD.getConnection();

	        String sql = 
	            "SELECT p.id, p.nom, p.email, p.estActif " +
	            "FROM EstSpecialiste e " +
	            "JOIN Photographe p ON e.photographe = p.id " +
	            "WHERE e.specialite = ? AND p.estActif = 1";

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


	public static ArrayList<Object[]> top5PhotographeParNombreSeances(){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return top5PhotographeParNombreSeances(connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}


	public static ArrayList<Object[]> top5PhotographeParNombreSeances(Connection connexion) {
	    try {
	        

	        String sql = 
	            "SELECT p.id, p.nom, " +
	            "(SELECT COUNT(*) FROM Seance WHERE Photographe = p.id AND status = 'TERMINEE') AS nbSeances " +
	            "FROM Photographe p " +
	            "ORDER BY nbSeances DESC " +
	            "LIMIT 5";

	        PreparedStatement pstmt = connexion.prepareStatement(sql);
	        ResultSet rs = pstmt.executeQuery();
	        ArrayList<Object[]> couples = new ArrayList<>();

	        while (rs.next()) {
	            int id = rs.getInt("id");
	            String nom = rs.getString("nom");
	            int nbSeances = rs.getInt("nbSeances");
	            couples.add(new Object[]{id, nom, nbSeances});
	        }

	        return couples;

	    } catch (SQLException e) {
	        e.printStackTrace();
	        throw new RuntimeException("Erreur BDD", e);
	    }
	}


	public static ArrayList<Object[]> top5PhotographesParDureeCumuleeSeances(){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return top5PhotographesParDureeCumuleeSeances(connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}


	public static ArrayList<Object[]> top5PhotographesParDureeCumuleeSeances(Connection connexion) {
		try {
			

			String sql = 
				"SELECT p.id, p.nom, " +
				"(SELECT COALESCE(SUM(duree), 0) FROM Seance WHERE Photographe = p.id AND status = 'TERMINEE') AS dureeCumulee " +
				"FROM Photographe p " +
				"ORDER BY dureeCumulee DESC " +
				"LIMIT 5";

			PreparedStatement pstmt = connexion.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery();
			ArrayList<Object[]> couples = new ArrayList<>();

			while (rs.next()) {
				int id = rs.getInt("id");
				String nom = rs.getString("nom");
				int dureeCumulee = rs.getInt("dureeCumulee");
				couples.add(new Object[]{id, nom, dureeCumulee});
			}

			return couples;

		} catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}

}
