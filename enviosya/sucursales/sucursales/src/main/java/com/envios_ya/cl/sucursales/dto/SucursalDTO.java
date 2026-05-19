package com.envios_ya.cl.sucursales.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class SucursalDTO {

    @NotBlank(message = "El código es obligatorio")
    private String codigoSucursal;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "La dirección es obligatoria")
    private String direccion;

    @NotNull(message = "La capacidad máxima es obligatoria")
    @Positive(message = "La capacidad debe ser mayor a 0")
    private Integer capacidadMaxima;

    @NotBlank(message = "El tipo es obligatorio (COMERCIAL o BODEGA_CENTRAL)")
    private String tipo;
}