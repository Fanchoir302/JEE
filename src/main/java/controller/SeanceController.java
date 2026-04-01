package controller;

import java.util.ArrayList;
import entity.Seance;
import DAO.SeanceDAO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/seances")
public class SeanceController {
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public ArrayList<Seance> listerSeances(@Context HttpServletRequest request) {
		return SeanceDAO.listerSeanceDAO();
	}
}