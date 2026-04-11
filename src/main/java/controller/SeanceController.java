package controller;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;

import DAO.ClientDAO;
import DAO.PhotographeDAO;
import DAO.SeanceDAO;
import DAO.SpecialiteDAO;
import entity.Client;
import entity.Photographe;
import entity.Seance;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/seances")
public class SeanceController {
	
	@GET
    @Path("/lister")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Seance> listerSeances() {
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

    
    @GET
    @Path("/getSpecialites")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<String> getSpecialites() {
        return SpecialiteDAO.listerToutesSpecialites();
    }
    
    @GET
    @Path("/getPhotographes")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Photographe> getPhotographes() {
        return PhotographeDAO.listerPhotographeDAO();
    }
    
    @GET
    @Path("/getClients")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Client> getClients() {
        return ClientDAO.listerClientDAO();
    }
    
    
    
    @GET
    @Path("/getPhotographesParSpecialite/{type}")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Photographe> getPhotographesParSpecialite(@PathParam("type") String type) {
        return PhotographeDAO.listerPhotographeParSpecialite(type);
    }
    

}