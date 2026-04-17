package DAO;

import java.sql.*;
import java.util.ArrayList;
import entity.Client;
import entity.Personne;
import entity.Entreprise;

/**
 * Data Access Object pour la gestion des clients en base de données.
 * Cette classe fournit des méthodes pour récupérer, créer, modifier et supprimer des clients
 * (Personnes ou Entreprises) dans la base de données.
 */
public class ClientDAO {

	/**
	 * Récupère un client (Personne ou Entreprise) à partir de son identifiant.
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @param id l'identifiant unique du client
	 * @return l'objet Client correspondant (Personne ou Entreprise), ou null si non trouvé
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static Client obtenirClientParIdDAO(int id) {
		// JOIN sur Personne et Entreprise pour découvrir le type
		// Retourner l'objet Personne ou Entreprise correspondant
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return obtenirClientParIdDAO(id, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}

	/**
	 * Récupère un client (Personne ou Entreprise) à partir de son identifiant.
	 * Utilise une connexion existante (utile pour les tests ou les transactions).
	 *
	 * @param id l'identifiant unique du client
	 * @param connexion la connexion à la base de données à utiliser
	 * @return l'objet Client correspondant (Personne ou Entreprise), ou null si non trouvé
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static Client obtenirClientParIdDAO(int id, Connection connexion) {
		// Version avec injection de connexion pour les tests
		try {
			
			// Vérifier si c'est une Personne
			String sqlPersonne = "SELECT c.email, c.adresse, p.nom, p.prenom " +
									"FROM Client c " +
									"INNER JOIN Personne p ON c.id = p.id " +
									"WHERE c.id = ?";
			PreparedStatement pstmtPersonne = connexion.prepareStatement(sqlPersonne);
			pstmtPersonne.setInt(1, id);
			ResultSet rsPersonne = pstmtPersonne.executeQuery();
			if (rsPersonne.next()) {
				Personne personne = new Personne(
					rsPersonne.getString("adresse"),
					rsPersonne.getString("email"),
					rsPersonne.getString("nom"),
					rsPersonne.getString("prenom")
				);
				personne.setId(id);
				return personne;
			}
			
			// Vérifier si c'est une Entreprise
			String sqlEntreprise = "SELECT c.email, c.adresse, e.raisonSociale " +
									 "FROM Client c " +
									 "INNER JOIN Entreprise e ON c.id = e.id " +
									 "WHERE c.id = ?";
			PreparedStatement pstmtEntreprise = connexion.prepareStatement(sqlEntreprise);
			pstmtEntreprise.setInt(1, id);
			ResultSet rsEntreprise = pstmtEntreprise.executeQuery();
			if (rsEntreprise.next()) {
				Entreprise entreprise = new Entreprise(
					rsEntreprise.getString("adresse"),
					rsEntreprise.getString("email"),
					rsEntreprise.getString("raisonSociale")
				);
				entreprise.setId(id);
				return entreprise;
			}
			
			return null; // Aucun client trouvé avec cet ID
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD", e);
		}
	}



	/**
	 * Récupère un client (Personne ou Entreprise) à partir de son adresse email.
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @param email l'adresse email du client
	 * @return l'objet Client correspondant (Personne ou Entreprise), ou null si non trouvé
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static Client obtenirClientParEmailDAO(String email) {
		// JOIN sur Personne et Entreprise pour découvrir le type
		// Retourner l'objet Personne ou Entreprise correspondant
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return obtenirClientParEmailDAO(email, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}


	/**
	 * Récupère un client (Personne ou Entreprise) à partir de son adresse email.
	 * Utilise une connexion existante (utile pour les tests ou les transactions).
	 *
	 * @param email l'adresse email du client
	 * @param connexion la connexion à la base de données à utiliser
	 * @return l'objet Client correspondant (Personne ou Entreprise), ou null si non trouvé
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static Client obtenirClientParEmailDAO(String email, Connection connexion) {
		// JOIN sur Personne et Entreprise pour découvrir le type
		// Retourner l'objet Personne ou Entreprise correspondant
		try {
			
			// Vérifier si c'est une Personne
			String sqlPersonne = "SELECT c.id, c.email, c.adresse, p.nom, p.prenom " +
									"FROM Client c " +
									"INNER JOIN Personne p ON c.id = p.id " +
									"WHERE c.email = ?";
			PreparedStatement pstmtPersonne = connexion.prepareStatement(sqlPersonne);
			pstmtPersonne.setString(1, email);
			ResultSet rsPersonne = pstmtPersonne.executeQuery();
			if (rsPersonne.next()) {
				Personne personne = new Personne(
					rsPersonne.getString("adresse"),
					rsPersonne.getString("email"),
					rsPersonne.getString("nom"),
					rsPersonne.getString("prenom")
				);
				personne.setEmail(email);
				personne.setId(rsPersonne.getInt("id"));
				return personne;
			}
			
			// Vérifier si c'est une Entreprise
			String sqlEntreprise = "SELECT c.id, c.email, c.adresse, e.raisonSociale " +
									 "FROM Client c " +
									 "INNER JOIN Entreprise e ON c.id = e.id " +
									 "WHERE c.email = ?";
			PreparedStatement pstmtEntreprise = connexion.prepareStatement(sqlEntreprise);
			pstmtEntreprise.setString(1, email);
			ResultSet rsEntreprise = pstmtEntreprise.executeQuery();
			if (rsEntreprise.next()) {
				Entreprise entreprise = new Entreprise(
					rsEntreprise.getString("adresse"),
					rsEntreprise.getString("email"),
					rsEntreprise.getString("raisonSociale")
				);
				entreprise.setEmail(email);
				entreprise.setId(rsEntreprise.getInt(("id")));
				return entreprise;
			}
			
			return null; // Aucun client trouvé avec cette adresse email
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}


	/**
	 * Récupère la liste complète de tous les clients (Personnes et Entreprises).
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @return une ArrayList contenant tous les clients
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static ArrayList<Client> listerClientDAO() {
		// JOIN sur Personne et Entreprise pour découvrir le type
		// Retourner l'objet Personne ou Entreprise correspondant
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			return listerClientDAO(connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}



	/**
	 * Récupère la liste complète de tous les clients (Personnes et Entreprises).
	 * Utilise une connexion existante (utile pour les tests ou les transactions).
	 *
	 * @param connexion la connexion à la base de données à utiliser
	 * @return une ArrayList contenant tous les clients
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static ArrayList<Client> listerClientDAO(Connection connexion) {
		try {
			
			ArrayList<Client> clients = new ArrayList<>();
			
			// Lister les Personnes
			String sqlPersonne = "SELECT c.id, c.email, c.adresse, p.nom, p.prenom " +
									"FROM Client c " +
									"INNER JOIN Personne p ON c.id = p.id";
			PreparedStatement pstmtPersonne = connexion.prepareStatement(sqlPersonne);
			ResultSet rsPersonne = pstmtPersonne.executeQuery();
			while (rsPersonne.next()) {
				Personne personne = new Personne(
					rsPersonne.getString("adresse"),
					rsPersonne.getString("email"),
					rsPersonne.getString("nom"),
					rsPersonne.getString("prenom")
				);
				personne.setId(rsPersonne.getInt("id"));
				clients.add(personne);
			}
			
			// Lister les Entreprises
			String sqlEntreprise = "SELECT c.id, c.email, c.adresse, e.raisonSociale " +
									 "FROM Client c " +
									 "INNER JOIN Entreprise e ON c.id = e.id";
			PreparedStatement pstmtEntreprise = connexion.prepareStatement(sqlEntreprise);
			ResultSet rsEntreprise = pstmtEntreprise.executeQuery();
			while (rsEntreprise.next()) {
				Entreprise entreprise = new Entreprise(
					rsEntreprise.getString("adresse"),
					rsEntreprise.getString("email"),
					rsEntreprise.getString("raisonSociale")
				);
				entreprise.setId(rsEntreprise.getInt("id"));
				clients.add(entreprise);
			}
			
			return clients;
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}
	


	/**
	 * Crée une nouvelle personne cliente dans la base de données.
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @param adresse l'adresse postale de la personne
	 * @param email l'adresse email de la personne
	 * @param nom le nom de famille de la personne
	 * @param prenom le prénom de la personne
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void creerPersonneDAO(String adresse, String email, String nom, String prenom) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			creerPersonneDAO(adresse, email, nom, prenom, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}
	
	/**
	 * Crée une nouvelle personne cliente dans la base de données.
	 * Utilise une connexion existante (utile pour les tests ou les transactions).
	 *
	 * @param adresse l'adresse postale de la personne
	 * @param email l'adresse email de la personne
	 * @param nom le nom de famille de la personne
	 * @param prenom le prénom de la personne
	 * @param connexion la connexion à la base de données à utiliser
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void creerPersonneDAO(String adresse, String email, String nom, String prenom, Connection connexion) {
		try {
			
			// Insérer dans Client
			String sqlClient = "INSERT INTO Client (adresse, email) VALUES (?, ?)";
			PreparedStatement pstmtClient = connexion.prepareStatement(sqlClient, Statement.RETURN_GENERATED_KEYS);
			pstmtClient.setString(1, adresse);
			pstmtClient.setString(2, email);
			pstmtClient.executeUpdate();
			
			// Récupérer l'ID généré
			ResultSet generatedKeys = pstmtClient.getGeneratedKeys();
			int clientId = 0;
			if (generatedKeys.next()) {
				clientId = generatedKeys.getInt(1);
			}
			
			// Insérer dans Personne
			String sqlPersonne = "INSERT INTO Personne (id, nom, prenom) VALUES (?, ?, ?)";
			PreparedStatement pstmtPersonne = connexion.prepareStatement(sqlPersonne);
			pstmtPersonne.setInt(1, clientId);
			pstmtPersonne.setString(2, nom);
			pstmtPersonne.setString(3, prenom);
			pstmtPersonne.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}
	
	/**
	 * Crée une nouvelle entreprise cliente dans la base de données.
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @param adresse l'adresse postale de l'entreprise
	 * @param email l'adresse email de l'entreprise
	 * @param raisonSociale la raison sociale de l'entreprise
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void creerEntrepriseDAO(String adresse, String email, String raisonSociale) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			creerEntrepriseDAO(adresse, email, raisonSociale, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}
	
	/**
	 * Crée une nouvelle entreprise cliente dans la base de données.
	 * Utilise une connexion existante (utile pour les tests ou les transactions).
	 *
	 * @param adresse l'adresse postale de l'entreprise
	 * @param email l'adresse email de l'entreprise
	 * @param raisonSociale la raison sociale de l'entreprise
	 * @param connexion la connexion à la base de données à utiliser
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void creerEntrepriseDAO(String adresse, String email, String raisonSociale, Connection connexion) {
		try {
			
			// Insérer dans Client
			String sqlClient = "INSERT INTO Client (adresse, email) VALUES (?, ?)";
			PreparedStatement pstmtClient = connexion.prepareStatement(sqlClient, Statement.RETURN_GENERATED_KEYS);
			pstmtClient.setString(1, adresse);
			pstmtClient.setString(2, email);
			pstmtClient.executeUpdate();
			
			// Récupérer l'ID généré
			ResultSet generatedKeys = pstmtClient.getGeneratedKeys();
			int clientId = 0;
			if (generatedKeys.next()) {
				clientId = generatedKeys.getInt(1);
			}
			
			// Insérer dans Entreprise
			String sqlEntreprise = "INSERT INTO Entreprise (id, raisonSociale) VALUES (?, ?)";
			PreparedStatement pstmtEntreprise = connexion.prepareStatement(sqlEntreprise);
			pstmtEntreprise.setInt(1, clientId);
			pstmtEntreprise.setString(2, raisonSociale);
			pstmtEntreprise.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}
	
	/**
	 * Modifie les données d'une personne cliente existante.
	 * Effectue une connexion automatique à la base de données.
	 * Les paramètres null ne sont pas modifiés.
	 *
	 * @param id l'identifiant de la personne à modifier
	 * @param adresse la nouvelle adresse postale (null pour ne pas modifier)
	 * @param email la nouvelle adresse email (null pour ne pas modifier)
	 * @param nom le nouveau nom de famille (null pour ne pas modifier)
	 * @param prenom le nouveau prénom (null pour ne pas modifier)
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void modifierPersonneDAO(int id, String adresse, String email, String nom, String prenom) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			modifierPersonneDAO(id, adresse, email, nom, prenom, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}
	
	/**
	 * Modifie les données d'une personne cliente existante.
	 * Utilise une connexion existante (utile pour les tests ou les transactions).
	 * Les paramètres null ne sont pas modifiés.
	 *
	 * @param id l'identifiant de la personne à modifier
	 * @param adresse la nouvelle adresse postale (null pour ne pas modifier)
	 * @param email la nouvelle adresse email (null pour ne pas modifier)
	 * @param nom le nouveau nom de famille (null pour ne pas modifier)
	 * @param prenom le nouveau prénom (null pour ne pas modifier)
	 * @param connexion la connexion à la base de données à utiliser
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void modifierPersonneDAO(int id, String adresse, String email, String nom, String prenom, Connection connexion) {
		try {
			
			// Modifier Client
			if (adresse != null || email != null) {
				String sqlClient = "UPDATE Client SET";
				ArrayList<Object> paramsClient = new ArrayList<>();
				
				if (adresse != null) {
					sqlClient += " adresse = ?,";
					paramsClient.add(adresse);
				}
				if (email != null) {
					sqlClient += " email = ?,";
					paramsClient.add(email);
				}
				
				sqlClient = sqlClient.substring(0, sqlClient.length() - 1);
				sqlClient += " WHERE id = ?";
				
				PreparedStatement pstmtClient = connexion.prepareStatement(sqlClient);
				int paramIndex = 1;
				for (Object param : paramsClient) {
					pstmtClient.setObject(paramIndex++, param);
				}
				pstmtClient.setInt(paramIndex, id);
				pstmtClient.executeUpdate();
			}
			
			// Modifier Personne
			if (nom != null || prenom != null) {
				String sqlPersonne = "UPDATE Personne SET";
				ArrayList<Object> paramsPersonne = new ArrayList<>();
				
				if (nom != null) {
					sqlPersonne += " nom = ?,";
					paramsPersonne.add(nom);
				}
				if (prenom != null) {
					sqlPersonne += " prenom = ?,";
					paramsPersonne.add(prenom);
				}
				
				sqlPersonne = sqlPersonne.substring(0, sqlPersonne.length() - 1);
				sqlPersonne += " WHERE id = ?";
				
				PreparedStatement pstmtPersonne = connexion.prepareStatement(sqlPersonne);
				int paramIndex = 1;
				for (Object param : paramsPersonne) {
					pstmtPersonne.setObject(paramIndex++, param);
				}
				pstmtPersonne.setInt(paramIndex, id);
				pstmtPersonne.executeUpdate();
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}
	
	/**
	 * Modifie les données d'une entreprise cliente existante.
	 * Effectue une connexion automatique à la base de données.
	 * Les paramètres null ne sont pas modifiés.
	 *
	 * @param id l'identifiant de l'entreprise à modifier
	 * @param adresse la nouvelle adresse postale (null pour ne pas modifier)
	 * @param email la nouvelle adresse email (null pour ne pas modifier)
	 * @param raisonSociale la nouvelle raison sociale (null pour ne pas modifier)
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void modifierEntrepriseDAO(int id, String adresse, String email, String raisonSociale) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			modifierEntrepriseDAO(id, adresse, email, raisonSociale, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}
	
	/**
	 * Modifie les données d'une entreprise cliente existante.
	 * Utilise une connexion existante (utile pour les tests ou les transactions).
	 * Les paramètres null ne sont pas modifiés.
	 *
	 * @param id l'identifiant de l'entreprise à modifier
	 * @param adresse la nouvelle adresse postale (null pour ne pas modifier)
	 * @param email la nouvelle adresse email (null pour ne pas modifier)
	 * @param raisonSociale la nouvelle raison sociale (null pour ne pas modifier)
	 * @param connexion la connexion à la base de données à utiliser
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void modifierEntrepriseDAO(int id, String adresse, String email, String raisonSociale, Connection connexion) {
		try {
			
			// Modifier Client
			if (adresse != null || email != null) {
				String sqlClient = "UPDATE Client SET";
				ArrayList<Object> paramsClient = new ArrayList<>();
				
				if (adresse != null) {
					sqlClient += " adresse = ?,";
					paramsClient.add(adresse);
				}
				if (email != null) {
					sqlClient += " email = ?,";
					paramsClient.add(email);
				}
				
				sqlClient = sqlClient.substring(0, sqlClient.length() - 1);
				sqlClient += " WHERE id = ?";
				
				PreparedStatement pstmtClient = connexion.prepareStatement(sqlClient);
				int paramIndex = 1;
				for (Object param : paramsClient) {
					pstmtClient.setObject(paramIndex++, param);
				}
				pstmtClient.setInt(paramIndex, id);
				pstmtClient.executeUpdate();
			}
			
			// Modifier Entreprise
			if (raisonSociale != null) {
				String sqlEntreprise = "UPDATE Entreprise SET raisonSociale = ? WHERE id = ?";
				PreparedStatement pstmtEntreprise = connexion.prepareStatement(sqlEntreprise);
				pstmtEntreprise.setString(1, raisonSociale);
				pstmtEntreprise.setInt(2, id);
				pstmtEntreprise.executeUpdate();
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}
	
	/**
	 * Supprime un client et toutes ses données associées de la base de données.
	 * Supprime également toutes les séances associées au client.
	 * Effectue une connexion automatique à la base de données.
	 *
	 * @param id l'identifiant du client à supprimer
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void supprimerClientDAO(int id) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			supprimerClientDAO(id, connexion);
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}
	
	/**
	 * Supprime un client et toutes ses données associées de la base de données.
	 * Supprime également toutes les séances associées au client.
	 * Utilise une connexion existante (utile pour les tests ou les transactions).
	 *
	 * @param id l'identifiant du client à supprimer
	 * @param connexion la connexion à la base de données à utiliser
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void supprimerClientDAO(int id, Connection connexion) {
		try {
			
			// Supprimer les Seances du client
			String sqlSeance = "DELETE FROM Seance WHERE client = ?";
			PreparedStatement pstmtSeance = connexion.prepareStatement(sqlSeance);
			pstmtSeance.setInt(1, id);
			pstmtSeance.executeUpdate();
			
			// Supprimer de Personne si c'est une personne
			String sqlPersonne = "DELETE FROM Personne WHERE id = ?";
			PreparedStatement pstmtPersonne = connexion.prepareStatement(sqlPersonne);
			pstmtPersonne.setInt(1, id);
			pstmtPersonne.executeUpdate();
			
			// Supprimer d'Entreprise si c'est une entreprise
			String sqlEntreprise = "DELETE FROM Entreprise WHERE id = ?";
			PreparedStatement pstmtEntreprise = connexion.prepareStatement(sqlEntreprise);
			pstmtEntreprise.setInt(1, id);
			pstmtEntreprise.executeUpdate();
			
			// Supprimer du Client
			String sqlClient = "DELETE FROM Client WHERE id = ?";
			PreparedStatement pstmtClient = connexion.prepareStatement(sqlClient);
			pstmtClient.setInt(1, id);
			pstmtClient.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur BDD"+e.getMessage(), e);
		}
	}
}

