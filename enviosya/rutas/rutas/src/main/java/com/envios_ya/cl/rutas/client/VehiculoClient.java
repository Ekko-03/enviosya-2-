package com.envios_ya.cl.rutas.client;

import com.envios_ya.cl.rutas.dto.external.VehiculoResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "vehiculo-service", url = "http://localhost:8086/api/v1/vehiculos")
public interface VehiculoClient {

    @GetMapping("/{id}")
    VehiculoResponseDTO obtenerVehiculoPorId(@PathVariable("id") Integer id);
}