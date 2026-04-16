package controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import entity.Photographe;
import DAO.PhotographeDAO;
import DAO.SpecialiteDAO;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/photographes")
public class PhotographeController {
    
    @GET
    @Path("/lister")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Photographe> listerPhotographes() {
        return PhotographeDAO.listerPhotographeDAO();
    }
    
    @GET
    @Path("/listerActifs")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Photographe> listerPhotographesActifs() {
        return PhotographeDAO.listerPhotographesActifsDAO();
    }
    
    @GET
    @Path("/getIds")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Integer> getIds() {
		return PhotographeDAO.listerIdPhotographeDAO();
    }
    
    @POST
    @Path("/edit/{id}")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.TEXT_PLAIN)
    public String modifierPhotographe(
            @PathParam("id") int id,
            @FormParam("nom") String nom,
            @FormParam("email") String email,
            @FormParam("specialite") List<String> specialites
    ) throws SQLException {

    	ArrayList<String> liste = new ArrayList<>(specialites);

        PhotographeDAO.modifierPhotographeDAO(id, nom, email, liste);

        return "Photographe modifié avec succès";
    }

    @POST
    @Path("/toggle/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    public String togglePhotographe(@PathParam("id") int id) throws SQLException {
        PhotographeDAO.changerStatutPhotographeDAO(id);
        return "Statut du photographe modifié avec succès";
    }

    @GET
    @Path("/getSpecialites")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<String> getSpecialites() {
        return SpecialiteDAO.listerToutesSpecialites();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Photographe getPhotographeParId(@PathParam("id") int id) throws SQLException {
    	return PhotographeDAO.obtenirPhotographeParIdDAO(id);
    }


    
    @POST
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response creerPhotographe(
		@FormParam("nom") String nom,
		@FormParam("email") String email,
		@FormParam("specialite") List<String> specialites,
		@FormParam("statut") boolean estActif
	) {
		ArrayList<String> liste = new ArrayList<>(specialites);
    	
    	PhotographeDAO.creerPhotographeDAO(nom, email, liste, estActif);
    	
    	return Response.ok("Photographe crée avec succès").build();
    }
    
    @DELETE
	public Response supprimerPhotographe(
			@QueryParam("id") int id) {
		System.out.println("Tentative de suppression détectée");		
		
		PhotographeDAO.supprimerPhotographeDAO(id);

		return Response.ok("Photographe supprimé avec succès").build();
	}

    @GET
    @Path("/statistiques_nb_seances")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Object[]> getTop5PhotographesParNombreSeances() {
        return PhotographeDAO.top5PhotographeParNombreSeances();
    }

    @GET
    @Path("/statistiques_duree_cumulee")
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Object[]> getTop5PhotographesParDureeCumuleeSeances() {
        return PhotographeDAO.top5PhotographesParDureeCumuleeSeances();
    }
}
