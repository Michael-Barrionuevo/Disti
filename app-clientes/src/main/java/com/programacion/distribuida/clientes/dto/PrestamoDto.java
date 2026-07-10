package com.programacion.distribuida.clientes.dto;

import lombok.Data;
import java.util.List;

@Data
public class PrestamoDto {
    private Integer id;
    private Double montoTotal;
    private Double tasaInteres;
    private List<PagoDto> pagos;
}