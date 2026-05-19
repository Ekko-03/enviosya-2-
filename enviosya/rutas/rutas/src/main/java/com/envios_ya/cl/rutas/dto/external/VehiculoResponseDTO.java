package com.envios_ya.cl.rutas.dto.external;

import lombok.Data;

@Data
public class VehiculoResponseDTO {
    private Integer id;
    private String patente;
    private String marca;
    private String modelo;
    private String tipo;
    private Integer capacidadKilos;
    private String estado;
}