package com.envios_ya.cl.sucursales.service;

import com.envios_ya.cl.sucursales.client.EnvioClient;
import com.envios_ya.cl.sucursales.dto.IngresoBodegaDTO;
import com.envios_ya.cl.sucursales.model.Inventario;
import com.envios_ya.cl.sucursales.model.Sucursal;
import com.envios_ya.cl.sucursales.repository.InventarioRepository;
import com.envios_ya.cl.sucursales.repository.SucursalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class SucursalService {

    @Autowired
    private SucursalRepository sucursalRepository;

    @Autowired
    private InventarioRepository inventarioRepository;

    @Autowired
    private EnvioClient envioClient;

    public List<Sucursal> obtenerTodas() {
        return sucursalRepository.findAll();
    }

    public Sucursal crearSucursal(Sucursal sucursal) {
        if(sucursalRepository.findByCodigoSucursal(sucursal.getCodigoSucursal()).isPresent()) {
            throw new RuntimeException("Ya existe una sucursal con ese código.");
        }
        sucursal.setOcupacionActual(0); // Nace vacía
        return sucursalRepository.save(sucursal);
    }

    public Inventario ingresarEnvioABodega(IngresoBodegaDTO dto) {

        Sucursal sucursal = sucursalRepository.findById(dto.getIdSucursal())
                .orElseThrow(() -> new RuntimeException("Sucursal no encontrada."));

        if (sucursal.getOcupacionActual() >= sucursal.getCapacidadMaxima()) {
            throw new RuntimeException("Bodega Llena: La sucursal " + sucursal.getNombre() + " no tiene capacidad para almacenar más paquetes.");
        }

        if (inventarioRepository.existsByIdEnvio(dto.getIdEnvio())) {
            throw new RuntimeException("Inconsistencia: Este envío ya se encuentra registrado en otra bodega.");
        }

        try {
            envioClient.obtenerEnvioPorId(dto.getIdEnvio());
        } catch (Exception e) {
            throw new RuntimeException("Error remoto: El Envío con ID " + dto.getIdEnvio() + " no existe en el sistema central.");
        }

        Inventario registro = new Inventario();
        registro.setIdSucursal(sucursal.getId());
        registro.setIdEnvio(dto.getIdEnvio());
        registro.setFechaIngreso(LocalDateTime.now());

        sucursal.setOcupacionActual(sucursal.getOcupacionActual() + 1);
        sucursalRepository.save(sucursal);

        return inventarioRepository.save(registro);
    }

    public void darSalidaBodega(Integer idEnvio) {
        Inventario registro = inventarioRepository.findById(idEnvio)
                .orElseThrow(() -> new RuntimeException("El envío no está en bodega."));

        Sucursal sucursal = sucursalRepository.findById(registro.getIdSucursal()).get();
        sucursal.setOcupacionActual(sucursal.getOcupacionActual() - 1);

        sucursalRepository.save(sucursal);
        inventarioRepository.deleteByIdEnvio(idEnvio);
    }

    public List<Inventario> verInventarioSucursal(Integer idSucursal) {
        return inventarioRepository.findByIdSucursal(idSucursal);
    }
}