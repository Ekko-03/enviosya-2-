package com.envios_ya.cl.vehiculos.service;

import com.envios_ya.cl.vehiculos.client.RepartidorClient;
import com.envios_ya.cl.vehiculos.dto.AsignarVehiculoDTO;
import com.envios_ya.cl.vehiculos.dto.external.RepartidorResponseDTO;
import com.envios_ya.cl.vehiculos.model.Vehiculo;
import com.envios_ya.cl.vehiculos.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;

@Service
@Transactional
public class VehiculoService {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    @Autowired
    private RepartidorClient repartidorClient;

    public List<Vehiculo> obtenerTodos() {
        return vehiculoRepository.findAll();
    }

    public Vehiculo obtenerPorId(Integer id) {
        return vehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado."));
    }

    public Vehiculo registrarVehiculo(Vehiculo vehiculo) {
        if (vehiculoRepository.findByPatente(vehiculo.getPatente()).isPresent()) {
            throw new RuntimeException("Ya existe un vehículo con esta patente registrada.");
        }
        vehiculo.setEstado("DISPONIBLE");
        return vehiculoRepository.save(vehiculo);
    }

    public Vehiculo asignarConductor(AsignarVehiculoDTO dto) {

        Vehiculo vehiculo = obtenerPorId(dto.getIdVehiculo());

        if (!"DISPONIBLE".equalsIgnoreCase(vehiculo.getEstado())) {
            throw new RuntimeException("El vehículo no está disponible (Actual: " + vehiculo.getEstado() + ").");
        }

        RepartidorResponseDTO repartidorRemoto;
        try {
            repartidorRemoto = repartidorClient.obtenerRepartidorPorId(dto.getIdRepartidor());
        } catch (Exception e) {
            throw new RuntimeException("Error de conexión: El Repartidor no existe en la base de datos central.");
        }

        validarLicenciaConductor(vehiculo.getTipo(), repartidorRemoto.getTipoLicencia());

        vehiculo.setEstado("EN_RUTA");
        vehiculo.setIdRepartidorActual(repartidorRemoto.getId());
        return vehiculoRepository.save(vehiculo);
    }

    public Vehiculo liberarVehiculo(Integer id) {
        Vehiculo vehiculo = obtenerPorId(id);
        vehiculo.setEstado("DISPONIBLE");
        vehiculo.setIdRepartidorActual(null);
        return vehiculoRepository.save(vehiculo);
    }

    private void validarLicenciaConductor(String tipoVehiculo, String licenciaChofer) {
        String tipo = tipoVehiculo.toUpperCase();
        String licencia = licenciaChofer.toUpperCase();

        if (tipo.equals("MOTO") && !licencia.contains("CLASE C")) {
            throw new RuntimeException("Violación legal: Para manejar una MOTO el conductor requiere CLASE C. Licencia actual: " + licencia);
        }
        if (tipo.equals("FURGONETA") && !(licencia.contains("CLASE B") || licencia.contains("CLASE A"))) {
            throw new RuntimeException("Violación legal: Para manejar una FURGONETA se requiere mínimo CLASE B. Licencia actual: " + licencia);
        }
        if (tipo.equals("CAMION") && !(licencia.contains("CLASE A4") || licencia.contains("CLASE A5"))) {
            throw new RuntimeException("Violación legal: Para manejar un CAMIÓN de carga se requiere licencia profesional CLASE A4 o A5. Licencia actual: " + licencia);
        }
    }
}