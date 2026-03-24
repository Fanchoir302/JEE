package DAO;
import entity.Seance;
import java.sql.*;
import java.util.ArrayList;

public class SeanceDAO {
	
	private static GestionnaireBDD gestionnaireBDD;
	
	/**
	 * Récupère la liste de toutes les séances.
	 * 
	 * @return ArrayList de toutes les séances
	 */
	public static ArrayList<Seance> listerSeanceDAO() {
		String sql = "SELECT * FROM Seance";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		ResultSet rs = pstmt.executeQuery();
		ArrayList<Seance> seances = new ArrayList<>();
		while (rs.next()) {
			Seance seance = new Seance(
				rs.getInt("id"),
				rs.getDate("date"),
				rs.getInt("heure"),
				rs.getInt("duree"),
				rs.getString("lieu"),
				rs.getString("type"),
				rs.getString("photographe"),
				rs.getString("client")
				rs.getString("statut")
			);
			seances.add(seance);
		}
		return seances;
	}
	
	/**
	 * Crée une nouvelle séance avec les paramètres donnés.
	 * Vérifie que la date n'est pas dans le passé et que le photographe est disponible à cette date et heure.
	 * 
	 * @param date
	 * @param heure
	 * @param duree
	 * @param lieu
	 * @param type
	 * @param photographe
	 * @param client
	 * @throws IllegalArgumentException si date dans le passé ou si le photographe a déjà une séance à la même date et heure
	 */
	public static void creerSeanceDAO(Date date, Int heure, Int duree, String lieu, String type, Photographe photographe, Client client) {
		// Vérifier que la date n'est pas dans le passé
		if (date.before(new Date(System.currentTimeMillis()))) {
			throw new IllegalArgumentException("La date de la séance ne peut pas être dans le passé.");
		}
		// Vérifier que le photographe n'a pas une autre séance au même moment
		if (!photographeDisponibleDAO(photographe, date, heure, duree, null)) {
			throw new IllegalArgumentException("Le photographe n'est pas disponible à cette date et heure.");
		}
		//Vérifier que le Photographe n'est pas inactif
		if (!photographe.statut) {
			throw new IllegalArgumentException("Le photographe est inactif.");
		}
		String sql = "INSERT INTO Seance (date, heure, duree, lieu, type, photographe, client, statut) VALUES (?, ?, ?, ?, ?, ?, ?)";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, date);
		pstmt.setString(2, heure);
		pstmt.setString(3, duree);
		pstmt.setString(4, lieu);
		pstmt.setString(5, type);
		pstmt.setString(6, photographe);
		pstmt.setString(7, client);
		pstmt.setString(8, "PLANIFIEE");
		pstmt.executeUpdate();
	}
	

	/**
	 * Supprime la séance avec l'id donné.
	 * 
	 * @param id
	 */
	public static void supprimerSeanceDAO(Int id) {
		String sql = "DELETE FROM Seance WHERE id = ?";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, id);
		pstmt.executeUpdate();
	}
	
	/**
	 * Met à jour les paramètres d'une séance existante.
	 * On peut rentrer des paramètres null pour les champs que l'on ne souhaite pas modifier.
	 * 
	 * 
	 * @param id id de la séance à modifier
	 * @param date nouvelle date (peut être null)
	 * @param heure nouvelle heure (peut être null)
	 * @param duree nouvelle durée (peut être null)
	 * @param lieu nouveau lieu (peut être null)
	 * @param type nouveau type (peut être null)
	 * @param photographe nouveau photographe (peut être null)
	 * @param client nouveau client (peut être null)
	 * @throws IllegalArgumentException si date dans le passé ou si le photographe a déjà une séance à la même date et heure
	 */
	public static void modifierSeanceDAO(Int id, Date date, Int heure, Int duree, String lieu, String type, Photographe photographe, Client client) {
		String sql = "UPDATE Seance SET";
		if (date != null) {
			// Vérifier que la date n'est pas dans le passé
			Date dateActuelle = new Date(System.currentTimeMillis());
			if (date.before(dateActuelle)) {
				throw new IllegalArgumentException("La date de la séance ne peut pas être dans le passé.");
			}
			sql += " date = ?,";
		}
		if (heure != null) {
			sql += " heure = ?,";
		}
		if (duree != null) {
			sql += " duree = ?,";
		}
		if (lieu != null) {
			sql += " lieu = ?,";
		}
		if (type != null) {
			sql += " type = ?,";
		}
		if (photographe != null) {
			// Vérifier que le photographe n'a pas une autre séance au même moment
			if (!photographeDisponibleDAO(photographe, date, heure, duree, id)) {
				throw new IllegalArgumentException("Le photographe n'est pas disponible à cette date et heure.");
			}
			//Vérifier que le Photographe n'est pas inactif
			if (!photographe.statut) {
				throw new IllegalArgumentException("Le photographe est inactif.");
			}
			sql += " photographe = ?,";
		}
		if (client != null) {
			sql += " client = ?,";
		}
		sql = sql.substring(0, sql.length() - 1); // Supprimer la dernière virgule
		sql += " WHERE id = ?";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		int paramIndex = 1;
		if (date != null) {
			pstmt.setString(paramIndex++, date);
		}
		if (heure != null) {
			pstmt.setString(paramIndex++, heure);
		}
		if (duree != null) {
			pstmt.setString(paramIndex++, duree);
		}
		if (lieu != null) {
			pstmt.setString(paramIndex++, lieu);
		}
		if (type != null) {
			pstmt.setString(paramIndex++, type);
		}
		if (photographe != null) {
			pstmt.setString(paramIndex++, photographe);
		}
		if (client != null) {
			pstmt.setString(paramIndex++, client);
		}
		pstmt.setString(paramIndex, id);
		pstmt.executeUpdate();
	}

	/**
	 *
	 * @param id
	 */
	public static void changerStatutSeanceConfirmeeDAO(Int id) {
		String sql = "SELECT statut FROM Seance WHERE id = ?";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, id);
		ResultSet rs = pstmt.executeQuery();
		rs.getString("statut");
		if (statut != "PLANIFIEE") {
			throw new IllegalArgumentException("La séance n'est pas PLANIFIEE");
		}
		String sql = "UPDATE Seance SET statut = CONFIRMEE";
		pstmt.executeUpdate();
	}

	/**
	 *
	 * @param id
	 */
	public static void changerStatutSeanceAnnuleeDAO(Int id) {
		String sql = "SELECT statut FROM Seance WHERE id = ?";
		PreparedStatement pstmt = connection.prepareStatement(sql);
		pstmt.setString(1, id);
		ResultSet rs = pstmt.executeQuery();
		rs.getString("statut");
		if (statut != "PLANIFIEE" && statut != "CONFIRMEE") {
			throw new IllegalArgumentException("La séance n'est pas PLANIFIEE ou CONFIRMEE");
		}
		String sql = "UPDATE Seance SET statut = ANNULEE";
		pstmt.executeUpdate();
	}

	/**
	 * Vérifie si un photographe est disponible à une date et heure données, en tenant compte de la durée de la séance.
	 * Si id est différent de null, la séance avec cet id sera ignorée dans la vérification (utile pour la modification d'une séance existante).
	 * 
	 * @param photographe
	 * @param date
	 * @param heure
	 * @param duree
	 * @param id
	 * @throws IllegalArgumentException si le photographe n'est pas disponible à cette date et heure
	 * @return true si le photographe est disponible, false sinon
	 */
	public static boolean photographeDisponibleDAO(Photographe photographe, Date date, Int heure, Int duree, Int id) {
		String sql = "SELECT heure, duree FROM Seance WHERE photographe = ? AND date = ? AND id != ?";
		int debutNouveau = Integer.parseInt(String.valueOf(heure));
		int finNouveau = debutNouveau + Integer.parseInt(String.valueOf(duree));
		int nbChevauchements = 0;

		try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
			pstmt.setString(1, String.valueOf(photographe));
			pstmt.setDate(2, date);
			pstmt.setInt(3, id);

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					int debutExistant = rs.getInt("heure");
					int finExistant = debutExistant + rs.getInt("duree");

					if (debutNouveau < finExistant && debutExistant < finNouveau) {
						return false; // Chevauchement trouvé, le photographe n'est pas disponible
					}
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException("Erreur lors de la verification de disponibilite du photographe", e);
		}

		return true; // Aucun chevauchement trouvé, le photographe est disponible
	}
	
	
}
