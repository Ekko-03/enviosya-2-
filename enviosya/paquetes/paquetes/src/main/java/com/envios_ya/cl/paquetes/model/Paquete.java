package com.envios_ya.cl.paquetes.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Paquete")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Paquete {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false, length = 50)
    private String codigoSeguimiento; // PKG-123456789

    @Column(nullable = false)
    private Double peso;

    @Column(nullable = false)
    private String dimensiones; // "10x20x30"

    @Column(nullable = false)
    private String contenido;

    @Column(nullable = false)
    private Integer valorDeclarado; 

    @Column(nullable = false)
    private String tipoEmbalaje; 
}