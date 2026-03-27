package com.jee.DAO;

import java.sql.*;
import java.util.ArrayList;
import main.DAO.GestionnaireBDD;

public class SpecialiteDAO {
    
    public static Boolean estSpecialiste(Integer idPhotographe, String specialite) {
        try {
            Connection connexion = GestionnaireBDD.getConnection();
            String sql = "SELECT * FROM EstSpecialite WHERE photographe = ? AND specialite LIKE ?";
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
            String sql = "INSERT INTO EstSpecialite (photographe, specialite) VALUES (?, ?)";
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
            String sql = "DELETE FROM EstSpecialite WHERE photographe = ? AND specialite LIKE ?";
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
            String sql = "SELECT specialite FROM EstSpecialite WHERE photographe = ?";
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
}
