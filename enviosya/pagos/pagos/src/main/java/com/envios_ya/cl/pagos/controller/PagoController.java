package com.envios_ya.cl.pagos.controller;

import com.envios_ya.cl.pagos.dto.ProcesarPagoDTO;
import com.envios_ya.cl.pagos.model.Pago;
import com.envios_ya.cl.pagos.service.PagoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @PostMapping("/procesar")
    public ResponseEntity<Pago> procesarPago(@Valid @RequestBody ProcesarPagoDTO dto) {
        Pago pagoRealizado = pagoService.procesarTransaccion(dto);
        return new ResponseEntity<>(pagoRealizado, HttpStatus.CREATED);
    }

    @GetMapping("/comprobante/{folio}")
    public ResponseEntity<Pago> verComprobante(@PathVariable String folio) {
        return ResponseEntity.ok(pagoService.buscarPorFolio(folio));
    }
}