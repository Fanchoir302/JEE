package com.jee.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


/**
 * Classe permettant de gérer la connexion et la déconnexion à la base de données
 */
public class GestionnaireBDD {
	private static final String HOST = System.getenv("HOST");
    private static final String PORT = System.getenv("PORT");
    private static final String USER = "info_team04 ";
    private static final String PASSWORD = System.getenv("PASSWORD");
    private static final String URL =
            "jdbc:mysql://" + HOST + ":" + PORT + "/info_team04_schema";
    private static Connection connexion = null;

    /**
     * Permet la création de la connexion à la base de données MySQL si elle n'existe pas déjà, renvoie
     * la connexion existante sinon
     * @return connexion à la base de données
     * @throws SQLException en cas d'échec à la connexion à la base de données
     */
    public static Connection getConnection() throws SQLException {
    	if (HOST == null || PORT == null) {
    	    throw new RuntimeException("Variables d'environnement HOST/PORT manquantes");
    	}
        if (connexion == null || connexion.isClosed()) {
            connexion = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return connexion;
    }

    /**
     * Permet de fermer la connexion à la base de données
     * @throws SQLException en cas d'échec de la fermeture de la connexion à la base de données
     */
    public static void closeConnection() throws SQLException {
        if (connexion != null && !connexion.isClosed()) {
            connexion.close();
            connexion = null;
        }
    }
}
