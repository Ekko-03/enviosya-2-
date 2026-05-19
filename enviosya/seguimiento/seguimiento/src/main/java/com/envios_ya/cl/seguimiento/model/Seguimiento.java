package com.envios_ya.cl.seguimiento.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name="Seguimiento")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Seguimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Integer idEnvio;

    @Column(nullable = false)
    private String estado; 

    @Column(nullable = false)
    private String ubicacionActual;

    @Column(nullable = true)
    private String comentario;

    @Column(nullable = false)
    private LocalDateTime fechaRegistro;
}