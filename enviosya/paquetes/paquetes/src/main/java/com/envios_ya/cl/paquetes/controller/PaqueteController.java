package com.envios_ya.cl.paquetes.controller;

import com.envios_ya.cl.paquetes.dto.PaqueteDTO;
import com.envios_ya.cl.paquetes.model.Paquete;
import com.envios_ya.cl.paquetes.service.PaqueteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/paquetes")
public class PaqueteController {

    @Autowired
    private PaqueteService paqueteService;

    @GetMapping
    public ResponseEntity<List<Paquete>> listar() {
        List<Paquete> paquetes = paqueteService.findAll();
        if (paquetes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(paquetes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paquete> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(paqueteService.findById(id));
    }

    @GetMapping("/seguimiento/{codigo}")
    public ResponseEntity<Paquete> obtenerPorCodigo(@PathVariable String codigo) {
        return ResponseEntity.ok(paqueteService.findByCodigo(codigo));
    }

    @PostMapping
    public ResponseEntity<Paquete> crearPaquete(@Valid @RequestBody PaqueteDTO dto) {
        Paquete nuevoPaquete = new Paquete();
        nuevoPaquete.setPeso(dto.getPeso());
        nuevoPaquete.setDimensiones(dto.getDimensiones());
        nuevoPaquete.setContenido(dto.getContenido());
        nuevoPaquete.setValorDeclarado(dto.getValorDeclarado());
        nuevoPaquete.setTipoEmbalaje(dto.getTipoEmbalaje());

        Paquete paqueteGuardado = paqueteService.save(nuevoPaquete);
        return new ResponseEntity<>(paqueteGuardado, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPaquete(@PathVariable Integer id) {
        paqueteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}