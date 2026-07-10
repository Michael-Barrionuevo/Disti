package com.programacion.distribuida.clientes.dto;

import lombok.Data;
import java.util.List;

@Data
public class PrestamosResponseDto {
    private Double montoTotalPrestamos;
    private List<PrestamoDto> prestamos;
}