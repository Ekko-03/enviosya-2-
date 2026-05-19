package com.envios_ya.cl.cotizaciones.service;

import com.envios_ya.cl.cotizaciones.client.PaqueteClient;
import com.envios_ya.cl.cotizaciones.dto.CotizacionExpressDTO;
import com.envios_ya.cl.cotizaciones.dto.CotizacionPaqueteDTO;
import com.envios_ya.cl.cotizaciones.dto.external.PaqueteResponseDTO;
import com.envios_ya.cl.cotizaciones.model.Cotizacion;
import com.envios_ya.cl.cotizaciones.repository.CotizacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class CotizacionService {

    @Autowired
    private CotizacionRepository cotizacionRepository;

    @Autowired
    private PaqueteClient paqueteClient;

    private final Integer COSTO_BASE = 3000;
    private final Integer PRECIO_POR_KG = 500;
    private final Integer PRECIO_POR_KM = 150;
    private final Double PORCENTAJE_SEGURO = 0.01;

    public Cotizacion calcularCotizacionExpress(CotizacionExpressDTO dto) {
        return procesarYGuardarCotizacion(null, dto.getPeso(), dto.getDistanciaKm(), dto.getValorDeclarado());
    }

    public Cotizacion calcularCotizacionPaquete(CotizacionPaqueteDTO dto) {
        PaqueteResponseDTO paqueteRemoto;

        try {
            paqueteRemoto = paqueteClient.obtenerPaquetePorId(dto.getIdPaquete());
        } catch (Exception e) {
            throw new RuntimeException("Error de comunicación: El paquete con ID " + dto.getIdPaquete() + " no existe en el sistema.");
        }

        return procesarYGuardarCotizacion(
                paqueteRemoto.getId(),
                paqueteRemoto.getPeso(),
                dto.getDistanciaKm(),
                paqueteRemoto.getValorDeclarado()
        );
    }

    private Cotizacion procesarYGuardarCotizacion(Integer idPaquete, Double peso, Integer distancia, Integer valorDeclarado) {

        int costoPeso = (int) (peso * PRECIO_POR_KG);
        int costoDistancia = distancia * PRECIO_POR_KM;
        int costoSeguro = (int) (valorDeclarado * PORCENTAJE_SEGURO);
        int costoTotal = COSTO_BASE + costoPeso + costoDistancia + costoSeguro;

        Cotizacion cotizacion = new Cotizacion();
        cotizacion.setIdPaquete(idPaquete);
        cotizacion.setPeso(peso);
        cotizacion.setDistanciaKm(distancia);
        cotizacion.setValorDeclarado(valorDeclarado);
        cotizacion.setCostoBase(COSTO_BASE);
        cotizacion.setCostoPorPeso(costoPeso);
        cotizacion.setCostoPorDistancia(costoDistancia);
        cotizacion.setCostoSeguro(costoSeguro);
        cotizacion.setCostoTotal(costoTotal);
        cotizacion.setFechaCotizacion(LocalDateTime.now());

        return cotizacionRepository.save(cotizacion);
    }

    public Cotizacion consultarPorId(Integer id) {
        return cotizacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cotización no encontrada con ID: " + id));
    }
}