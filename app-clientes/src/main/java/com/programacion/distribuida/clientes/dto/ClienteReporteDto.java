package com.programacion.distribuida.clientes.dto;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class ClienteReporteDto {
    private Integer id;
    private String cedula;
    private String email;
    private Double montoTotalAcumulado;
    private List<PrestamoDto> detallePrestamos;
}