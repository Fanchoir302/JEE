package entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;

public class Seance {
/*
 * Une séance comporte une date, une heure de début, une durée, un lieu, un type de séance, un photographe, un client et a un statut (PLANIFIEE, CONFIRMEE, TERMINEE, ANNULEE)
 * j'ai fusionne heure de debut et date en un type datetime qui donne la date et l'heure de debut, car le type datetime est beaucoup plus flexible que le type date notamment
 */
	
	private LocalDateTime dateSeance; //heure sans fuseau horaire
	private int dureeEnMinutes;
	private String lieu;
	private Photographe photographeAssigne;
	private Client clientAssigne;
	private String type;
	private Statuts statut;
	private BigDecimal prix;
	
	
	//quand on cree une seance, on ne choisit pas son statut, elle est d'offfice PLANIFIEE
	//(logique de pas creer une seance terminee ou annulee) et il est necessaire d'attendre une confirmation pour la rendre CONFIRMEE
	
	//prend tous les parametres
	public Seance(LocalDateTime dateSeance, int dureeEnMinutes, String lieu, Photographe photographeAssigne,
			Client clientAssigne, String type, BigDecimal prix) {
		
		if(dureeEnMinutes <=0) {//du bon sens
			System.err.println("Impossible de créer un séance avec une durée négative ou nulle");
		}
		else {
			if(dateSeance.isBefore(LocalDateTime.now())) {//Il est impossible de planifier une séance dans le passé. 
				System.err.println("Impossible de planifier une séance dans le passé");
			}
			else {
				if(photographeAssigne.aDejaUneSeance(dateSeance,dureeEnMinutes) || photographeAssigne.isEstActif()==false) {
					System.err.println("Impossible de créer un séance pour ce photographe : une autre séance est déjà prévue sur ce créneau ou il est inactif");
				}
				else {
					this.dateSeance = dateSeance;
					this.dureeEnMinutes = dureeEnMinutes;
					this.lieu = lieu;
					this.photographeAssigne = photographeAssigne;
					this.clientAssigne = clientAssigne;
					this.type = type;
					this.statut = Statuts.PLANIFIEE;
					this.prix = prix;
				}
				
			}
		}
	}

	
	
	//si on sait pas encore qui est le client de la seance mais on connait tout le reste
	public Seance(LocalDateTime dateSeance, int dureeEnMinutes, String lieu, Photographe photographeAssigne,
			String type, BigDecimal prix) {
		if(dureeEnMinutes <=0) {//du bon sens
			System.err.println("Impossible de créer un séance avec une durée négative ou nulle");
		}
		else {
			if(dateSeance.isBefore(LocalDateTime.now())) {//Il est impossible de planifier une séance dans le passé. 
				System.err.println("Impossible de planifier une séance dans le passé");
			}
			else {
				if(photographeAssigne.aDejaUneSeance(dateSeance,dureeEnMinutes) || photographeAssigne.isEstActif()==false) {
					System.err.println("Impossible de créer un séance pour ce photographe : une autre séance est déjà prévue sur ce créneau ou il est incatif");
				}
				else {
					this.dateSeance = dateSeance;
					this.dureeEnMinutes = dureeEnMinutes;
					this.lieu = lieu;
					this.photographeAssigne = photographeAssigne;
					this.type = type;
					this.statut = Statuts.PLANIFIEE;
					this.prix = prix;
				}
				
			}
		}
	}



	//pas de client ni de photographe assigne a la seance
	public Seance(LocalDateTime dateSeance, int dureeEnMinutes, String lieu, String type, BigDecimal prix) {
		if(dureeEnMinutes <=0) {
			System.err.println("Impossible de créer un séance avec une durée négative ou nulle");
		}
		else {
		
			if(dateSeance.isBefore(LocalDateTime.now())) {//Il est impossible de planifier une séance dans le passé. 
				System.err.println("Impossible de planifier une séance dans le passé");
			}
			else {
				this.dateSeance = dateSeance;
				this.dureeEnMinutes = dureeEnMinutes;
				this.lieu = lieu;
				this.type = type;
				this.statut = Statuts.PLANIFIEE;
				this.prix = prix;
			}
		}
		
	}




	public LocalDateTime getDateSeance() {
		return dateSeance;
	}

	public void setDateSeance(LocalDateTime dateSeance) {
		this.dateSeance=dateSeance;
		/*
		if(dateSeance.isBefore(LocalDateTime.now())) {//Il est impossible de planifier une séance dans le passé. 
			System.err.println("Impossible de planifier une séance dans le passé");
		}
		else {
			this.dateSeance = dateSeance;
		}*/
		
	}

	public int getdureeEnMinutes() {
		return dureeEnMinutes;
	}

	public void setdureeEnMinutes(int dureeEnMinutes) {
		this.dureeEnMinutes=dureeEnMinutes;
		/*if(dureeEnMinutes <=0) {
			System.err.println("Impossible de créer un séance avec une durée négative ou nulle");
		}
		else {
			this.dureeEnMinutes = dureeEnMinutes;
		}*/
		
	}

	public String getLieu() {
		return lieu;
	}

	public void setLieu(String lieu) {
		this.lieu = lieu;
	}

	public Photographe getPhotographeAssigne() {
		return photographeAssigne;
	}

	public void setPhotographeAssigne(Photographe photographeAssigne) {
		this.photographeAssigne = photographeAssigne;

		//c'est au moment ud p_sh dans la bdd quon va regarder si les photgaraphes sont aps deja occupe
		//donc moi je verifie rien
		/*if(photographeAssigne.aDejaUneSeance(dateSeance,dureeEnMinutes) || photographeAssigne.isEstActif()==false) {
			System.err.println("Impossible de créer un séance pour ce photographe : une autre séance est déjà prévue sur ce créneau ou il est incatif");
		}
		else {
			this.photographeAssigne = photographeAssigne;
		}*/
	}

	public Client getClientAssigne() {
		return clientAssigne;
	}

	public void setClientAssigne(Client clientAssigne) {
		this.clientAssigne = clientAssigne;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Statuts getStatut() {
		return statut;
	}

	public void setStatut(Statuts statut) {
		/*
		 * Fonctionnalité de changement de statut, en tenant compte des règles suivantes : 
			▪ Une séance PLANIFIEE peut être CONFIRMEE ou ANNULEE.  
			▪ Une séance CONFIRMEE peut être TERMINEE ou ANNULEE.  
			▪ Une séance TERMINEE ou ANNULEE ne peut plus être modifiée. 
			▪ Une séance ne peut être terminée que si sa date est passée.   
		 */
		
		/*switch (this.statut) {
		
		case PLANIFIEE :
			switch (statut) {
			case TERMINEE:
				System.err.println("Impossible de terminer une séance non confirmée");
				break;				
			default:
				this.statut=statut;					
			}
			break;
			
		case CONFIRMEE :
			switch (statut) {
			case PLANIFIEE:
				System.err.println("Impossible de déconfirmer une séance déjà confirmée");
				break;	
			case TERMINEE :
				if((LocalDateTime.now()).isBefore(this.dateSeance)) {
					System.err.println("Impossible de terminer une séance dont la date n'est pas passée");
				}else {
					this.statut=statut;	
				}
			default:
				this.statut=statut;					
			}
			break;
		default :
			System.err.println("Impossible de modifer le statut d'une séance déjà annulée ou terminée");
		}*/
		
		this.statut = statut;
		
			
			
		
	}
	
	public BigDecimal getPrix() {
		return this.prix;
	}




	@Override
	public String toString() {
		return "Seance [dateSeance=" + dateSeance + ", dureeEnMinutes=" + dureeEnMinutes + ", lieu=" + lieu
				+ ", photographeAssigne=" + photographeAssigne + ", clientAssigne=" + clientAssigne + ", type=" + type
				+ ", statut=" + statut + ", prix=" + prix + "]";
	}




	@Override
	public int hashCode() {
		return Objects.hash(clientAssigne, dateSeance, dureeEnMinutes, lieu, photographeAssigne, statut, type);
	}




	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Seance other = (Seance) obj;
		return Objects.equals(clientAssigne, other.clientAssigne) && Objects.equals(dateSeance, other.dateSeance)
				&& dureeEnMinutes == other.dureeEnMinutes && Objects.equals(lieu, other.lieu)
				&& Objects.equals(photographeAssigne, other.photographeAssigne) && statut == other.statut
				&& Objects.equals(type, other.type);
	}
	
	
	public String toHtml() {
	    String html = """
	        <html>
			<head>
				<style>
					table {
						border-collapse: collapse;
						width: 100%%;
					}

					.header-table {
						border: 1px solid black;
					}

					.cell {
						border: 1px solid black;
						vertical-align: top;
						text-align: left;
						padding: 10px;
					}

					.title {
						font-weight: bold;
					}
				</style>
			</head>
	        <body>
	            <h1>Facture</h1>
	            <table class="header-table">
	    		      <tr>
	    		      		<td class="cell">
	    		      			<p class="title">Photographe :</p>
					    		<p>%s</p>
					    		<p>%s</p>
	    		      		</td>
	    		      		<td class="cell">
	    		      			<p class="title">Client :</p>
					            <p>%s</p>
					    		<p>%s</p>
					    		<p>%s</p>
	    		      		</td>
	    		      </tr>
	            </table>
	            <h2>Détails de la séance</h2>
	            <p><b>Date :</b> %s</p>
	            <p><b>Lieu :</b> %s</p>

	            <table class="header-table">
	                <tr>
	                    <th>Type</th>
	                    <th>Durée</th>
	                    <th>Prix</th>
	                </tr>
	                <tr>
	                    <td>%s</td>
	                    <td>%d min</td>
	                    <td>%s €</td>
	                </tr>
	            </table>
	        </body>
	        </html>
	        """;
	    String client = "";
	    if (clientAssigne instanceof Personne) {
	    	client = ((Personne) clientAssigne).getPrenom() + " " + ((Personne) clientAssigne).getNom();
	    }
	    else if (clientAssigne instanceof Entreprise) {
	    	client = ((Entreprise) clientAssigne).getRaisonSociale();
	    }
	    else {
	    	System.err.println("Type de client non supporté");
	    }
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy à HH:mm");
		String dateFormatee = dateSeance.format(formatter);
	    return String.format(
	        html,
	        photographeAssigne.getNom(),
	        photographeAssigne.getEmail(),
	        client,
	        clientAssigne.getAdressePostale(),
	        clientAssigne.getEmail(),
	        dateFormatee,
	        lieu,
	        type,
	        dureeEnMinutes,
	        prix
	    );
	}
	
	
	public void generatePdf() {
		if (!Statuts.TERMINEE.equals(this.statut)) {
			System.err.println("Impossible de générer une facture pour une séance qui n'est pas terminée");
		}
		
		try (FileOutputStream os = new FileOutputStream("facture.pdf")) {
			String html = toHtml();
			PdfRendererBuilder builder = new PdfRendererBuilder();
	        builder.withHtmlContent(html, null);
	        builder.toStream(os);
	        builder.run();

	        System.out.println("PDF généré !");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
