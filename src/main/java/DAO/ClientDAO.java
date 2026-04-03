package DAO;

import java.sql.*;
import java.util.ArrayList;
import DAO.GestionnaireBDD;
import entity.Client;
import entity.Personne;
import entity.Entreprise;

public class ClientDAO {

	/**
	 * Récupère un client par son ID.
	 * Effectue une jointure sur les tables Personne et Entreprise pour déterminer le type de client.
	 * 
	 * @param id l'ID du client à récupérer
	 * @return l'objet Client (Personne ou Entreprise) correspondant à l'ID, ou null si aucun client trouvé
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static Client obtenirClientParIdDAO(int id) {
		// JOIN sur Personne et Entreprise pour découvrir le type
		// Retourner l'objet Personne ou Entreprise correspondant
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			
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
	 * Récupère la liste de tous les clients (Personnes et Entreprises).
	 * 
	 * @return ArrayList contenant tous les clients de la base de données
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static ArrayList<Client> listerClientDAO() {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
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
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	/**
	 * Crée une nouvelle personne dans la base de données.
	 * Insère d'abord dans la table Client, puis dans la table Personne.
	 * 
	 * @param adresse l'adresse de la personne
	 * @param email l'email de la personne
	 * @param nom le nom de la personne
	 * @param prenom le prénom de la personne
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void creerPersonneDAO(String adresse, String email, String nom, String prenom) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			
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
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	/**
	 * Crée une nouvelle entreprise dans la base de données.
	 * Insère d'abord dans la table Client, puis dans la table Entreprise.
	 * 
	 * @param adresse l'adresse de l'entreprise
	 * @param email l'email de l'entreprise
	 * @param raisonSociale la raison sociale de l'entreprise
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void creerEntrepriseDAO(String adresse, String email, String raisonSociale) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			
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
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	/**
	 * Modifie les informations d'une personne existante.
	 * Met à jour les tables Client et Personne selon les paramètres fournis (null pour ne pas modifier).
	 * 
	 * @param id l'ID de la personne à modifier
	 * @param adresse la nouvelle adresse (null pour ne pas modifier)
	 * @param email le nouvel email (null pour ne pas modifier)
	 * @param nom le nouveau nom (null pour ne pas modifier)
	 * @param prenom le nouveau prénom (null pour ne pas modifier)
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void modifierPersonneDAO(int id, String adresse, String email, String nom, String prenom) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			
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
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	/**
	 * Modifie les informations d'une entreprise existante.
	 * Met à jour les tables Client et Entreprise selon les paramètres fournis (null pour ne pas modifier).
	 * 
	 * @param id l'ID de l'entreprise à modifier
	 * @param adresse la nouvelle adresse (null pour ne pas modifier)
	 * @param email le nouvel email (null pour ne pas modifier)
	 * @param raisonSociale la nouvelle raison sociale (null pour ne pas modifier)
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void modifierEntrepriseDAO(int id, String adresse, String email, String raisonSociale) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			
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
			throw new RuntimeException("Erreur BDD", e);
		}
	}
	
	/**
	 * Supprime un client de la base de données.
	 * Supprime d'abord les séances associées, puis de Personne/Entreprise et enfin de Client.
	 * 
	 * @param id l'ID du client à supprimer
	 * @throws RuntimeException en cas d'erreur de base de données
	 */
	public static void supprimerClientDAO(int id) {
		try {
			Connection connexion = GestionnaireBDD.getConnection();
			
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
			throw new RuntimeException("Erreur BDD", e);
		}
	}
}

