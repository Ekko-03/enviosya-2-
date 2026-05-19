package com.envios_ya.cl.repartidores.controller;

import com.envios_ya.cl.repartidores.dto.AsignacionEnvioDTO;
import com.envios_ya.cl.repartidores.dto.RepartidorDTO;
import com.envios_ya.cl.repartidores.model.Repartidor;
import com.envios_ya.cl.repartidores.service.RepartidorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/repartidores")
public class RepartidorController {

    @Autowired
    private RepartidorService repartidorService;

    @GetMapping
    public ResponseEntity<List<Repartidor>> listarTodos() {
        List<Repartidor> repartidores = repartidorService.obtenerTodos();
        if(repartidores.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(repartidores);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Repartidor>> listarPorEstado(@PathVariable String estado) {
        return ResponseEntity.ok(repartidorService.obtenerPorEstado(estado.toUpperCase()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Repartidor> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(repartidorService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<Repartidor> crearRepartidor(@Valid @RequestBody RepartidorDTO dto) {
        Repartidor nuevo = new Repartidor();
        nuevo.setRun(dto.getRun());
        nuevo.setNombre(dto.getNombre());
        nuevo.setApellido(dto.getApellido());
        nuevo.setTipoLicencia(dto.getTipoLicencia());
        nuevo.setTelefono(dto.getTelefono());

        return new ResponseEntity<>(repartidorService.registrarRepartidor(nuevo), HttpStatus.CREATED);
    }

    @PostMapping("/asignar-ruta")
    public ResponseEntity<Repartidor> asignarRuta(@Valid @RequestBody AsignacionEnvioDTO dto) {
        return ResponseEntity.ok(repartidorService.asignarRutaEntrega(dto));
    }

    @PutMapping("/{id}/finalizar-ruta")
    public ResponseEntity<Repartidor> finalizarRuta(@PathVariable Integer id) {
        return ResponseEntity.ok(repartidorService.finalizarRutaEntrega(id));
    }
}