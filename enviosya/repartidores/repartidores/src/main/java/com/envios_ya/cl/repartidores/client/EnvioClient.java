package com.envios_ya.cl.repartidores.client;

import com.envios_ya.cl.repartidores.dto.external.EnvioResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "envio-service", url = "http://localhost:8082/api/v1/envios")
public interface EnvioClient {

    @GetMapping("/{id}")
    EnvioResponseDTO obtenerEnvioPorId(@PathVariable("id") Integer id);
}