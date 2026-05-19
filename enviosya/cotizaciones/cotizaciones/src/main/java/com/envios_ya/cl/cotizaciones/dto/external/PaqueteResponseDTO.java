package com.envios_ya.cl.cotizaciones.dto.external;

import lombok.Data;

@Data
public class PaqueteResponseDTO {
    private Integer id;
    private String codigoSeguimiento;
    private Double peso;
    private Integer valorDeclarado;
    private String contenido;
}