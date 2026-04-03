package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import io.github.cdimascio.dotenv.Dotenv;

/** 
 * @swagger
 * components:
 *   schemas:
 *     GestionnaireBDD:
 *       type: object
 *       description: Gestionnaire des connexions a la base de donnees MySQL
 *       operations:
 *         getConnection:
 *           description: Obtient une connexion active a la base de donnees
 *         closeConnection:
 *           description: Ferme la connexion a la base de donnees
 */
/**
 * Classe permettant de gérer la connexion et la déconnexion à la base de données
 */
public class GestionnaireBDD {
    private static String HOST;
    private static String PORT;
    private static String PASSWORD;
    private static final String USER = "info_team04";
    private static String URL;
    private static Connection connexion = null;
    
    static {
        try {
            // Charge explicitement le driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Dotenv dotenv = Dotenv.load();
            HOST = dotenv.get("HOST");
            PORT = dotenv.get("PORT");
            PASSWORD = dotenv.get("PASSWORD");
            
            if (HOST == null || PORT == null || PASSWORD == null) {
                throw new RuntimeException("Variables d'environnement manquantes: HOST, PORT, ou PASSWORD");
            }
            URL = "jdbc:mysql://" + HOST + ":" + PORT + "/info_team04_schema";
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors du chargement des variables d'environnement: " + e.getMessage(), e);
        }
    }


    public static Connection getConnection() throws SQLException {
        if (connexion == null || connexion.isClosed()) {
            connexion = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return connexion;
    }


    public static void closeConnection() throws SQLException {
        if (connexion != null && !connexion.isClosed()) {
            connexion.close();
            connexion = null;
        }
    }
}
