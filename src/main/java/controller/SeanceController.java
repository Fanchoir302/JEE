package controller;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;


@Path("/seances")
public class SeanceController {

	private SeanceDAO seanceDAO = new SeanceDAO();

    @POST
	@Consumes(MediaType.APPLICATION_JSON)
	//@Produces(MediaType.APPLICATION_JSON)
	public void creerSeance(@QueryParam("title") String title) {
		
		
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