package controller;

import java.util.List;

@Path("/photographe")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
public class PhotographeController {

    public PhotographeDAO photographeDAO = new PhotographeDAO();


    @POST
    @Path("/edit/{id}")
    public String modifierPhotographe(
            @PathParam("id") int id,
            @FormParam("nom") String nom,
            @FormParam("email") String email,
            @FormParam("estActif") boolean estActif,
            @FormParam("speSuppr[]") List<String> listeSpeSuppr,
            @FormParam("speAj[]") List<String> listeSpeAj
    ) throws SQLException {

        photographeDAO.modifierPhotographeDAO(id, nom, email);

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
    @Produces(MediaType.APPLICATION_JSON)
    public List<Integer> getIds() throws SQLException {
        return photographeDAO.listerIdPhotographeDAO();
    }
    
    @GET
    @Path("/edit/getPhotographeParId")
    @Produces(MediaType.APPLICATION_JSON)
    public Photographe getPhotographeParId(@QueryParam("id") int id) throws SQLException {
    	return photographeDAO.photographeParId(id);
    }
    
   


}