package com.envios_ya.cl.pagos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProcesarPagoDTO {

    @NotNull(message = "El ID de la cotización a pagar es obligatorio")
    private Integer idCotizacion;

    @NotBlank(message = "El método de pago es obligatorio (Ej: DEBITO, CREDITO)")
    private String metodoPago;
}