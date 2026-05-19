package com.envios_ya.cl.cotizaciones.client;

import com.envios_ya.cl.cotizaciones.dto.external.PaqueteResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "paquete-service", url = "http://localhost:8081/api/v1/paquetes")
public interface PaqueteClient {

    @GetMapping("/{id}")
    PaqueteResponseDTO obtenerPaquetePorId(@PathVariable("id") Integer id);
}