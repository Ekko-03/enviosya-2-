package com.envios_ya.cl.envios.dto.external;

import lombok.Data;

@Data
public class PaqueteResponseDTO {
    private Integer id;
    private String codigoSeguimiento;
    private String contenido;
    private Double peso;
}