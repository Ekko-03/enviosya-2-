package com.envios_ya.cl.vehiculos.controller;

import com.envios_ya.cl.vehiculos.dto.AsignarVehiculoDTO;
import com.envios_ya.cl.vehiculos.dto.VehiculoDTO;
import com.envios_ya.cl.vehiculos.model.Vehiculo;
import com.envios_ya.cl.vehiculos.service.VehiculoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehiculos")
public class VehiculoController {

    @Autowired
    private VehiculoService vehiculoService;

    @GetMapping
    public ResponseEntity<List<Vehiculo>> listarFlota() {
        List<Vehiculo> flota = vehiculoService.obtenerTodos();
        if(flota.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(flota);
    }

    @PostMapping
    public ResponseEntity<Vehiculo> registrarVehiculo(@Valid @RequestBody VehiculoDTO dto) {
        Vehiculo nuevo = new Vehiculo();
        nuevo.setPatente(dto.getPatente());
        nuevo.setMarca(dto.getMarca());
        nuevo.setModelo(dto.getModelo());
        nuevo.setTipo(dto.getTipo().toUpperCase());
        nuevo.setCapacidadKilos(dto.getCapacidadKilos());

        return new ResponseEntity<>(vehiculoService.registrarVehiculo(nuevo), HttpStatus.CREATED);
    }

    @PostMapping("/asignar")
    public ResponseEntity<Vehiculo> asignarVehiculo(@Valid @RequestBody AsignarVehiculoDTO dto) {
        return ResponseEntity.ok(vehiculoService.asignarConductor(dto));
    }

    @PutMapping("/{id}/liberar")
    public ResponseEntity<Vehiculo> liberarVehiculo(@PathVariable Integer id) {
        return ResponseEntity.ok(vehiculoService.liberarVehiculo(id));
    }
}