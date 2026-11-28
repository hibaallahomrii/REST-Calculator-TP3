package tn.fss.Service;

import tn.fss.Modele.Operation;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import tn.fss.Metier.Calculatrice;

import java.util.Map;

@Path("/calcul")
@Produces(MediaType.APPLICATION_JSON)
public class CalculRest {

    private final Calculatrice calculatrice = new Calculatrice();

    @GET
    @Path("/addition")
    public Response addition(@QueryParam("a") Double a, @QueryParam("b") Double b) {
        if (a == null || b == null) {
            return parametresManquants();
        }
        return ok(new Operation("addition", a, b, calculatrice.addition(a, b)));
    }

    @GET
    @Path("/soustraction")
    public Response soustraction(@QueryParam("a") Double a, @QueryParam("b") Double b) {
        if (a == null || b == null) {
            return parametresManquants();
        }
        return ok(new Operation("soustraction", a, b, calculatrice.soustraction(a, b)));
    }

    @GET
    @Path("/multiplication")
    public Response multiplication(@QueryParam("a") Double a, @QueryParam("b") Double b) {
        if (a == null || b == null) {
            return parametresManquants();
        }
        return ok(new Operation("multiplication", a, b, calculatrice.multiplication(a, b)));
    }

    @GET
    @Path("/division")
    public Response division(@QueryParam("a") Double a, @QueryParam("b") Double b) {
        if (a == null || b == null) {
            return parametresManquants();
        }
        try {
            return ok(new Operation("division", a, b, calculatrice.division(a, b)));
        } catch (IllegalArgumentException e) {
            return erreur(e.getMessage());
        }
    }

    private Response ok(Operation op) {
        return Response.ok(op).build();
    }

    private Response parametresManquants() {
        return erreur("Les paramètres a et b sont obligatoires");
    }

    private Response erreur(String message) {
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(Map.of("erreur", message))
                .build();
    }
}