package com.envios_ya.cl.pagos.service;

import com.envios_ya.cl.pagos.client.CotizacionClient;
import com.envios_ya.cl.pagos.dto.ProcesarPagoDTO;
import com.envios_ya.cl.pagos.dto.external.CotizacionResponseDTO;
import com.envios_ya.cl.pagos.model.Pago;
import com.envios_ya.cl.pagos.repository.PagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Transactional
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    @Autowired
    private CotizacionClient cotizacionClient;

    public Pago procesarTransaccion(ProcesarPagoDTO dto) {

        if (pagoRepository.existsByIdCotizacionAndEstado(dto.getIdCotizacion(), "APROBADO")) {
            throw new RuntimeException("Transacción duplicada: Esta cotización ya se encuentra pagada.");
        }

        CotizacionResponseDTO cotizacionRemota;
        try {
            cotizacionRemota = cotizacionClient.obtenerCotizacionPorId(dto.getIdCotizacion());
        } catch (Exception e) {
            throw new RuntimeException("Error de Integración: La cotización indicada no existe en el sistema financiero.");
        }

        Pago nuevoPago = new Pago();
        nuevoPago.setFolioTransaccion("TX-" + UUID.randomUUID().toString().substring(0, 10).toUpperCase());
        nuevoPago.setIdCotizacion(dto.getIdCotizacion());

        nuevoPago.setMontoCobrado(cotizacionRemota.getCostoTotal());

        nuevoPago.setMetodoPago(dto.getMetodoPago().toUpperCase());
        nuevoPago.setEstado("APROBADO");
        nuevoPago.setFechaTransaccion(LocalDateTime.now());

        return pagoRepository.save(nuevoPago);
    }

    public Pago buscarPorFolio(String folio) {
        return pagoRepository.findByFolioTransaccion(folio)
                .orElseThrow(() -> new RuntimeException("No existe un pago con el folio: " + folio));
    }
}