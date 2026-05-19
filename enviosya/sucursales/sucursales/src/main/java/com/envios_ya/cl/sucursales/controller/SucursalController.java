package com.envios_ya.cl.sucursales.controller;

import com.envios_ya.cl.sucursales.dto.IngresoBodegaDTO;
import com.envios_ya.cl.sucursales.dto.SucursalDTO;
import com.envios_ya.cl.sucursales.model.Inventario;
import com.envios_ya.cl.sucursales.model.Sucursal;
import com.envios_ya.cl.sucursales.service.SucursalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sucursales")
public class SucursalController {

    @Autowired
    private SucursalService sucursalService;

    @GetMapping
    public ResponseEntity<List<Sucursal>> listarSucursales() {
        return ResponseEntity.ok(sucursalService.obtenerTodas());
    }

    @PostMapping
    public ResponseEntity<Sucursal> registrarSucursal(@Valid @RequestBody SucursalDTO dto) {
        Sucursal nueva = new Sucursal();
        nueva.setCodigoSucursal(dto.getCodigoSucursal());
        nueva.setNombre(dto.getNombre());
        nueva.setDireccion(dto.getDireccion());
        nueva.setCapacidadMaxima(dto.getCapacidadMaxima());
        nueva.setTipo(dto.getTipo().toUpperCase());

        return new ResponseEntity<>(sucursalService.crearSucursal(nueva), HttpStatus.CREATED);
    }

    @PostMapping("/inventario/ingreso")
    public ResponseEntity<Inventario> ingresarPaquete(@Valid @RequestBody IngresoBodegaDTO dto) {
        return ResponseEntity.ok(sucursalService.ingresarEnvioABodega(dto));
    }

    @DeleteMapping("/inventario/salida/{idEnvio}")
    public ResponseEntity<Void> salidaPaquete(@PathVariable Integer idEnvio) {
        sucursalService.darSalidaBodega(idEnvio);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/inventario")
    public ResponseEntity<List<Inventario>> verInventario(@PathVariable Integer id) {
        return ResponseEntity.ok(sucursalService.verInventarioSucursal(id));
    }
}