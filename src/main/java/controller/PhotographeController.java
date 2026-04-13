package controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import entity.Photographe;
import DAO.PhotographeDAO;
import DAO.SpecialiteDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.Consumes;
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
            @FormParam("SpeAj[]") String[] listeSpeAj
    ) throws SQLException {

        ArrayList<String> specialites = new ArrayList<>();

        if (listeSpeAj != null) {
            for (String spe : listeSpeAj) {
                specialites.add(spe);
            }
        }

        PhotographeDAO.modifierPhotographeDAO(id, nom, email, specialites);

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
    public void creerPhotographe(
		@FormParam("nom") String nom,
		@FormParam("email") String email,
		@FormParam("specialite") List<String> specialites,
		@FormParam("statut") boolean estActif
	) {
    	System.out.println("Tentative de création d'un photographe");
		ArrayList<String> liste = new ArrayList<>(specialites);
    	
    	System.out.println("Tentative d'ajout de " + nom + " email: " + "email" + email);
    	
    	
    	PhotographeDAO.creerPhotographeDAO(nom, email, liste, estActif);
    }
}
