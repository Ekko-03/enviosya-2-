package com.envios_ya.cl.repartidores.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Repartidor")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Repartidor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false, length = 13)
    private String run;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellido;

    @Column(nullable = false)
    private String tipoLicencia;

    @Column(nullable = false)
    private String estado;

    @Column(nullable = false)
    private Integer telefono;

    private Integer idEnvioActual;
}