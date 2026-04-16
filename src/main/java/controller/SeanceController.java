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






@Path("/seances")
public class SeanceController {

	@GET
    @Path("/listerParPersonneEntreprise")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Seance> listerSeancesParPersonneEntreprise() {
        return SeanceDAO.listerSeanceDAOParPersonneEntreprise();
    }
    
    
	@POST
	@Path("/edit")
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
	@Produces(MediaType.TEXT_PLAIN)
	public Response modifierPhotographe(
	        @FormParam("idPhotographeActuel") int idPhotographeActuel,
	        @FormParam("dateHeureActuelle") String dateHeureActuelleStr,
	        @FormParam("date") String dateStr,
	        @FormParam("heure") String heureStr,
	        @FormParam("duree") int duree,
	        @FormParam("lieu") String lieu,
	        @FormParam("type") String type,
	        @FormParam("idPhotographe") int idPhotographe,
	        @FormParam("idClient") int idClient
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
    public String changerStatutSeanceConfirmee(
    		@PathParam("date") String date,
            @PathParam("photographeId") int photographeId)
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
    public String changerStatutSeanceAnnulee(
    		@PathParam("date") String date,
            @PathParam("photographeId") int photographeId)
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
    public String changerStatutSeanceTerminee(
    		@PathParam("date") String date,
            @PathParam("photographeId") int photographeId)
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
    public ArrayList<String> getSpecialites() {
        return SpecialiteDAO.listerToutesSpecialites();
    }
       
    
    @GET
    @Path("/getPhotographesParSpecialite/{type}")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Photographe> getPhotographesParSpecialite(@PathParam("type") String type) {
        return PhotographeDAO.listerPhotographeParSpecialite(type);
    }
    
    @GET
    @Path("/getPhotographesActifsParSpecialite/{type}")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Photographe> getPhotographesActifsParSpecialite(@PathParam("type") String type) {
        return PhotographeDAO.listerPhotographesActifsParSpecialite(type);
    }
    
	@GET
	@Path("/lister")
	@Produces(MediaType.APPLICATION_JSON)
	public ArrayList<Seance> listerSeances() {
		return SeanceDAO.listerSeanceDAO();
	}
	
	@GET
	@Path("/listerTerminee")
	@Produces(MediaType.APPLICATION_JSON)
	public ArrayList<Seance> listerSeancesTerminees(@Context HttpServletRequest request) {
		return SeanceDAO.listerSeanceTermineeDAO();
	}

	@GET
	@Path("/hello")
	@Produces(MediaType.TEXT_PLAIN)
	public String hello() {
		return "Hello World!";
	}
	
	@GET
	@Path("/facture")
	@Produces("application/pdf")
	public Response getFacture(
			@QueryParam("date") String dateString,
			@QueryParam("photographe") int photographeId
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
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED) // Important pour les formulaires standards
    @Produces(MediaType.TEXT_PLAIN)
    public Response creerSeance(@FormParam("date") String date, 
                               @FormParam("heure") String heure,
		                       @FormParam("duree") int duree,
                               @FormParam("lieu") String lieu,
                               @FormParam("photographe") int photographeId,
                               @FormParam("specialite") String type,
                               @FormParam("client") String email_client) {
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
	public Response supprimerSeance(
			@QueryParam("date") String dateString,
			@QueryParam("photographe") int photographeId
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
