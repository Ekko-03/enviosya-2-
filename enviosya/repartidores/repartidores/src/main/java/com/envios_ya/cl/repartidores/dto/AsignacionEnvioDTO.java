package com.envios_ya.cl.repartidores.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AsignacionEnvioDTO {

    @NotNull(message = "El ID del repartidor es obligatorio")
    private Integer idRepartidor;

    @NotNull(message = "El ID del envío a transportar es obligatorio")
    private Integer idEnvio;
}