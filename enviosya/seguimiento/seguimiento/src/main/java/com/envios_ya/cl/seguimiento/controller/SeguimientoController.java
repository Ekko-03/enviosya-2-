package com.envios_ya.cl.seguimiento.controller;

import com.envios_ya.cl.seguimiento.dto.HistorialSeguimientoDTO;
import com.envios_ya.cl.seguimiento.dto.SeguimientoRequestDTO;
import com.envios_ya.cl.seguimiento.model.Seguimiento;
import com.envios_ya.cl.seguimiento.service.SeguimientoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/seguimientos")
public class SeguimientoController {

    @Autowired
    private SeguimientoService seguimientoService;


    @PostMapping
    public ResponseEntity<Seguimiento> actualizarEstado(@Valid @RequestBody SeguimientoRequestDTO dto) {
        Seguimiento guardado = seguimientoService.registrarEstado(dto);
        return new ResponseEntity<>(guardado, HttpStatus.CREATED);
    }

    @GetMapping("/envio/{idEnvio}")
    public ResponseEntity<HistorialSeguimientoDTO> verHistorialCompleto(@PathVariable Integer idEnvio) {
        HistorialSeguimientoDTO historial = seguimientoService.obtenerHistorialCompleto(idEnvio);
        return ResponseEntity.ok(historial);
    }
}