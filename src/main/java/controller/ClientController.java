package controller;

import java.sql.SQLException;
import java.util.ArrayList;
import entity.Client;
import DAO.ClientDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Path("/clients")
@Tag(name = "Gestion des Clients", description = "API permettant de gérer le cycle de vie des clients (CRUD)")
public class ClientController {
    
    /**
     * Récupère la liste complète des clients.
     * Cette méthode est appelée par le frontend pour afficher le tableau des clients.
     */
    @GET
    @Path("/lister")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Lister tous les clients",
        description = "Retourne la liste de tous les clients enregistrés dans la base de données. "
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des clients récupérée avec succès",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON,
                array = @ArraySchema(schema = @Schema(implementation = Client.class))
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur (ex: problème de base de données)",
            content = @Content
        )
    })
    public ArrayList<Client> listerClients(@Context HttpServletRequest request) {
        return ClientDAO.listerClientDAO();
    }
    
    /**
     * Récupère un client par son identifiant.
     */
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Obtenir un client par ID",
        description = "Retourne les détails d'un client en fonction de son identifiant."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Client récupéré avec succès",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON,
                schema = @Schema(implementation = Client.class)
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Client non trouvé",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public Client getClientParId(@PathParam("id") @Parameter(description = "Identifiant du client", required = true) int id) throws SQLException {
        return ClientDAO.obtenirClientParIdDAO(id);
    }
    
    /**
     * Modifie les données d'un client existant.
     */
    @POST
    @Path("/edit/{id}")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(
        summary = "Modifier un client",
        description = "Met à jour les informations d'un client personne ou entreprise existant."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Client modifié avec succès",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides ou type de client incorrect",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public String modifierClient(
            @PathParam("id") @Parameter(description = "Identifiant du client", required = true) int id,
            @FormParam("email") @Parameter(description = "Adresse email du client") String email,
            @FormParam("adresse") @Parameter(description = "Adresse postale du client") String adressePostale,
            @FormParam("type") @Parameter(description = "Type de client : client ou entreprise") String type,
            @FormParam("nom") @Parameter(description = "Nom du client personne") String nom,
            @FormParam("prenom") @Parameter(description = "Prénom du client personne") String prenom,
            @FormParam("raisonSociale") @Parameter(description = "Raison sociale de l'entreprise") String raisonSociale            
    ) throws SQLException {

        if (type.equals("client")) {
            ClientDAO.modifierPersonneDAO(id, adressePostale, email, nom, prenom);
        } else {
            ClientDAO.modifierEntrepriseDAO(id, adressePostale, email, raisonSociale);
        }

        return "Client modifié avec succès";
    }


    /**
     * Crée un nouveau client (personne ou entreprise).
     */
    @POST
    @Path("/creer")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(
        summary = "Créer un nouveau client",
        description = "Ajoute un client personne ou entreprise dans la base de données."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Nouveau client créé avec succès.",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Type de client invalide ou données manquantes",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public Response creerClient(
            @FormParam("type") @Parameter(description = "Type de client : personne ou entreprise", required = true) String type,
    		            @FormParam("adresse") @Parameter(description = "Adresse postale de la personne") String adresse,
            @FormParam("email") @Parameter(description = "Email de la personne") String email,
	            @FormParam("raisonSociale") @Parameter(description = "Raison sociale de l'entreprise") String raisonSociale,
            @FormParam("nom") @Parameter(description = "Nom de la personne") String nom,
            @FormParam("prenom") @Parameter(description = "Prénom de la personne") String prenom,
            @FormParam("emailEntreprise") @Parameter(description = "Email de l'entreprise") String emailEntreprise,
            @FormParam("adresseEntreprise") @Parameter(description = "Adresse de l'entreprise") String adresseEntreprise) {
        //si ce'st une personne, raisonSociale sera null, sinon nom et prenom seront null
        try {
            
            if(type.equals("personne")){//cest une personne
  
                ClientDAO.creerPersonneDAO(adresse, email, nom, prenom);
            } 
            else if(type.equals("entreprise")){//c'est une entreprise
                
                ClientDAO.creerEntrepriseDAO(adresseEntreprise, emailEntreprise, raisonSociale);
            }
            else {
            	return Response.serverError().entity("Type de client invalide.").build();
            }

               
            return Response.ok("Nouveau client créé avec succès.").build();
           
            
        }
        //si ca arrive c'est surement un probleme bdd
        catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur serveur : " + e.getMessage())
                    .build();
        }
    }
    
    /**
     * Supprime un client existant à partir de son identifiant.
     */
    @DELETE
    @Operation(
        summary = "Supprimer un client",
        description = "Supprime un client existant à partir de son identifiant fourni en paramètre de requête."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Client supprimé avec succès",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Paramètre id manquant ou invalide",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Client non trouvé",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public Response supprimerClient(
            @QueryParam("id") @Parameter(description = "Identifiant du client à supprimer", required = true) int id) {
		System.out.println("Tentative de suppression détectée");		
		
		ClientDAO.supprimerClientDAO(id);

		return Response.ok("Client supprimé avec succès").build();
	}
}