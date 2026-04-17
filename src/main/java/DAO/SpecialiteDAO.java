package DAO;

import java.sql.*;
import java.util.ArrayList;



public class SpecialiteDAO {

    /**
     * Vérifie si un photographe possède une spécialité donnée.
     * Effectue une connexion automatique à la base de données.
     *
     * @param idPhotographe l'identifiant du photographe
     * @param specialite la spécialité à vérifier
     * @return true si le photographe possède cette spécialité, false sinon
     * @throws RuntimeException en cas d'erreur de base de données
     */
    public static Boolean estSpecialiste(Integer idPhotographe, String specialite){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return estSpecialiste(idPhotographe, specialite, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}
    
    public static Boolean estSpecialiste(Integer idPhotographe, String specialite, Connection connexion){
        try {
            
            String sql = "SELECT * FROM EstSpecialiste WHERE photographe = ? AND specialite LIKE ?";
            PreparedStatement pstmt = connexion.prepareStatement(sql);
            pstmt.setInt(1, idPhotographe);
            pstmt.setString(2, "%" + specialite + "%");
            ResultSet rs = pstmt.executeQuery();
            return rs.next(); // Retourne true si un photographe avec la spécialité est trouvé
        }
        catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur BDD", e);
        }
    }


    /**
     * Ajoute une spécialité à un photographe.
     * Effectue une connexion automatique à la base de données.
     *
     * @param idPhotographe l'identifiant du photographe
     * @param specialite la spécialité à ajouter
     * @throws RuntimeException en cas d'erreur de base de données
     */
    public static void ajouterSpecialite(Integer idPhotographe, String specialite){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			ajouterSpecialite(idPhotographe, specialite, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}

    public static void ajouterSpecialite(Integer idPhotographe, String specialite, Connection connexion) {
        try {
            
            String sql = "INSERT INTO EstSpecialiste (photographe, specialite) VALUES (?, ?)";
            PreparedStatement pstmt = connexion.prepareStatement(sql);
            pstmt.setInt(1, idPhotographe);
            pstmt.setString(2, specialite);
            pstmt.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur BDD", e);
        }
    }


    public static void supprimerSpecialite(Integer idPhotographe, String specialite){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			supprimerSpecialite(idPhotographe, specialite, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}


    public static void supprimerSpecialite(Integer idPhotographe, String specialite, Connection connexion) {
        try {
            String sql = "DELETE FROM EstSpecialiste WHERE photographe = ? AND specialite LIKE ?";
            PreparedStatement pstmt = connexion.prepareStatement(sql);
            pstmt.setInt(1, idPhotographe);
            pstmt.setString(2, "%" + specialite + "%");
            pstmt.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur BDD", e);
        }
    }

    public static ArrayList<String> listerSpecialites(Integer idPhotographe){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return listerSpecialites(idPhotographe, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}

    public static ArrayList<String> listerSpecialites(Integer idPhotographe, Connection connexion) {
        try {
            
            String sql = "SELECT specialite FROM EstSpecialiste WHERE photographe = ?";
            PreparedStatement pstmt = connexion.prepareStatement(sql);
            pstmt.setInt(1, idPhotographe);
            ResultSet rs = pstmt.executeQuery();
            ArrayList<String> specialites = new ArrayList<>();
            while (rs.next()) {
                specialites.add(rs.getString("specialite"));
            }
            return specialites;
        }
        catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur BDD", e);
        }
    }
    


    /**
     * Récupère la liste de toutes les spécialités disponibles.
     * Effectue une connexion automatique à la base de données.
     *
     * @return une ArrayList contenant toutes les spécialités
     * @throws RuntimeException en cas d'erreur de base de données
     */
    public static ArrayList<String> listerToutesSpecialites(){
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return listerToutesSpecialites( connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}

	}
    
    public static ArrayList<String> listerToutesSpecialites(Connection connexion) {
        try {
            String sql = "SELECT nom FROM Specialite";
            PreparedStatement pstmt = connexion.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            ArrayList<String> specialites = new ArrayList<>();
            while (rs.next()) {
                specialites.add(rs.getString("nom"));
            }
            return specialites;
        }
        catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur BDD", e);
        }
    }
}
