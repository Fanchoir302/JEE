import java.util.List;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import entity.*;

public class testFacture {
	public static void main(String[] args) {
		LocalDateTime dateSeance = LocalDateTime.of(2027, 3, 20, 14, 30);
		
		int dureeEnMinutes = 30;
		
		String lieu = "6 rue de Kerampont, 22300, Lannion, France";
		
		List<String> specialites = List.of("Mariage", "Fêtes");
		Photographe photographeAssigne = new Photographe("nomPhotographe", "photographe@example.com", specialites, true);
		
		// Client clientAssigne = new Entreprise("6 rue de Kerampont, 22300, Lannion, France", "contact@irisa.fr", "Irisa");
		Client clientAssigne = new Personne("9 rue Enssat 22300 Lannion", "stephanie2monaco@enssat.fr", "De Monaco", "Stéphanie");
		
		String type = "Fêtes";
		
		BigDecimal prix = new BigDecimal("75.25");
		
		Seance seance = new Seance(dateSeance, dureeEnMinutes, lieu, photographeAssigne, clientAssigne, type, prix);
		
		seance.setStatut(Statuts.CONFIRMEE);
		seance.setStatut(Statuts.TERMINEE);
		
//		System.out.println(seance);
		
		try {
			byte[] pdfBytes = seance.generatePdfBytes();
			
			try (FileOutputStream fos = new FileOutputStream("facture.pdf")) {
				fos.write(pdfBytes);
			}
			
			System.out.println("PDF généré avec succès !");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
