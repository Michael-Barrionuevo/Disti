package com.programacion.distribuida.clientes.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PagoDto {
    private Integer id;
    private LocalDate fechaPago;
    private Double montoPago;
}