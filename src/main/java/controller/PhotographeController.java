package controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import DAO.PhotographeDAO;
import entity.Photographe;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/photographe")
public class PhotographeController {

    public PhotographeDAO photographeDAO = new PhotographeDAO();


    @POST
    @Path("/edit/{id}")
    public String modifierPhotographe(
            @PathParam("id") int id,
            @FormParam("nom") String nom,
            @FormParam("email") String email,
            @FormParam("speAj[]") ArrayList<String> listeSpeAj
    ) throws SQLException {

        photographeDAO.modifierPhotographeDAO(id, nom, email, listeSpeAj); 

        return "Photographe modifié avec succès";
    }

    @GET
    @Path("/edit/getIds")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Integer> getIds() throws SQLException {
        return photographeDAO.listerIdPhotographeDAO();
    }
    
    @GET
    @Path("/edit/getPhotographeParId")
    @Produces(MediaType.APPLICATION_JSON)
    public Photographe getPhotographeParId(@QueryParam("id") int id) throws SQLException {
    	return photographeDAO.photographeParId(id);
    }
    
   


}