package com.programacion.distribuida.prestamos.repo;

import com.programacion.distribuida.prestamos.db.Prestamo;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class PrestamoRepository implements PanacheRepository<Prestamo> {

    public List<Prestamo> findByCliente(Integer clienteId) {
        return list("clienteId", clienteId);
    }
}