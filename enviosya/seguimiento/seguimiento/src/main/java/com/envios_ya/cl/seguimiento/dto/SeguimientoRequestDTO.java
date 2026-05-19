package com.envios_ya.cl.seguimiento.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SeguimientoRequestDTO {

    @NotNull(message = "El ID del envío es obligatorio")
    private Integer idEnvio;

    @NotBlank(message = "El estado es obligatorio (ej: EN_TRANSITO)")
    private String estado;

    @NotBlank(message = "La ubicación actual es obligatoria")
    private String ubicacionActual;

    private String comentario;
}