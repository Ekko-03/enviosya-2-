package com.envios_ya.cl.cotizaciones.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CotizacionExpressDTO {

    @NotNull(message = "El peso es obligatorio")
    @Positive(message = "El peso debe ser mayor a 0")
    private Double peso;

    @NotNull(message = "La distancia en kilómetros es obligatoria")
    @Positive(message = "La distancia debe ser mayor a 0")
    private Integer distanciaKm;

    @NotNull(message = "El valor declarado es obligatorio")
    @Min(value = 0, message = "El valor declarado no puede ser negativo")
    private Integer valorDeclarado;
}