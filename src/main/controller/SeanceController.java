package main.controller;

import java.util.ArrayList;
import main.model.Seance;
import main.DAO.SeanceDAO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/seances")
public class SeanceController {
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public static ArrayList<Seance> listerSeances(@Context HttpServletRequest request) {
		SeanceDAO seanceDAO = new SeanceDAO();
		return seanceDAO.listerSeances();
	}
}