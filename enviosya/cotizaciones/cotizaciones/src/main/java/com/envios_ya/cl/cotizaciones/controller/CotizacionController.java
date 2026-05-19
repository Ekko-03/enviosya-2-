package com.envios_ya.cl.cotizaciones.controller;

import com.envios_ya.cl.cotizaciones.dto.CotizacionExpressDTO;
import com.envios_ya.cl.cotizaciones.dto.CotizacionPaqueteDTO;
import com.envios_ya.cl.cotizaciones.model.Cotizacion;
import com.envios_ya.cl.cotizaciones.service.CotizacionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cotizaciones")
public class CotizacionController {

    @Autowired
    private CotizacionService cotizacionService;

    @PostMapping("/express")
    public ResponseEntity<Cotizacion> cotizarExpress(@Valid @RequestBody CotizacionExpressDTO dto) {
        Cotizacion resultado = cotizacionService.calcularCotizacionExpress(dto);
        return new ResponseEntity<>(resultado, HttpStatus.CREATED);
    }

    @PostMapping("/paquete")
    public ResponseEntity<Cotizacion> cotizarPaquete(@Valid @RequestBody CotizacionPaqueteDTO dto) {
        Cotizacion resultado = cotizacionService.calcularCotizacionPaquete(dto);
        return new ResponseEntity<>(resultado, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cotizacion> obtenerCotizacion(@PathVariable Integer id) {
        return ResponseEntity.ok(cotizacionService.consultarPorId(id));
    }
}