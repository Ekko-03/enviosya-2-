package com.envios_ya.cl.envios.dto.external;

import lombok.Data;

@Data
public class UsuarioResponseDTO {
    private Integer id;
    private String run;
    private String nombre;
    private String apellido;
    private String correo;
}