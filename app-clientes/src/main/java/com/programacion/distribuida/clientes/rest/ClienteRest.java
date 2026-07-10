package com.programacion.distribuida.clientes.rest;

import com.programacion.distribuida.clientes.clients.PrestamoRestClient;
import com.programacion.distribuida.clientes.dto.ClienteReporteDto;
import com.programacion.distribuida.clientes.dto.PrestamosResponseDto;
import com.programacion.distribuida.clientes.repo.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Transactional
@ApplicationScoped
public class ClienteRest {

    final ClienteRepository clienteRepository;
    final PrestamoRestClient prestamoRestClient;

    @Inject
    public ClienteRest(ClienteRepository clienteRepository, @RestClient PrestamoRestClient prestamoRestClient) {
        this.clienteRepository = clienteRepository;
        this.prestamoRestClient = prestamoRestClient;
    }

    @GET
    @Path("/cedula/{cedula}/prestamos")
    public Response getReporteClienteCompleto(@PathParam("cedula") String cedula) {
        return clienteRepository.findByCedula(cedula)
                .map(cliente -> {
                    // Consulta distribuida mediante Stork y Consul [cite: 39]
                    PrestamosResponseDto prestamosData = prestamoRestClient.getPrestamosByCliente(cliente.getId());

                    // Construimos la respuesta unificada solicitada en el examen
                    ClienteReporteDto reporte = ClienteReporteDto.builder()
                            .id(cliente.getId())
                            .cedula(cliente.getCedula())
                            .email(cliente.getEmail())
                            .montoTotalAcumulado(prestamosData.getMontoTotalPrestamos())
                            .detallePrestamos(prestamosData.getPrestamos())
                            .build();

                    return Response.ok(reporte).build();
                })
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @GET
    @Path("/ping")
    @Produces(MediaType.TEXT_PLAIN)
    public String ping() {
        return "pong";
    }
}