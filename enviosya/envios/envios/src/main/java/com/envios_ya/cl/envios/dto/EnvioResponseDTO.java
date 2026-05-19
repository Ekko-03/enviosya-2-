package com.envios_ya.cl.envios.dto;

import lombok.Data;
import java.time.LocalDateTime;


@Data
public class EnvioResponseDTO {
    private Integer idEnvio;
    private String estado;
    private String direccionOrigen;
    private String direccionDestino;
    private LocalDateTime fechaEnvio;
    private String clienteNombre;
    private String clienteRut;
    private String paqueteCodigoSeguimiento;
    private String paqueteContenido;
}