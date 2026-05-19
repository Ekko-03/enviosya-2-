package com.envios_ya.cl.vehiculos.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AsignarVehiculoDTO {

    @NotNull(message = "El ID del vehículo es obligatorio")
    private Integer idVehiculo;

    @NotNull(message = "El ID del repartidor es obligatorio")
    private Integer idRepartidor;
}