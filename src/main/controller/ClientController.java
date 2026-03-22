package main.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import main.DAO.ClientDAO;
import main.DAO.Int;

@Path("/client")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
public class ClientController {

    private ClientDAO clientDAO = new ClientDAO();


    @POST
    @Path("/edit/{id}")
    public String modifierClient(@FormParam("id") Int id, @FormParam("nom") String nom, @FormParam("mail") String mail, @FormParam("adresse") String adresse) {

        clientDAO.modifierClientDAO(id, nom, mail, adresse);
        return "Client modifié avec succès";
    }
}
