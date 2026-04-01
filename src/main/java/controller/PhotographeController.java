package controller;

import java.util.ArrayList;
import entity.Photographe;
import DAO.PhotographeDAO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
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
    public void creerPhotographe(@Context HttpServletRequest request) {
    	System.out.println("Tentative de création de photographe");
    }
}
