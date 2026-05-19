package com.envios_ya.cl.vehiculos.client;

import com.envios_ya.cl.vehiculos.dto.external.RepartidorResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "repartidor-service", url = "http://localhost:8085/api/v1/repartidores")
public interface RepartidorClient {

    @GetMapping("/{id}")
    RepartidorResponseDTO obtenerRepartidorPorId(@PathVariable("id") Integer id);
}