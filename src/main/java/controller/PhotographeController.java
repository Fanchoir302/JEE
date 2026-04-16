package controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import entity.Photographe;
import DAO.PhotographeDAO;
import DAO.SpecialiteDAO;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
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

@Path("/photographes")
@Tag(name = "Gestion des Photographes", description = "API permettant de gérer le cycle de vie des photographes")
public class PhotographeController {
    
    /**
     * Récupère la liste complète des photographes.
     */
    @GET
    @Path("/lister")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Lister tous les photographes",
        description = "Retourne la liste de tous les photographes enregistrés dans la base de données."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des photographes récupérée avec succès",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON,
                array = @ArraySchema(schema = @Schema(implementation = Photographe.class))
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur (ex: problème de base de données)",
            content = @Content
        )
    })
    public ArrayList<Photographe> listerPhotographes() {
        return PhotographeDAO.listerPhotographeDAO();
    }
    
    @GET
    @Path("/listerActifs")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Lister les photographes actifs",
        description = "Retourne la liste des photographes actuellement actifs."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des photographes actifs récupérée avec succès",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON,
                array = @ArraySchema(schema = @Schema(implementation = Photographe.class))
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public ArrayList<Photographe> listerPhotographesActifs() {
        return PhotographeDAO.listerPhotographesActifsDAO();
    }
    
    @GET
    @Path("/getIds")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Lister les identifiants des photographes",
        description = "Retourne la liste des identifiants de tous les photographes disponibles."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des identifiants récupérée avec succès",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON,
                array = @ArraySchema(schema = @Schema(implementation = Integer.class))
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public ArrayList<Integer> getIds() {
        return PhotographeDAO.listerIdPhotographeDAO();
    }
    
    @POST
    @Path("/edit/{id}")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(
        summary = "Modifier un photographe",
        description = "Met à jour le nom, l'email et les spécialités d'un photographe existant."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Photographe modifié avec succès",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public String modifierPhotographe(
            @PathParam("id") @Parameter(description = "Identifiant du photographe", required = true) int id,
            @FormParam("nom") @Parameter(description = "Nom du photographe") String nom,
            @FormParam("email") @Parameter(description = "Email du photographe") String email,
            @FormParam("specialite") @Parameter(description = "Liste des spécialités du photographe") List<String> specialites
    ) throws SQLException {

        ArrayList<String> liste = new ArrayList<>(specialites);

        PhotographeDAO.modifierPhotographeDAO(id, nom, email, liste);

        return "Photographe modifié avec succès";
    }

    @POST
    @Path("/toggle/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(
        summary = "Activer/Désactiver un photographe",
        description = "Inverse le statut actif d'un photographe existant."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Statut du photographe modifié avec succès",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public String togglePhotographe(@PathParam("id") @Parameter(description = "Identifiant du photographe", required = true) int id) throws SQLException {
        PhotographeDAO.changerStatutPhotographeDAO(id);
        return "Statut du photographe modifié avec succès";
    }

    @GET
    @Path("/getSpecialites")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Lister toutes les spécialités",
        description = "Retourne la liste de toutes les spécialités de photographes disponibles."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des spécialités récupérée avec succès",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON,
                array = @ArraySchema(schema = @Schema(implementation = String.class))
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public ArrayList<String> getSpecialites() {
        return SpecialiteDAO.listerToutesSpecialites();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Obtenir un photographe par ID",
        description = "Retourne les informations d'un photographe en fonction de son identifiant."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Photographe récupéré avec succès",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON,
                schema = @Schema(implementation = Photographe.class)
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Photographe non trouvé",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public Photographe getPhotographeParId(@PathParam("id") @Parameter(description = "Identifiant du photographe", required = true) int id) throws SQLException {
        return PhotographeDAO.obtenirPhotographeParIdDAO(id);
    }

    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(
        summary = "Créer un photographe",
        description = "Ajoute un nouveau photographe avec ses spécialités et son statut actif."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Photographe créé avec succès",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public Response creerPhotographe(
            @FormParam("nom") @Parameter(description = "Nom du photographe", required = true) String nom,
            @FormParam("email") @Parameter(description = "Email du photographe", required = true) String email,
            @FormParam("specialite") @Parameter(description = "Liste des spécialités du photographe") List<String> specialites,
            @FormParam("statut") @Parameter(description = "Statut actif du photographe") boolean estActif
    ) {
		ArrayList<String> liste = new ArrayList<>(specialites);
    	
    	PhotographeDAO.creerPhotographeDAO(nom, email, liste, estActif);
    	
    	return Response.ok("Photographe crée avec succès").build();
    }
    
    @DELETE
    @Operation(
        summary = "Supprimer un photographe",
        description = "Supprime un photographe existant en utilisant l'identifiant fourni en paramètre de requête."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Photographe supprimé avec succès",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Paramètre id manquant ou invalide",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Photographe non trouvé",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public Response supprimerPhotographe(
			@QueryParam("id") int id) {
		System.out.println("Tentative de suppression détectée");		
		
		PhotographeDAO.supprimerPhotographeDAO(id);

		return Response.ok("Photographe supprimé avec succès").build();
	}

    @GET
    @Path("/statistiques_nb_seances")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Top 5 photographes par nombre de séances",
        description = "Retourne le top 5 des photographes classés par nombre de séances réalisées."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Statistiques récupérées avec succès",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public ArrayList<Object[]> getTop5PhotographesParNombreSeances() {
        return PhotographeDAO.top5PhotographeParNombreSeances();
    }

    @GET
    @Path("/statistiques_duree_cumulee")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Top 5 photographes par durée cumulée",
        description = "Retourne le top 5 des photographes classés par la durée cumulée de leurs séances."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Statistiques récupérées avec succès",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Erreur interne du serveur",
            content = @Content
        )
    })
    public ArrayList<Object[]> getTop5PhotographesParDureeCumuleeSeances() {
        return PhotographeDAO.top5PhotographesParDureeCumuleeSeances();
    }
}
