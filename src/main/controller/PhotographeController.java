package main.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import main.DAO.PhotographeDAO;
import main.DAO.Int;

@Path("/photographe")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
public class PhotographeController {

    private PhotographeDAO photograheDAO = new PhotographeDAO();


    @POST
    @Path("/edit/{id}")
    public String modifierPhotographe(
            @PathParam("id") int id,
            @FormParam("nom") String nom,
            @FormParam("mail") String mail,
            @FormParam("estActif") boolean estActif,
            @FormParam("speSuppr") List<String> listeSpeSuppr,
            @FormParam("speAj") List<String> listeSpeAj
    ) {

        photographeDAO.modifierPhotographeDAO(id, nom, mail, estActif);

        if (listeSpeSuppr != null) {
            for (String spe : listeSpeSuppr) {
                photographeDAO.supprimerSpecialitePhotographeDAO(id, spe);
            }
        }

        if (listeSpeAj != null) {
            for (String spe : listeSpeAj) {
                photographeDAO.ajouterSpecialitePhotographeDAO(id, spe);
            }
        }

        return "Photographe modifié avec succès";
    }




    @GET
    @Path("/edit/getIds")
    public void getIds(PrintWriter out) {
        ArrayList<Integer> ids = photographeDAO.listerIdPhotographeDAO();

        out.print("[");
        for (int i = 0; i < ids.size(); i++) {
            out.print(ids.get(i));
            if (i < ids.size() - 1) out.print(",");
        }
        out.print("]");
    }

    @GET
    @Path("/edit/getPhotographeParId")
    public void getPhotographeParId(@QueryParam("id") int id, PrintWriter out) {

        Photographe photographe = photographeDAO.photographeParId(id);

        StringBuilder json = new StringBuilder();
        json.append("[\"")
            .append(photographe.getNom()).append("\",\"")
            .append(photographe.getEmail()).append("\",\"")
            .append(photographe.getEstActif()).append("\",");

        // Liste des spécialités
        json.append("[");
        List<String> specialites = photographe.getSpecialites();
        for (int i = 0; i < specialites.size(); i++) {
            json.append("\"").append(specialites.get(i)).append("\"");
            if (i < specialites.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");

        json.append("]");

        out.print(json.toString());
    }



}