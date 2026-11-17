package ma.aymen.tp3.resource;
import jakarta.inject.Inject;
import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.aymen.tp3.llm.GuideClient;

/** Endpoints REST produisant le guide touristique JSON. */
@Path("/guide")
@RequestScoped
public class GuideTouristiqueResource {
    @Inject GuideClient guide;

    /** Retourne un guide JSON pour une ville ou un pays, avec deux lieux par défaut. */
    @GET @Path("lieu/{ville_ou_pays}") @Produces(MediaType.APPLICATION_JSON)
    public Response endroitsDeVisite(@PathParam("ville_ou_pays") String place,
                                     @QueryParam("nb") @DefaultValue("2") int count) {
        if(place==null||place.isBlank()||count<1||count>10)
            return Response.status(Response.Status.BAD_REQUEST).type(MediaType.TEXT_PLAIN)
                    .entity("Le lieu est requis et nb doit être compris entre 1 et 10.").build();
        return Response.ok(guide.places(place,count),MediaType.APPLICATION_JSON).build();
    }
}
