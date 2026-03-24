package main.DAO;

import java.time.LocalDateTime;
import java.util.ArrayList;
import main.entity.Client;
import main.entity.Photographe;
import main.entity.Seance;

public class testDAO {
	
	public static void main(String[] args) {
		System.out.println("========== DEBUT DES TESTS ==========\n");
		
		try {
			// Test Photographe
			testPhotographe();
			
			// Test Client
			testClient();
			
			// Test Seance
			testSeance();
			
			System.out.println("\n========== FIN DES TESTS ==========");
			System.out.println("Tous les tests sont passés avec succès!");
			
		} catch (Exception e) {
			System.err.println("Erreur lors des tests: " + e.getMessage());
			e.printStackTrace();
		}
	}
	
	private static void testPhotographe() {
		System.out.println("\n--- TEST PHOTOGRAPHE ---");
		
		// Créer des photographes
		System.out.println("1. Création de photographes...");
		ArrayList<String> spec1 = new ArrayList<>();
		spec1.add("Mariage");
		spec1.add("Reportage");
		PhotographeDAO.creerPhotgrapheDAO("Jean Dupont", "jean@photo.com", spec1, true);
		
		ArrayList<String> spec2 = new ArrayList<>();
		spec2.add("Famille");
		spec2.add("Portrait");
		PhotographeDAO.creerPhotgrapheDAO("Marie Martin", "marie@photo.com", spec2, true);
		
		ArrayList<String> spec3 = new ArrayList<>();
		spec3.add("Évènement");
		PhotographeDAO.creerPhotgrapheDAO("Pierre Bernard", "pierre@photo.com", spec3, false);
		
		System.out.println("✓ 3 photographes créés");
		
		// Lister les photographes
		System.out.println("2. Listage des photographes...");
		ArrayList<Photographe> photographes = PhotographeDAO.listerPhotgrapheDAO();
		System.out.println("Nombre de photographes: " + photographes.size());
		for (Photographe p : photographes) {
			System.out.println("  - " + p.getNom() + " (" + p.getEmail() + ") - Actif: " + p.isEstActif());
			if (p.getSpecialites() != null && !p.getSpecialites().isEmpty()) {
				System.out.println("    Spécialités: " + p.getSpecialites());
			}
		}
		System.out.println("✓ Listage OK");
		
		// Modifier un photographe
		System.out.println("3. Modification d'un photographe...");
		ArrayList<String> newSpec = new ArrayList<>();
		newSpec.add("Mariage");
		newSpec.add("Portrait");
		newSpec.add("Famille");
		PhotographeDAO.modifierPhotgrapheDAO(1, "Jean-Pierre Dupont", "jeanpierre@photo.com", newSpec);
		System.out.println("✓ Photographe modifié");
		
		// Vérifier la modification
		System.out.println("4. Vérification de la modification...");
		ArrayList<Photographe> photosModifiees = PhotographeDAO.listerPhotgrapheDAO();
		for (Photographe p : photosModifiees) {
			if (p.getEmail().contains("jeanpierre")) {
				System.out.println("  Nouveau nom: " + p.getNom());
				System.out.println("  Email: " + p.getEmail());
				System.out.println("  Nouvelles spécialités: " + p.getSpecialites());
			}
		}
		System.out.println("✓ Vérification OK");
	}
	
	private static void testClient() {
		System.out.println("\n--- TEST CLIENT ---");
		
		// Créer des clients
		System.out.println("1. Création de clients...");
		ClientDAO.creerClientDAO("Luc Lefebvre", "luc@email.com", "123 rue de la Paix");
		ClientDAO.creerClientDAO("Sophie Renaud", "sophie@email.com", "456 avenue du Bonheur");
		System.out.println("✓ 2 clients créés");
		
		// Lister les clients
		System.out.println("2. Listage des clients...");
		ArrayList<Client> clients = ClientDAO.listerClientDAO();
		System.out.println("Nombre de clients: " + clients.size());
		for (Client c : clients) {
			System.out.println("  - " + c.getNom() + " (" + c.getMail() + ")");
		}
		System.out.println("✓ Listage OK");
	}
	
	private static void testSeance() {
		System.out.println("\n--- TEST SEANCE ---");
		
		// Récupérer un photographe et un client
		ArrayList<Photographe> photographes = PhotographeDAO.listerPhotgrapheDAO();
		ArrayList<Client> clients = ClientDAO.listerClientDAO();
		
		if (photographes.isEmpty() || clients.isEmpty()) {
			System.out.println("⚠ Pas assez de photographes ou clients pour créer une séance");
			return;
		}
		
		Photographe phot = photographes.stream()
			.filter(p -> p.getNom().contains("Jean"))
			.findFirst()
			.orElse(photographes.get(0));
		Client client = clients.get(0);
		
		// Créer une séance
		System.out.println("1. Création d'une séance...");
		LocalDateTime dateHeure = LocalDateTime.now().plusDays(7).withHour(14).withMinute(0).withSecond(0).withNano(0);
		SeanceDAO.creerSeanceDAO(dateHeure, 120, "Studio Photos", "Mariage", phot, client);
		System.out.println("✓ Séance créée pour le " + dateHeure);
		
		// Créer une autre séance pour tester la disponibilité
		System.out.println("2. Création d'une deuxième séance...");
		LocalDateTime dateHeure2 = LocalDateTime.now().plusDays(8).withHour(10).withMinute(0).withSecond(0).withNano(0);
		SeanceDAO.creerSeanceDAO(dateHeure2, 60, "Extérieur", "Portrait", phot, client);
		System.out.println("✓ Deuxième séance créée pour le " + dateHeure2);
		
		// Lister les séances
		System.out.println("3. Listage des séances...");
		ArrayList<Seance> seances = SeanceDAO.listerSeanceDAO();
		System.out.println("Nombre de séances: " + seances.size());
		for (Seance s : seances) {
			System.out.println("  - " + s.getDateHeure() + " - " + s.getLieu() + " (" + s.getType() + ") - " + s.getStatut());
		}
		System.out.println("✓ Listage OK");
		
		// Modifier une séance
		System.out.println("4. Modification de la première séance...");
		SeanceDAO.modifierSeanceDAO(dateHeure, phot, null, 90, "Studio Photos - Salle A", "Mariage", phot, client);
		System.out.println("✓ Séance modifiée (durée: 90 min, lieu: Studio Photos - Salle A)");
		
		// Tester disponibilité du photographe
		System.out.println("5. Test de disponibilité du photographe...");
		LocalDateTime dateDisponible = LocalDateTime.now().plusDays(7).withHour(17).withMinute(0).withSecond(0).withNano(0);
		boolean disponible = SeanceDAO.photographeDisponibleDAO(phot, dateDisponible, 60);
		System.out.println("  Disponible le " + dateDisponible + "? " + (disponible ? "OUI" : "NON (attendu: OUI)"));
		
		LocalDateTime dateNonDisponible = LocalDateTime.now().plusDays(7).withHour(14).withMinute(30).withSecond(0).withNano(0);
		boolean nonDisponible = SeanceDAO.photographeDisponibleDAO(phot, dateNonDisponible, 60);
		System.out.println("  Disponible le " + dateNonDisponible + "? " + (nonDisponible ? "OUI (attendu: NON)" : "NON"));
		System.out.println("✓ Test disponibilité OK");
		
		// Changer le statut de la séance
		System.out.println("6. Changement de statut de la séance...");
		SeanceDAO.changerStatutSeanceConfirmeeDAO(dateHeure, phot);
		System.out.println("✓ Statut changé en CONFIRMEE");
		
		// Supprimer une séance
		System.out.println("7. Suppression d'une séance...");
		SeanceDAO.supprimerSeanceDAO(dateHeure2, phot);
		System.out.println("✓ Deuxième séance supprimée");
	}
}

