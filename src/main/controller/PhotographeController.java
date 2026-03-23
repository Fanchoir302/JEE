@Path("/photographe")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
public class PhotographeController {

    private PhotographeDAO photograheDAO = new PhotographeDAO();


    @POST
    @Path("/edit/{id}")
    public String modifierPhotographe(@FormParam("id") Int id, @FormParam("nom") String nom, @FormParam("mail") String mail, ArrayList<String> listeSpeSuppr, ArrayList<String> listeSpeAj) {

        photograheDAO.modifierPhotographeDAO(id, nom, mail);
        for spesupp in listeSpeSuppr{
            photographeDAO.supprimerSpecialitePhotgrapheDAO(id, spesupp);
        }
        for speaj in listeSpeAj{
            photographeDAO.ajouterSpecialitePhotographeDAO(id, speaj);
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