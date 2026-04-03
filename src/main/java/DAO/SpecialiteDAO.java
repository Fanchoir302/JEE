package DAO;

import java.sql.*;
import java.util.ArrayList;


/** 
 * @swagger
 * components:
 *   schemas:
 *     SpecialiteDAO:
 *       type: object
 *       description: Data Access Object pour la gestion des specialites en base de donnees
 *       operations:
 *         estSpecialiste:
 *           description: Verifie si un photographe a une specialite donnee
 *         ajouterSpecialite:
 *           description: Ajoute une specialite a un photographe
 *         supprimerSpecialite:
 *           description: Supprime une specialite d'un photographe
 *         listerSpecialites:
 *           description: Recupere les specialites d'un photographe
 *         listerToutesSpecialites:
 *           description: Recupere la liste de toutes les specialites disponibles
 */
public class SpecialiteDAO {
    
    public static Boolean estSpecialiste(Integer idPhotographe, String specialite) {
        try {
            Connection connexion = GestionnaireBDD.getConnection();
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


    public static void ajouterSpecialite(Integer idPhotographe, String specialite) {
        try {
            Connection connexion = GestionnaireBDD.getConnection();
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


    public static void supprimerSpecialite(Integer idPhotographe, String specialite) {
        try {
            Connection connexion = GestionnaireBDD.getConnection();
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


    public static ArrayList<String> listerSpecialites(Integer idPhotographe) {
        try {
            Connection connexion = GestionnaireBDD.getConnection();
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
    

    public static ArrayList<String> listerToutesSpecialites() {
        try {
            Connection connexion = GestionnaireBDD.getConnection();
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
