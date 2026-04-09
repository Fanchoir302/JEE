package controller;

//import java.net.URI;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
//import java.util.List;

import java.util.ArrayList;
import entity.Seance;
import DAO.SeanceDAO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

import DAO.SeanceDAO;
import DAO.PhotographeDAO;
import DAO.ClientDAO;
import entity.Photographe;
import entity.Seance;
import entity.Client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
//import jakarta.ws.rs.QueryParam;
//import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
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
	@Path("/hello")
	@Produces(MediaType.TEXT_PLAIN)
	public String hello() {
		return "Hello World!";
	}


	@POST
	@Path("/creer")
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED) // Important pour les formulaires standards
    @Produces(MediaType.TEXT_PLAIN)
    public String creerSeance(@FormParam("date") String date, 
                               @FormParam("heure") String heure,
							   @FormParam("duree") int duree,
                               @FormParam("lieu") String lieu,
                               @FormParam("photographe") int photographeId,
                               @FormParam("specialite") String type,
                               @FormParam("client") String email_client) throws IllegalArgumentException {
        

		LocalDate dateParsed= LocalDate.parse(date);
		LocalTime heureParsed = LocalTime.parse(heure);

		Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(photographeId);	
		if(photographe == null) {
			throw new IllegalArgumentException("Photographe avec l'ID " + photographeId + " n'existe pas.");
		}

		Client client = ClientDAO.obtenirClientParEmailDAO(email_client);


		if(client ==null){
			throw new IllegalArgumentException("Client avec l'email " + email_client + " n'existe pas.");
		}
		

		LocalDateTime date_et_heure = LocalDateTime.of(dateParsed, heureParsed);						
		//Seance nouvelle_seance = new Seance(date_et_heure, duree, lieu, photographe, client, type); 
        
		SeanceDAO.creerSeanceDAO(date_et_heure, duree, lieu, type, photographe, client);


		//URI location = uriInfo.getAbsolutePathBuilder().path(String.valueOf(nouvelle_seance.getId())).build();

		return "Nouvelle séance créée avec succès : " ;// + nouvelle_seance.toString();
        //return Response.ok("Objet créé : " + nouvelle_seance.toString()).build();
	}


   

}
