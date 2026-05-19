package com.envios_ya.cl.vehiculos.dto.external;

import lombok.Data;

@Data
public class RepartidorResponseDTO {
    private Integer id;
    private String run;
    private String nombre;
    private String apellido;
    private String tipoLicencia;
    private String estado;
}