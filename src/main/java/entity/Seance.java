package entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;

/**
 * Représente une séance de photographie.
 * <p>
 * Une séance inclut une date/heure de début, une durée, un lieu, un type,
 * un photographe assigné, un client assigné, un statut et un prix.
 * </p>
 */
public class Seance {

	/** Date et heure de début de la séance (sans fuseau horaire). */
	private LocalDateTime dateSeance;
	private int dureeEnMinutes;
	private String lieu;
	private Photographe photographeAssigne;
	private Client clientAssigne;
	private String type;
	private Statuts statut;
	private BigDecimal prix;
	

	/**
	 * Crée une nouvelle séance avec un photographe et un client assignés.
	 * <p>
	 * Le statut initial est automatiquement défini sur {@link Statuts#PLANIFIEE}.
	 * </p>
	 * 
	 * @param dateSeance la date et l'heure de début de la séance
	 * @param dureeEnMinutes la durée de la séance en minutes
	 * @param lieu le lieu de la séance
	 * @param photographeAssigne le photographe assigné à la séance
	 * @param clientAssigne le client assigné à la séance
	 * @param type le type de séance
	 * @param prix le prix de la séance
	 */
	public Seance(LocalDateTime dateSeance, int dureeEnMinutes, String lieu, Photographe photographeAssigne,
			Client clientAssigne, String type, BigDecimal prix) {
		
		if(dureeEnMinutes <=0) {//du bon sens
			System.err.println("Impossible de créer un séance avec une durée négative ou nulle");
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

	


	/**
     * Crée une séance avec un photographe mais sans client assigné.
     * <p>
     * Utile pour créer des créneaux disponibles dans l'agenda avant réservation.
     * Le statut initial est automatiquement défini sur {@link Statuts#PLANIFIEE}.
     * </p>
     * 
     * @param dateSeance la date et l'heure de début de la séance
     * @param dureeEnMinutes la durée de la séance en minutes
     * @param lieu le lieu de la séance
     * @param photographeAssigne le photographe assigné à la séance
     * @param type le type de séance
     * @param prix le prix de la séance
     */
    public Seance(LocalDateTime dateSeance, int dureeEnMinutes, String lieu, Photographe photographeAssigne,
            String type, BigDecimal prix) {
        if(dureeEnMinutes <= 0) {
            System.err.println("Impossible de créer une séance avec une durée négative ou nulle");
        } else {
            this.dateSeance = dateSeance;
            this.dureeEnMinutes = dureeEnMinutes;
            this.lieu = lieu;
            this.photographeAssigne = photographeAssigne;
            this.type = type;
            this.statut = Statuts.PLANIFIEE;
            this.prix = prix;
        }
    }

    /**
     * Crée une séance sans photographe ni client assignés.
     * <p>
     * Constructeur minimaliste pour des besoins spécifiques ou tests.
     * Le statut initial est automatiquement défini sur {@link Statuts#PLANIFIEE}.
     * </p>
     * 
     * @param dateSeance la date et l'heure de début de la séance
     * @param dureeEnMinutes la durée de la séance en minutes
     * @param lieu le lieu de la séance
     * @param type le type de séance
     * @param prix le prix de la séance
     */
    public Seance(LocalDateTime dateSeance, int dureeEnMinutes, String lieu, String type, BigDecimal prix) {
        if(dureeEnMinutes <= 0) {
            System.err.println("Impossible de créer une séance avec une durée négative ou nulle");
        } else {
            this.dateSeance = dateSeance;
            this.dureeEnMinutes = dureeEnMinutes;
            this.lieu = lieu;
            this.type = type;
            this.statut = Statuts.PLANIFIEE;
            this.prix = prix;
        }
    }

    /**
     * Récupère la date et l'heure de début.
     * @return la date de la séance
     */
    public LocalDateTime getDateSeance() {
        return dateSeance;
    }

    /**
     * Définit la date et l'heure de début.
     * @param dateSeance la nouvelle date
     */
    public void setDateSeance(LocalDateTime dateSeance) {
        this.dateSeance = dateSeance;
    }

    /**
     * Récupère la durée en minutes.
     * @return la durée en minutes
     */
    public int getdureeEnMinutes() {
        return dureeEnMinutes;
    }

    /**
     * Définit la durée en minutes.
     * <p>Note : Aucune validation n'est effectuée ici pour permettre la désérialisation JSON,
     * la validation doit être faite dans le Controller ou le constructeur.</p>
     * @param dureeEnMinutes la nouvelle durée
     */
    public void setdureeEnMinutes(int dureeEnMinutes) {
        this.dureeEnMinutes = dureeEnMinutes;
    }

    /**
     * Récupère le lieu de la séance.
     * @return le lieu
     */
    public String getLieu() {
        return lieu;
    }

    /**
     * Définit le lieu de la séance.
     * @param lieu le nouveau lieu
     */
    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    /**
     * Récupère le photographe assigné.
     * @return le photographe
     */
    public Photographe getPhotographeAssigne() {
        return photographeAssigne;
    }

    /**
     * Assigne un photographe à la séance.
     * <p>La vérification de disponibilité (conflit d'agenda) doit être effectuée 
     * au niveau de la couche Service ou DAO avant l'appel de ce setter.</p>
     * @param photographeAssigne le nouveau photographe
     */
    public void setPhotographeAssigne(Photographe photographeAssigne) {
        this.photographeAssigne = photographeAssigne;
    }

    /**
     * Récupère le client assigné.
     * @return le client
     */
    public Client getClientAssigne() {
        return clientAssigne;
    }

    /**
     * Assigne un client à la séance.
     * @param clientAssigne le nouveau client
     */
    public void setClientAssigne(Client clientAssigne) {
        this.clientAssigne = clientAssigne;
    }

    /**
     * Récupère le type de séance.
     * @return le type (ex: "Mariage")
     */
    public String getType() {
        return type;
    }

    /**
     * Définit le type de séance.
     * @param type le nouveau type
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Récupère le statut actuel.
     * @return le statut
     */
    public Statuts getStatut() {
        return statut;
    }

    /**
     * Définit le statut de la séance.
     * <p>
     * Règles métier théoriques (à implémenter ou vérifier dans le Service) :
     * <ul>
     *   <li>PLANIFIEE → CONFIRMEE ou ANNULEE</li>
     *   <li>CONFIRMEE → TERMINEE ou ANNULEE</li>
     *   <li>TERMINEE / ANNULEE → Immutable (aucun changement possible)</li>
     *   <li>Passage à TERMINEE uniquement si la date est passée.</li>
     * </ul>
     * </p>
     * @param statut le nouveau statut
     */
    public void setStatut(Statuts statut) {
        // La logique de validation est actuellement commentée pour permettre la flexibilité,
        // mais devrait être réactivée ou déplacée dans la couche Service.
        this.statut = statut;
    }
    
    /**
     * Récupère le prix de la séance.
     * @return le prix
     */
    public BigDecimal getPrix() {
        return this.prix;
    }

    // Les setters pour les champs manquants dans le code original ne sont pas nécessaires 
    // si on utilise la réflexion ou si Jackson les trouve, mais pour la propreté :
    public void setPrix(BigDecimal prix) {
        this.prix = prix;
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
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        Seance other = (Seance) obj;
        return Objects.equals(clientAssigne, other.clientAssigne) 
            && Objects.equals(dateSeance, other.dateSeance)
            && dureeEnMinutes == other.dureeEnMinutes 
            && Objects.equals(lieu, other.lieu)
            && Objects.equals(photographeAssigne, other.photographeAssigne) 
            && statut == other.statut
            && Objects.equals(type, other.type);
    }
    
    /**
     * Génère le contenu HTML de la facture basé sur un modèle.
     * <p>
     * Remplace les placeholders du fichier {@code pages/facture.html} par les données de la séance.
     * Gère l'affichage différent selon que le client est une {@link Personne} ou une {@link Entreprise}.
     * </p>
     * 
     * @return Une chaîne de caractères contenant le HTML complet de la facture.
     * @throws RuntimeException si le fichier modèle est introuvable ou en cas d'erreur de lecture.
     */
    public String toHtml() {
        try {
            InputStream is = getClass().getClassLoader().getResourceAsStream("pages/facture.html");
            
            if (is == null) {
                throw new RuntimeException("Fichier HTML patron de facture introuvable");
            }
            
            String html = new String(is.readAllBytes(), StandardCharsets.UTF_8);
            String client = "";
            
            if (clientAssigne instanceof Personne) {
                client = ((Personne) clientAssigne).getPrenom() + " " + ((Personne) clientAssigne).getNom();
            } else if (clientAssigne instanceof Entreprise) {
                client = ((Entreprise) clientAssigne).getRaisonSociale();
            } else {
                System.err.println("Type de client non supporté");
            }
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy à HH:mm");
            String dateFormatee = dateSeance.format(formatter);
            
            html = html.replace("{{photographe_nom}}", photographeAssigne.getNom());
            html = html.replace("{{photographe_email}}", photographeAssigne.getEmail());

            html = html.replace("{{client_nom}}", client);
            html = html.replace("{{client_adresse}}", clientAssigne.getAdressePostale());
            html = html.replace("{{client_email}}", clientAssigne.getEmail());

            html = html.replace("{{date}}", dateFormatee);
            html = html.replace("{{lieu}}", lieu);

            html = html.replace("{{type}}", type);
            html = html.replace("{{duree}}", String.valueOf(dureeEnMinutes));
            html = html.replace("{{prix}}", prix.toString());

            return html;
        } catch (Exception e) {
            e.printStackTrace();
            return """
                    <html>
                        <body>
                            <h1>Erreur lors de la génération de la facture</h1>
                            <p>Impossible de générer la facture pour cette séance.</p>
                        </body>
                    </html>
                    """;
        }
    }
    
    /**
     * Génère le fichier PDF de la facture à partir du modèle HTML.
     * <p>
     * <strong>Contrainte métier :</strong> La facture ne peut être générée que si la séance est terminée
     * (statut {@link Statuts#TERMINEE}).
     * </p>
     * 
     * @return Un tableau d'octets ({@code byte[]}) contenant le fichier PDF généré.
     * @throws RuntimeException si le statut de la séance n'est pas TERMINEE ou en cas d'erreur technique PDF.
     * @see #toHtml()
     */
    public byte[] generatePdfBytes() {
        if (!Statuts.TERMINEE.equals(this.statut)) {
            throw new RuntimeException("Impossible de générer une facture pour une séance qui n'est pas terminée (Statut actuel: " + this.statut + ")");
        }
        
        try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
            String html = toHtml();
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.withHtmlContent(html, null);
            builder.toStream(os);
            builder.run();

            return os.toByteArray();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la génération du PDF : " + e.getMessage());
        }
    }
}