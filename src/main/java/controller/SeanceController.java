package controller;

import java.sql.SQLException;
import java.time.LocalDateTime;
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
    public String modifierPhotographe(
    		@FormParam("idPhotographeActuel") int idPhotographeActuel,
            @FormParam("dateHeureActuelle") String dateHeureActuelleStr,
            @FormParam("dateHeure") String dateHeureStr,
            @FormParam("duree") int duree,
            @FormParam("lieu") String lieu,
            @FormParam("type") String type,
            @FormParam("idPhotographe") int idPhotographe,
            @FormParam("idClient") int idClient
            
    ) throws SQLException {

    	LocalDateTime dateHeureActuelle = LocalDateTime.parse(dateHeureActuelleStr);
    	LocalDateTime dateHeure = LocalDateTime.parse(dateHeureStr);

        
        // Récupérer le photographe initialement assigné à la séance
        Photographe photographeActuel = PhotographeDAO.obtenirPhotographeParIdDAO(idPhotographeActuel);
        
     // Récupérer le photographe nouvellement assigné à la séance
        Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(idPhotographe);
        
     // Récupérer le client nouvellement assigné à la séance
        Client client = ClientDAO.obtenirClientParIdDAO(idClient);

        SeanceDAO.modifierSeanceDAO(dateHeureActuelle, photographeActuel, dateHeure, duree, lieu, type, photographe, client);

        return "Seance modifié avec succès";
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