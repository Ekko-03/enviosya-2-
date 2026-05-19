package com.envios_ya.cl.repartidores.service;

import com.envios_ya.cl.repartidores.client.EnvioClient;
import com.envios_ya.cl.repartidores.dto.AsignacionEnvioDTO;
import com.envios_ya.cl.repartidores.dto.external.EnvioResponseDTO;
import com.envios_ya.cl.repartidores.model.Repartidor;
import com.envios_ya.cl.repartidores.repository.RepartidorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;

@Service
@Transactional
public class RepartidorService {

    @Autowired
    private RepartidorRepository repartidorRepository;

    @Autowired
    private EnvioClient envioClient;

    public List<Repartidor> obtenerTodos() {
        return repartidorRepository.findAll();
    }

    public List<Repartidor> obtenerPorEstado(String estado) {
        return repartidorRepository.findByEstado(estado);
    }

    public Repartidor obtenerPorId(Integer id) {
        return repartidorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Repartidor no encontrado con ID: " + id));
    }

    public Repartidor registrarRepartidor(Repartidor repartidor) {
        if(repartidorRepository.findByRun(repartidor.getRun()).isPresent()){
            throw new RuntimeException("Ya existe un repartidor registrado con el RUN: " + repartidor.getRun());
        }
        repartidor.setEstado("DISPONIBLE");
        repartidor.setIdEnvioActual(null);
        return repartidorRepository.save(repartidor);
    }

    public Repartidor asignarRutaEntrega(AsignacionEnvioDTO dto) {
        Repartidor repartidor = obtenerPorId(dto.getIdRepartidor());

        if (!"DISPONIBLE".equalsIgnoreCase(repartidor.getEstado())) {
            throw new RuntimeException("El repartidor no puede recibir rutas porque está en estado: " + repartidor.getEstado());
        }

        EnvioResponseDTO envioRemoto;
        try {
            envioRemoto = envioClient.obtenerEnvioPorId(dto.getIdEnvio());
        } catch (Exception e) {
            throw new RuntimeException("Error de comunicación: El Envío con ID " + dto.getIdEnvio() + " no fue encontrado en el sistema principal.");
        }

        repartidor.setEstado("EN_RUTA");
        repartidor.setIdEnvioActual(envioRemoto.getIdEnvio());

        return repartidorRepository.save(repartidor);
    }

    public Repartidor finalizarRutaEntrega(Integer idRepartidor) {
        Repartidor repartidor = obtenerPorId(idRepartidor);
        if (!"EN_RUTA".equalsIgnoreCase(repartidor.getEstado())) {
            throw new RuntimeException("El repartidor no se encuentra en ruta de entrega activa.");
        }

        repartidor.setEstado("DISPONIBLE");
        repartidor.setIdEnvioActual(null);
        return repartidorRepository.save(repartidor);
    }
}