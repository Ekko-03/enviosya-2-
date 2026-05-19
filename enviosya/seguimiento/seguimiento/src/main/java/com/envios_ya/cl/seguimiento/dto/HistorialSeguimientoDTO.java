package com.envios_ya.cl.seguimiento.dto;

import com.envios_ya.cl.seguimiento.model.Seguimiento;
import lombok.Data;
import java.util.List;

@Data
public class HistorialSeguimientoDTO {
    private Integer idEnvio;
    private String rutaOrigen;
    private String rutaDestino;
    private List<Seguimiento> etapas;
}