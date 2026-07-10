package com.programacion.distribuida.prestamos.db;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDate;

@Entity
@Table(name = "pagos")
@Getter
@Setter
@ToString
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "fecha_pago")
    private LocalDate fechaPago;

    @Column(name = "monto_pago")
    private Double montoPago;

    @ManyToOne
    @JoinColumn(name = "prestamo_id")
    @JsonIgnore // Evita que Jackson se cicle al renderizar la relación bidireccional
    private Prestamo prestamo;
}