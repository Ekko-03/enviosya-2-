package com.envios_ya.cl.paquetes.service;

import com.envios_ya.cl.paquetes.model.Paquete;
import com.envios_ya.cl.paquetes.repository.PaqueteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class PaqueteService {

    @Autowired
    private PaqueteRepository paqueteRepository;

    public List<Paquete> findAll() {
        return paqueteRepository.findAll();
    }

    public Paquete findById(Integer id) {
        return paqueteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paquete no encontrado con id: " + id));
    }

    public Paquete findByCodigo(String codigoSeguimiento) {
        return paqueteRepository.findByCodigoSeguimiento(codigoSeguimiento)
                .orElseThrow(() -> new RuntimeException("Paquete no encontrado con código: " + codigoSeguimiento));
    }

    public Paquete save(Paquete paquete) {
        if (paquete.getCodigoSeguimiento() == null || paquete.getCodigoSeguimiento().isEmpty()) {
            String codigoGenerado = "PKG-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            paquete.setCodigoSeguimiento(codigoGenerado);
        }
        return paqueteRepository.save(paquete);
    }

    public void delete(Integer id) {
        if (!paqueteRepository.existsById(id)) {
            throw new RuntimeException("Paquete no encontrado para eliminar");
        }
        paqueteRepository.deleteById(id);
    }
}