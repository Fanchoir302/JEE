package controller;

import java.time.LocalDateTime;
import java.util.ArrayList;

import entity.Photographe;
import entity.Seance;
import DAO.PhotographeDAO;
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
	public String supprimerSeance(
			@QueryParam("date") String dateString,
			@QueryParam("photographe") int photographeId
			) {
		System.out.println("Tentative de suppression détectée");
		
		LocalDateTime date = LocalDateTime.parse(dateString);
		System.out.println("Date: " + date);
		
		Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(photographeId);
		System.out.println("Photographe: " + photographe);

		SeanceDAO.supprimerSeanceDAO(date, photographe);

		return "Séance supprimée avec succès";
	}
}