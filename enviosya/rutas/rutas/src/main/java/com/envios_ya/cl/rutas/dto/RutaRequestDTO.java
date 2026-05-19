package com.envios_ya.cl.rutas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RutaRequestDTO {

    @NotBlank(message = "El nombre identificador de la ruta es obligatorio")
    private String nombreRuta;

    @NotBlank(message = "La zona geográfica es obligatoria")
    private String zona;

    @NotNull(message = "El ID del vehículo asignado es obligatorio")
    private Integer idVehiculo;

    @NotNull(message = "El ID del envío agrupado en esta ruta es obligatorio")
    private Integer idEnvio;
}