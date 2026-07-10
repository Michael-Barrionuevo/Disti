package com.programacion.distribuida.clientes.repo;

import com.programacion.distribuida.clientes.db.Cliente;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.Optional;

@ApplicationScoped
public class ClienteRepository implements PanacheRepository<Cliente> {

    public Optional<Cliente> findByCedula(String cedula) {
        return find("cedula", cedula).firstResultOptional();
    }
}