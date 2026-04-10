package controller;

import java.util.ArrayList;
import entity.Seance;
import DAO.SeanceDAO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/seances")
public class SeanceController {
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public ArrayList<Seance> listerSeances(@Context HttpServletRequest request) {
		return SeanceDAO.listerSeanceDAO();
	}
	
	@DELETE
	public void supprimerSeance(
			@QueryParam("date") String date,
			@QueryParam("photographe") int photographe
			) {
		System.out.println("Tentative de suppression détectée");
		System.out.println("Date: " + date);
		System.out.println("Photographe: " + photographe);
	}
}