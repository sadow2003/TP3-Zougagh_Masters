package ma.emsi.zougagh.tp3_zougagh_m;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import ma.emsi.zougagh.tp3_zougagh_m.Llm.GuideTouristique;

@Path("/guide")
public class GuideTouristiqueResource {

    @Inject // Injection de dépendance (CDI)
    GuideTouristique guideService;

    @GET
    @Path("lieu/{ville_ou_pays}/{nombre}")
    @Produces(MediaType.APPLICATION_JSON) // On produit du JSON
    public String getInfosTouristiques(@PathParam("ville_ou_pays") String lieu,@PathParam("nombre") int nombre) {

        // Appelle le LLM et retourne directement la chaîne JSON
        return guideService.obtenirInfos(lieu,nombre);
    }
}