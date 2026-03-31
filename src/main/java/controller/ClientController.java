package controller;

import java.util.ArrayList;
import entity.Client;
import DAO.ClientDAO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/clients")
public class ClientController {
    
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public static ArrayList<Client> listerClients(@Context HttpServletRequest request) {
        ClientDAO clientDAO = new ClientDAO();
        return clientDAO.listerClientDAO();
    }
}