package com.envios_ya.cl.envios.controller;

import com.envios_ya.cl.envios.dto.EnvioRequestDTO;
import com.envios_ya.cl.envios.dto.EnvioResponseDTO;
import com.envios_ya.cl.envios.service.EnvioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/envios")
public class EnvioController {

    @Autowired
    private EnvioService envioService;

    @PostMapping
    public ResponseEntity<EnvioResponseDTO> registrarEnvio(@Valid @RequestBody EnvioRequestDTO dto) {
        EnvioResponseDTO respuesta = envioService.crearEnvio(dto);
        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnvioResponseDTO> obtenerEnvio(@PathVariable Integer id) {
        return ResponseEntity.ok(envioService.obtenerDetalleEnvio(id));
    }
}