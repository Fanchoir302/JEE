package controller;

import java.net.URI;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
//import java.util.List;

import DAO.SeanceDAO;
import DAO.PhotographeDAO;
import DAO.ClientDAO;
import entity.Photographe;
import entity.Seance;
import entity.Client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
//import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

@Path("/seance")
public class SeanceController {


	@GET
	@Produces(MediaType.TEXT_PLAIN)
	@Path("/hello")
	public String hello() {
		return "Hello World!";
	}

	@Context
    UriInfo uriInfo;

	@POST
	@Path("/creer")
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED) // Important pour les formulaires standards
    @Produces(MediaType.TEXT_PLAIN)
    public Response creerSeance(@FormParam("date") LocalDate date, 
                               @FormParam("heure") LocalTime heure,
							   @FormParam("duree") int duree,
                               @FormParam("lieu") String lieu,
                               @FormParam("photographe") int photographeId,
                               @FormParam("type") String type,
                               @FormParam("client") String email_client) {
        
		Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(photographeId);	
		if(photographe == null) {
			throw new IllegalArgumentException("Photographe avec l'ID " + photographeId + " n'existe pas.");
		}

		Client client = ClientDAO.obtenirClientParEmailDAO(email_client);


		if(client ==null){
			throw new IllegalArgumentException("Client avec l'email " + email_client + " n'existe pas.");
		}
		

		LocalDateTime date_et_heure = LocalDateTime.of(date, heure);						
		Seance nouvelle_seance = new Seance(date_et_heure, duree, lieu, photographe, client, type); 
        
		SeanceDAO.creerSeanceDAO(date_et_heure, duree, lieu, type, photographe, client);


		URI location = uriInfo.getAbsolutePathBuilder().path(String.valueOf(nouvelle_seance.getId())).build();

		return Response.created(location).build();
        //return Response.ok("Objet créé : " + nouvelle_seance.toString()).build();
	}


   

}

/**
 * 
 * 
 * package org.tutorial;

import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/books")
public class BookController {
	
	@GET
	@Produces(MediaType.TEXT_PLAIN)
	@Path("/hello")
	public String hello() {
	return "Hello World!";
	}
	
	//private BookDAO bookDAO = new BookDAOMockImpl();
	private BookDAO bookDAO = new BookDAOImpl();
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public String getBooks(@QueryParam("title") String title) {
		System.out.println("OUIIIIIIII");
		if(title!=null && title !="") {
			List<Book> books = bookDAO.findByTitle(title);
			GsonBuilder builder = new GsonBuilder();
			Gson gson = builder.create();
			String json = gson.toJson(books);
			return json;
		}
		else {
			List<Book> books = bookDAO.findByAll();
			GsonBuilder builder = new GsonBuilder();
			Gson gson = builder.create();
			String json = gson.toJson(books);
	  return json;
		}
		
	  
	}
}

 */