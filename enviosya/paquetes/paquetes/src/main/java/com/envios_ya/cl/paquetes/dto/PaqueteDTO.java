package com.envios_ya.cl.paquetes.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PaqueteDTO {

    @NotNull(message = "El peso es obligatorio")
    @Positive(message = "El peso debe ser mayor a 0")
    private Double peso;

    @NotBlank(message = "Las dimensiones son obligatorias (Ej: 10x20x30)")
    private String dimensiones;

    @NotBlank(message = "Debe declarar el contenido del paquete")
    private String contenido;

    @NotNull(message = "El valor declarado es obligatorio")
    @Min(value = 0, message = "El valor declarado no puede ser negativo")
    private Integer valorDeclarado;

    @NotBlank(message = "El tipo de embalaje es obligatorio (Ej: CAJA, SOBRE)")
    private String tipoEmbalaje;
}