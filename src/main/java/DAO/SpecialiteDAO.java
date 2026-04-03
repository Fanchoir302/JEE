package DAO;

import java.sql.*;
import java.util.ArrayList;
import DAO.GestionnaireBDD;

public class SpecialiteDAO {
    
    /**
     * Vérifie si un photographe est spécialiste d'une spécialité donnée.
     * 
     * @param idPhotographe l'ID du photographe
     * @param specialite la spécialité à vérifier
     * @return true si le photographe est spécialiste de cette spécialité, false sinon
     * @throws RuntimeException en cas d'erreur de base de données
     */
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

    /**
     * Ajoute une spécialité à un photographe.
     * 
     * @param idPhotographe l'ID du photographe
     * @param specialite la spécialité à ajouter
     * @throws RuntimeException en cas d'erreur de base de données
     */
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

    /**
     * Supprime une spécialité d'un photographe.
     * 
     * @param idPhotographe l'ID du photographe
     * @param specialite la spécialité à supprimer
     * @throws RuntimeException en cas d'erreur de base de données
     */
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

    /**
     * Récupère la liste des spécialités d'un photographe.
     * 
     * @param idPhotographe l'ID du photographe
     * @return ArrayList contenant les spécialités du photographe
     * @throws RuntimeException en cas d'erreur de base de données
     */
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
    
    /**
     * Récupère la liste de toutes les spécialités disponibles.
     * 
     * @return ArrayList contenant toutes les spécialités de la base de données
     * @throws RuntimeException en cas d'erreur de base de données
     */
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
