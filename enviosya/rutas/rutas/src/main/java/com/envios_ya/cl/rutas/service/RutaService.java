package com.envios_ya.cl.rutas.service;

import com.envios_ya.cl.rutas.client.VehiculoClient;
import com.envios_ya.cl.rutas.dto.RutaRequestDTO;
import com.envios_ya.cl.rutas.dto.external.VehiculoResponseDTO;
import com.envios_ya.cl.rutas.model.Ruta;
import com.envios_ya.cl.rutas.repository.RutaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class RutaService {

    @Autowired
    private RutaRepository rutaRepository;

    @Autowired
    private VehiculoClient vehiculoClient;

    public List<Ruta> obtenerTodas() {
        return rutaRepository.findAll();
    }

    public List<Ruta> obtenerActivasPorZona(String zona) {
        return rutaRepository.findByZonaAndEstado(zona, "EN_DESPACHO");
    }

    public Ruta planificarRuta(RutaRequestDTO dto) {

        VehiculoResponseDTO vehiculoRemoto;
        try {
            vehiculoRemoto = vehiculoClient.obtenerVehiculoPorId(dto.getIdVehiculo());
        } catch (Exception e) {
            throw new RuntimeException("Error de comunicación: El Vehículo seleccionado no existe en el registro central.");
        }

        if ("EN_MANTENCION".equalsIgnoreCase(vehiculoRemoto.getEstado())) {
            throw new RuntimeException("Inconsistencia Operativa: El vehículo con patente " + vehiculoRemoto.getPatente() + " está en MANTENCIÓN. No se le pueden asignar rutas.");
        }

        Ruta nuevaRuta = new Ruta();
        nuevaRuta.setNombreRuta(dto.getNombreRuta());
        nuevaRuta.setZona(dto.getZona());
        nuevaRuta.setIdVehiculo(dto.getIdVehiculo());
        nuevaRuta.setIdEnvio(dto.getIdEnvio());
        nuevaRuta.setEstado("PLANIFICADA");
        nuevaRuta.setFechaCreacion(LocalDateTime.now());

        return rutaRepository.save(nuevaRuta);
    }

    public Ruta iniciarDespachoRuta(Integer id) {
        Ruta ruta = rutaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ruta no encontrada con ID: " + id));

        if (!"PLANIFICADA".equalsIgnoreCase(ruta.getEstado())) {
            throw new RuntimeException("La ruta no se puede iniciar porque ya se encuentra: " + ruta.getEstado());
        }

        ruta.setEstado("EN_DESPACHO");
        return rutaRepository.save(ruta);
    }

    public Ruta completarRuta(Integer id) {
        Ruta ruta = rutaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ruta no encontrada."));

        ruta.setEstado("COMPLETADA");
        return rutaRepository.save(ruta);
    }
}