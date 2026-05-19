package com.envios_ya.cl.cotizaciones.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name="Cotizacion")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cotizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer idPaquete;

    @Column(nullable = false)
    private Double peso;

    @Column(nullable = false)
    private Integer distanciaKm;

    @Column(nullable = false)
    private Integer valorDeclarado;

    @Column(nullable = false)
    private Integer costoBase;

    @Column(nullable = false)
    private Integer costoPorPeso;

    @Column(nullable = false)
    private Integer costoPorDistancia;

    @Column(nullable = false)
    private Integer costoSeguro;

    @Column(nullable = false)
    private Integer costoTotal;

    @Column(nullable = false)
    private LocalDateTime fechaCotizacion;
}