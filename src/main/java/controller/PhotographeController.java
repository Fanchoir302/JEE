package controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import entity.Photographe;
import DAO.PhotographeDAO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/photographes")
public class PhotographeController {
    
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Photographe> listerPhotographes(@Context HttpServletRequest request) {
        return PhotographeDAO.listerPhotographeDAO();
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
