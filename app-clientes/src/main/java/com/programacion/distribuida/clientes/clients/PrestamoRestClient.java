package com.programacion.distribuida.clientes.clients;

import com.programacion.distribuida.clientes.dto.PrestamosResponseDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import java.util.Collections;

@Path("/prestamos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://prestamos-api")
public interface PrestamoRestClient {

    @GET
    @Path("/cliente/{clienteId}")
    @Retry(maxRetries = 2, delay = 1000)
    @Fallback(fallbackMethod = "getPrestamosFallback")
    PrestamosResponseDto getPrestamosByCliente(@PathParam("clienteId") Integer clienteId);

    // Método por defecto si el microservicio app-prestamos falla o está caído
    default PrestamosResponseDto getPrestamosFallback(Integer clienteId) {
        PrestamosResponseDto fallback = new PrestamosResponseDto();
        fallback.setMontoTotalPrestamos(0.0);
        fallback.setPrestamos(Collections.emptyList());
        return fallback;
    }
}