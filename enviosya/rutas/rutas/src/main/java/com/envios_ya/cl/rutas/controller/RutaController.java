package com.envios_ya.cl.rutas.controller;

import com.envios_ya.cl.rutas.dto.RutaRequestDTO;
import com.envios_ya.cl.rutas.model.Ruta;
import com.envios_ya.cl.rutas.service.RutaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rutas")
public class RutaController {

    @Autowired
    private RutaService rutaService;

    @GetMapping
    public ResponseEntity<List<Ruta>> listarRutas() {
        List<Ruta> rutas = rutaService.obtenerTodas();
        if(rutas.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(rutas);
    }

    @GetMapping("/zona/{zona}")
    public ResponseEntity<List<Ruta>> listarActivasPorZona(@PathVariable String zona) {
        return ResponseEntity.ok(rutaService.obtenerActivasPorZona(zona));
    }

    @PostMapping
    public ResponseEntity<Ruta> crearRuta(@Valid @RequestBody RutaRequestDTO dto) {
        Ruta guardada = rutaService.planificarRuta(dto);
        return new ResponseEntity<>(guardada, HttpStatus.CREATED);
    }

    @PutMapping("/{id}/iniciar")
    public ResponseEntity<Ruta> iniciarRuta(@PathVariable Integer id) {
        return ResponseEntity.ok(rutaService.iniciarDespachoRuta(id));
    }

    @PutMapping("/{id}/completar")
    public ResponseEntity<Ruta> completarRuta(@PathVariable Integer id) {
        return ResponseEntity.ok(rutaService.completarRuta(id));
    }
}