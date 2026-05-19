package com.envios_ya.cl.repartidores.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RepartidorDTO {

    @NotBlank(message = "El RUN es obligatorio")
    @Size(max = 13, message = "El RUN no debe exceder los 13 caracteres")
    private String run;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    private String apellido;

    @NotBlank(message = "El tipo de licencia es obligatorio (Ej: Clase B, Clase A4)")
    private String tipoLicencia;

    @NotNull(message = "El número de teléfono es obligatorio")
    private Integer telefono;
}