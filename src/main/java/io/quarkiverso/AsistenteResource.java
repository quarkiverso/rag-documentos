package io.quarkiverso;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

/**
 * Endpoint REST para interactuar con el asistente RAG.
 */
@Path("/asistente")
public class AsistenteResource {

    @Inject
    AsistenteDocumentos asistente;

    @GET
    public String preguntar(@QueryParam("pregunta") String pregunta) {
        return asistente.responder(pregunta);
    }
}

