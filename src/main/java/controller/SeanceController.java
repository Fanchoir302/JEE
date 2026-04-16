package controller;

import java.sql.SQLException;
//import java.net.URI;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
//import java.util.List;

import java.util.ArrayList;

import entity.Photographe;
import entity.Seance;
import entity.Client;
import DAO.PhotographeDAO;
import DAO.SeanceDAO;
import DAO.SpecialiteDAO;
import DAO.ClientDAO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.DELETE;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;






@Path("/seances")
@Tag(name = "Gestion des Séances", description = "API permettant de gérer le cycle de vie des séances")
public class SeanceController {

    @GET
    @Path("/listerParPersonneEntreprise")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Lister les séances par clients personnes ou entreprises",
        description = "Retourne toutes les séances associées à des clients personnes ou entreprises."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des séances récupérée avec succès",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON,
                array = @ArraySchema(schema = @Schema(implementation = Seance.class))
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public ArrayList<Seance> listerSeancesParPersonneEntreprise() {
        return SeanceDAO.listerSeanceDAOParPersonneEntreprise();
    }
    
    
    @POST
    @Path("/edit")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(
        summary = "Modifier une séance",
        description = "Met à jour une séance existante en modifiant le photographe, la date, l'heure, la durée, le lieu ou le type."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Séance modifiée avec succès",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides ou format de date incorrect",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public Response modifierPhotographe(
            @FormParam("idPhotographeActuel") @Parameter(description = "Identifiant du photographe actuel") int idPhotographeActuel,
            @FormParam("dateHeureActuelle") @Parameter(description = "Date et heure actuelles de la séance au format ISO") String dateHeureActuelleStr,
            @FormParam("date") @Parameter(description = "Nouvelle date de la séance au format ISO") String dateStr,
            @FormParam("heure") @Parameter(description = "Nouvelle heure de la séance au format HH:mm") String heureStr,
            @FormParam("duree") @Parameter(description = "Durée de la séance en minutes") int duree,
            @FormParam("lieu") @Parameter(description = "Lieu de la séance") String lieu,
            @FormParam("type") @Parameter(description = "Type de séance") String type,
            @FormParam("idPhotographe") @Parameter(description = "Identifiant du photographe") int idPhotographe,
            @FormParam("idClient") @Parameter(description = "Identifiant du client") int idClient
    ) {
		try {
	

	    // DateTime actuel (avant modification)
	    LocalDateTime dateHeureActuelle = LocalDateTime.parse(dateHeureActuelleStr);

	    LocalDate date = null;
	    LocalTime heure = null;

	    // Si une nouvelle date est fournie
	    if (dateStr != null && !dateStr.isBlank()) {
	        date = LocalDate.parse(dateStr);
	    }

	    // Si une nouvelle heure est fournie
	    if (heureStr != null && !heureStr.isBlank()) {
	        heure = LocalTime.parse(heureStr);
	    }

	    // Reconstruction de la nouvelle date+heure
	    LocalDateTime date_et_heure;

	    if (date != null && heure != null) {
	        date_et_heure = LocalDateTime.of(date, heure);
	    }
	    else if (date == null && heure != null) {
	        date_et_heure = LocalDateTime.of(dateHeureActuelle.toLocalDate(), heure);
	    }
	    else if (date != null && heure == null) {
	        date_et_heure = LocalDateTime.of(date, dateHeureActuelle.toLocalTime());
	    }
	    else {
	        // Aucun changement → garder l’ancienne valeur
	        date_et_heure = null;
	    }

	    // Récupération des entités
	    Photographe photographeActuel = PhotographeDAO.obtenirPhotographeParIdDAO(idPhotographeActuel);
	    Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(idPhotographe);
	    Client client = ClientDAO.obtenirClientParIdDAO(idClient);

	    // Mise à jour
	    SeanceDAO.modifierSeanceDAO(dateHeureActuelle, photographeActuel, date_et_heure, duree, lieu, type, photographe, client);

	    return Response.ok("{\"success\": true}").build();
		}
		catch (IllegalArgumentException e) {
	        return Response.status(Response.Status.BAD_REQUEST)
	                       .entity("{\"success\": false, \"message\": \"" + e.getMessage() + "\"}")
	                       .build();
	    }
	}
	
    @POST
    @Path("/changerStatutSeanceConfirmee/{date}/{photographeId}")
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(
        summary = "Confirmer une séance",
        description = "Change le statut d'une séance pour le marquer comme confirmée."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Séance confirmée avec succès",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides ou format de date incorrect",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public String changerStatutSeanceConfirmee(
            @PathParam("date") @Parameter(description = "Date et heure de la séance au format ISO", required = true) String date,
            @PathParam("photographeId") @Parameter(description = "Identifiant du photographe", required = true) int photographeId)
        throws SQLException {
		try {
			LocalDateTime dateTime = LocalDateTime.parse(date);
			Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(photographeId);
        	SeanceDAO.changerStatutSeanceConfirmeeDAO(dateTime, photographe);
        	return "Séance confirmée avec succès";
		} catch (IllegalArgumentException e) {
			return "Erreur : " + e.getMessage();
		}
    }
	
    @POST
    @Path("/changerStatutSeanceAnnulee/{date}/{photographeId}")
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(
        summary = "Annuler une séance",
        description = "Change le statut d'une séance pour le marquer comme annulée."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Séance annulée avec succès",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides ou format de date incorrect",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public String changerStatutSeanceAnnulee(
            @PathParam("date") @Parameter(description = "Date et heure de la séance au format ISO", required = true) String date,
            @PathParam("photographeId") @Parameter(description = "Identifiant du photographe", required = true) int photographeId)
        throws SQLException {
		try {
			LocalDateTime dateTime = LocalDateTime.parse(date);
			Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(photographeId);
        	SeanceDAO.changerStatutSeanceAnnuleeDAO(dateTime, photographe);
        	return "Séance annulée avec succès";
		} catch (IllegalArgumentException e) {
			return "Erreur : " + e.getMessage();
		}
    }
	
    @POST
    @Path("/changerStatutSeanceTerminee/{date}/{photographeId}")
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(
        summary = "Terminer une séance",
        description = "Change le statut d'une séance pour le marquer comme terminée."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Séance terminée avec succès",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides ou format de date incorrect",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public String changerStatutSeanceTerminee(
            @PathParam("date") @Parameter(description = "Date et heure de la séance au format ISO", required = true) String date,
            @PathParam("photographeId") @Parameter(description = "Identifiant du photographe", required = true) int photographeId)
        throws SQLException {
		try {
			LocalDateTime dateTime = LocalDateTime.parse(date);
			Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(photographeId);
        	SeanceDAO.changerStatutSeanceTermineeDAO(dateTime, photographe);
        	return "Séance terminée avec succès";
		} catch (IllegalArgumentException e) {
			return "Erreur : " + e.getMessage();
		}
    }

    
    @GET
    @Path("/getSpecialites")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Lister toutes les spécialités",
        description = "Retourne la liste de toutes les spécialités de séances disponibles."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des spécialités récupérée avec succès",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON,
                array = @ArraySchema(schema = @Schema(implementation = String.class))
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public ArrayList<String> getSpecialites() {
        return SpecialiteDAO.listerToutesSpecialites();
    }
       
    
    @GET
    @Path("/getPhotographesParSpecialite/{type}")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Lister les photographes par spécialité",
        description = "Retourne la liste des photographes correspondant à une spécialité donnée."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des photographes récupérée avec succès",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON,
                array = @ArraySchema(schema = @Schema(implementation = Photographe.class))
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public ArrayList<Photographe> getPhotographesParSpecialite(@PathParam("type") @Parameter(description = "Type de spécialité", required = true) String type) {
        return PhotographeDAO.listerPhotographeParSpecialite(type);
    }
    
    @GET
    @Path("/getPhotographesActifsParSpecialite/{type}")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Lister les photographes actifs par spécialité",
        description = "Retourne la liste des photographes actifs pour une spécialité donnée."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des photographes actifs récupérée avec succès",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON,
                array = @ArraySchema(schema = @Schema(implementation = Photographe.class))
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public ArrayList<Photographe> getPhotographesActifsParSpecialite(@PathParam("type") @Parameter(description = "Type de spécialité", required = true) String type) {
        return PhotographeDAO.listerPhotographesActifsParSpecialite(type);
    }
    
    @GET
    @Path("/lister")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Lister toutes les séances",
        description = "Retourne la liste de toutes les séances enregistrées."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des séances récupérée avec succès",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON,
                array = @ArraySchema(schema = @Schema(implementation = Seance.class))
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public ArrayList<Seance> listerSeances() {
        return SeanceDAO.listerSeanceDAO();
    }
    
    @GET
    @Path("/listerTerminee")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Lister les séances terminées",
        description = "Retourne la liste des séances qui ont été terminées."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des séances terminées récupérée avec succès",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON,
                array = @ArraySchema(schema = @Schema(implementation = Seance.class))
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public ArrayList<Seance> listerSeancesTerminees(@Context HttpServletRequest request) {
        return SeanceDAO.listerSeanceTermineeDAO();
    }
    @GET
    @Path("/hello")
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(
        summary = "Vérifier le service des séances",
        description = "Endpoint de test pour vérifier que le service des séances est disponible."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Service disponible",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
        )
    })
    public String hello() {
        return "Hello World!";
    }
    
    @GET
    @Path("/facture")
    @Produces("application/pdf")
    @Operation(
        summary = "Générer une facture PDF",
        description = "Retourne le PDF de la facture pour une séance donnée en fonction de la date et du photographe."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Facture PDF générée avec succès",
            content = @Content(mediaType = "application/pdf")
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides ou format de date incorrect",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public Response getFacture(
            @QueryParam("date") @Parameter(description = "Date et heure de la séance au format ISO", required = true) String dateString,
            @QueryParam("photographe") @Parameter(description = "Identifiant du photographe", required = true) int photographeId
    ) {
		
		try {
			LocalDateTime date = LocalDateTime.parse(dateString);
			
			Seance seance = SeanceDAO.obtenirSeanceParDateEtPhotographeIdDAO(date, photographeId);
			
			byte[] pdf = seance.generatePdfBytes();
			
			return Response.ok(pdf).build();
		}
		catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur serveur : " + e.getMessage())
                    .build();
        }
	}


    @POST
    @Path("/creer")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(
        summary = "Créer une séance",
        description = "Ajoute une nouvelle séance avec date, heure, durée, lieu, photographe, spécialité et client."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Séance créée avec succès",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides ou absentes",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public Response creerSeance(@FormParam("date") @Parameter(description = "Date de la séance au format ISO", required = true) String date,
                               @FormParam("heure") @Parameter(description = "Heure de la séance au format HH:mm", required = true) String heure,
	                               @FormParam("duree") @Parameter(description = "Durée de la séance en minutes", required = true) int duree,
                               @FormParam("lieu") @Parameter(description = "Lieu de la séance", required = true) String lieu,
                               @FormParam("photographe") @Parameter(description = "Identifiant du photographe", required = true) int photographeId,
                               @FormParam("specialite") @Parameter(description = "Type de spécialité", required = true) String type,
                               @FormParam("client") @Parameter(description = "Email du client", required = true) String email_client) {
        try {
            LocalDate dateParsed = LocalDate.parse(date);
            LocalTime heureParsed = LocalTime.parse(heure);

            Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(photographeId);
            if (photographe == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("Photographe avec l'ID " + photographeId + " n'existe pas.")
                        .build();
            }

            Client client = ClientDAO.obtenirClientParEmailDAO(email_client);
            if (client == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("Client avec l'email " + email_client + " n'existe pas.")
                        .build();
            }

            LocalDateTime date_et_heure = LocalDateTime.of(dateParsed, heureParsed);
            SeanceDAO.creerSeanceDAO(date_et_heure, duree, lieu, type, photographe, client);
            return Response.ok("Nouvelle séance créée avec succès.").build();
        }
        catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(e.getMessage())
                    .build();
        }
        catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur serveur : " + e.getMessage())
                    .build();
        }
    }
	
    @DELETE
    @Operation(
        summary = "Supprimer une séance",
        description = "Supprime une séance existante en fonction de sa date et du photographe associé."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Séance supprimée avec succès",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides ou format de date incorrect",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public Response supprimerSeance(
            @QueryParam("date") @Parameter(description = "Date et heure de la séance au format ISO", required = true) String dateString,
            @QueryParam("photographe") @Parameter(description = "Identifiant du photographe", required = true) int photographeId
            ) {
		System.out.println("Tentative de suppression détectée");
		
		LocalDateTime date = LocalDateTime.parse(dateString);
		System.out.println("Date: " + date);
		
		Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(photographeId);
		System.out.println("Photographe: " + photographe);

		SeanceDAO.supprimerSeanceDAO(date, photographe);

		return Response.ok("Séance supprimée avec succès").build();
	}
}
