package com.programacion.distribuida.prestamos.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.util.List;

@Entity
@Table(name = "prestamos")
@Getter
@Setter
@ToString(exclude = "pagos")
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "monto_total")
    private Double montoTotal;

    @Column(name = "tasa_interes")
    private Double tasaInteres;

    @Column(name = "cliente_id")
    private Integer clienteId;

    @OneToMany(mappedBy = "prestamo", fetch = FetchType.EAGER)
    private List<Pago> pagos;
}