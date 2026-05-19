package com.envios_ya.cl.seguimiento.service;

import com.envios_ya.cl.seguimiento.client.EnvioClient;
import com.envios_ya.cl.seguimiento.dto.HistorialSeguimientoDTO;
import com.envios_ya.cl.seguimiento.dto.SeguimientoRequestDTO;
import com.envios_ya.cl.seguimiento.dto.external.EnvioResponseDTO;
import com.envios_ya.cl.seguimiento.model.Seguimiento;
import com.envios_ya.cl.seguimiento.repository.SeguimientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class SeguimientoService {

    @Autowired
    private SeguimientoRepository seguimientoRepository;

    @Autowired
    private EnvioClient envioClient;

    public Seguimiento registrarEstado(SeguimientoRequestDTO dto) {

        try {
            envioClient.obtenerEnvioPorId(dto.getIdEnvio());
        } catch (Exception e) {
            throw new RuntimeException("Error de comunicación: El Envío con ID " + dto.getIdEnvio() + " no existe en el sistema.");
        }

        Seguimiento nuevoSeguimiento = new Seguimiento();
        nuevoSeguimiento.setIdEnvio(dto.getIdEnvio());
        nuevoSeguimiento.setEstado(dto.getEstado());
        nuevoSeguimiento.setUbicacionActual(dto.getUbicacionActual());
        nuevoSeguimiento.setComentario(dto.getComentario());
        nuevoSeguimiento.setFechaRegistro(LocalDateTime.now());

        return seguimientoRepository.save(nuevoSeguimiento);
    }

    public HistorialSeguimientoDTO obtenerHistorialCompleto(Integer idEnvio) {

        EnvioResponseDTO envioRemoto;
        try {
            envioRemoto = envioClient.obtenerEnvioPorId(idEnvio);
        } catch (Exception e) {
            throw new RuntimeException("El envío solicitado no existe.");
        }

        List<Seguimiento> etapas = seguimientoRepository.findByIdEnvioOrderByFechaRegistroAsc(idEnvio);

        HistorialSeguimientoDTO historial = new HistorialSeguimientoDTO();
        historial.setIdEnvio(idEnvio);
        historial.setRutaOrigen(envioRemoto.getDireccionOrigen());
        historial.setRutaDestino(envioRemoto.getDireccionDestino());
        historial.setEtapas(etapas);

        return historial;
    }
}