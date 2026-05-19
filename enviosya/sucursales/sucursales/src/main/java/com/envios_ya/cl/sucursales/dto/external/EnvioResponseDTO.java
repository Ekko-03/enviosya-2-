package com.envios_ya.cl.sucursales.dto.external;

import lombok.Data;

@Data
public class EnvioResponseDTO {
    private Integer idEnvio;
    private String estado;
    private String direccionOrigen;
    private String direccionDestino;
}