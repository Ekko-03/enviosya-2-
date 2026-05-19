package com.envios_ya.cl.pagos.dto.external;

import lombok.Data;

@Data
public class CotizacionResponseDTO {
    private Integer id;
    private Integer idPaquete;
    private Integer costoTotal;
}