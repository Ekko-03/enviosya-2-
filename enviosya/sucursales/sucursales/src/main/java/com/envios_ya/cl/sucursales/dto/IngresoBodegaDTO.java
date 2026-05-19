package com.envios_ya.cl.sucursales.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class IngresoBodegaDTO {

    @NotNull(message = "El ID de la sucursal es obligatorio")
    private Integer idSucursal;

    @NotNull(message = "El ID del envío es obligatorio")
    private Integer idEnvio;
}