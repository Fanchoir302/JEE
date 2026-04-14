package controller;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import entity.Client;
import entity.Photographe;
import DAO.ClientDAO;
import DAO.PhotographeDAO;
import DAO.SeanceDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/clients")
public class ClientController {
    
    @GET
    @Path("/lister")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Client> listerClients(@Context HttpServletRequest request) {
        return ClientDAO.listerClientDAO();
    }
    
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Client getClientParId(@PathParam("id") int id) throws SQLException {
    	return ClientDAO.obtenirClientParIdDAO(id);
    }
    
    @POST
    @Path("/edit/{id}")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.TEXT_PLAIN)
    public String modifierClient(
            @PathParam("id") int id,
            @FormParam("email") String email,
            @FormParam("adresse") String adressePostale,
            @FormParam("type") String type,
            @FormParam("nom") String nom,
            @FormParam("prenom") String prenom,
            @FormParam("raisonSociale") String raisonSociale            
    ) throws SQLException {

    	if (type.equals("client")) {
    		ClientDAO.modifierPersonneDAO(id, adressePostale, email, nom, prenom);
    	} else {
    		ClientDAO.modifierEntrepriseDAO(id, adressePostale, email, raisonSociale);
    	}

        return "Client modifié avec succès";
    }


    @POST
	@Path("/creer")
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED) 
    @Produces(MediaType.TEXT_PLAIN)
    public Response creerClient(@FormParam("type") String type,
    							@FormParam("adresse") String adresse, 
                               @FormParam("email") String email,
		                       @FormParam("raisonSociale") String raisonSociale,
                               @FormParam("nom") String nom,
                               @FormParam("prenom") String prenom,
                               @FormParam("emailEntreprise") String emailEntreprise,
                               @FormParam("adresseEntreprise") String adresseEntreprise) {
        //si ce'st une personne, raisonSociale sera null, sinon nom et prenom seront null
        try {
            
            if(type.equals("personne")){//cest une personne
  
                ClientDAO.creerPersonneDAO(adresse, email, nom, prenom);
            } 
            else if(type.equals("entreprise")){//c'est une entreprise
                
                ClientDAO.creerEntrepriseDAO(adresseEntreprise, emailEntreprise, raisonSociale);
            }
            else {
            	return Response.serverError().entity("Type de client invalide.").build();
            }

               
            return Response.ok("Nouveau client créé avec succès."+adresse+" "+email).build();
           
            
        }
        //si ca arrive c'est surement un probleme bdd
        catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur serveur : " + e.getMessage())
                    .build();
        }
    }
    
    @DELETE
	public String supprimerClient(
			@QueryParam("id") int id) {
		System.out.println("Tentative de suppression détectée");		
		
		ClientDAO.supprimerClientDAO(id);

		return "Client supprimé avec succès";
	}
}