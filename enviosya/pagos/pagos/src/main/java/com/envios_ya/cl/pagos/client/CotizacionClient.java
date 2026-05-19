package com.envios_ya.cl.pagos.client;

import com.envios_ya.cl.pagos.dto.external.CotizacionResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "cotizacion-service", url = "http://localhost:8084/api/v1/cotizaciones")
public interface CotizacionClient {

    @GetMapping("/{id}")
    CotizacionResponseDTO obtenerCotizacionPorId(@PathVariable("id") Integer id);
}