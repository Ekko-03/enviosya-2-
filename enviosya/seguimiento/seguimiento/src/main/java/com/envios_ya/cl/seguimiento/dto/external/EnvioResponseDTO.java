package com.envios_ya.cl.seguimiento.dto.external;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EnvioResponseDTO {
    private Integer idEnvio;
    private String estado;
    private String direccionOrigen;
    private String direccionDestino;
    private LocalDateTime fechaEnvio;
}