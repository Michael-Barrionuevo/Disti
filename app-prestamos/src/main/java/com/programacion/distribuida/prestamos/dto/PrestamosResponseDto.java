package com.programacion.distribuida.prestamos.dto;

import com.programacion.distribuida.prestamos.db.Prestamo;
import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class PrestamosResponseDto {
    private Double montoTotalPrestamos;
    private List<Prestamo> prestamos;
}