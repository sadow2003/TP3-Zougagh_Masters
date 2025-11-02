package ma.emsi.zougagh.tp3zougagh.resources;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/guide")
public class GuideTouristiquResource {

    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces(MediaType.APPLICATION_JSON) // Important pour le retour JSON
    public String[] getInfosTouristiques(@PathParam("ville_ou_pays") String lieu) {
        return new String[]{lieu};
    }
}