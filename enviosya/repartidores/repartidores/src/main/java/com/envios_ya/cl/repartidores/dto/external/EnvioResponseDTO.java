package com.envios_ya.cl.repartidores.dto.external;

import lombok.Data;
import java.util.Date;

@Data
public class EnvioResponseDTO {
    private Integer idEnvio;
    private String estado;
    private String direccionOrigen;
    private String direccionDestino;
    private Date fechaEnvio;
}