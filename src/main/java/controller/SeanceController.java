package controller;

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
import DAO.ClientDAO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.core.Response;
//import jakarta.ws.rs.core.Response;
//import jakarta.ws.rs.core.UriInfo;






@Path("/seances")
public class SeanceController {

	@GET
	@Path("/lister")
	@Produces(MediaType.APPLICATION_JSON)
	public ArrayList<Seance> listerSeances(@Context HttpServletRequest request) {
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
	public String supprimerSeance(
			@QueryParam("date") String dateString,
			@QueryParam("photographe") int photographeId
			) {
		System.out.println("Tentative de suppression détectée");
		
		LocalDateTime date = LocalDateTime.parse(dateString);
		System.out.println("Date: " + date);
		
		Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(photographeId);
		System.out.println("Photographe: " + photographe);

		SeanceDAO.supprimerSeanceDAO(date, photographe);

		return "Séance supprimée avec succès";
	}
}
