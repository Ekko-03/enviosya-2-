package com.envios_ya.cl.cotizaciones.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CotizacionPaqueteDTO {

    @NotNull(message = "El ID del paquete es obligatorio")
    private Integer idPaquete;

    @NotNull(message = "La distancia en kilómetros es obligatoria")
    @Positive(message = "La distancia debe ser mayor a 0")
    private Integer distanciaKm;
}