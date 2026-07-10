package com.programacion.distribuida.prestamos.rest;

import com.programacion.distribuida.prestamos.dto.PrestamosResponseDto;
import com.programacion.distribuida.prestamos.repo.PrestamoRepository;
import com.programacion.distribuida.prestamos.db.Prestamo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/prestamos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Transactional
@ApplicationScoped
public class PrestamoRest {

    final PrestamoRepository prestamoRepository;

    @Inject
    public PrestamoRest(PrestamoRepository prestamoRepository) {
        this.prestamoRepository = prestamoRepository;
    }

    @GET
    @Path("/cliente/{clienteId}")
    public Response getPrestamosByCliente(@PathParam("clienteId") Integer clienteId) {
        List<Prestamo> listaPrestamos = prestamoRepository.findByCliente(clienteId);

        // Sumamos de manera funcional los montos totales de los préstamos encontrados
        Double sumaTotal = listaPrestamos.stream()
                .mapToDouble(Prestamo::getMontoTotal)
                .sum();

        PrestamosResponseDto respuesta = PrestamosResponseDto.builder()
                .montoTotalPrestamos(sumaTotal)
                .prestamos(listaPrestamos)
                .build();

        return Response.ok(respuesta).build();
    }

    @GET
    @Path("/ping")
    @Produces(MediaType.TEXT_PLAIN)
    public String ping() {
        return "pong";
    }
}