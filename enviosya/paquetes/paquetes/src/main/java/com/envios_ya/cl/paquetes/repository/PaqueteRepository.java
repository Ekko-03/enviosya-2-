package com.envios_ya.cl.paquetes.repository;

import com.envios_ya.cl.paquetes.model.Paquete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaqueteRepository extends JpaRepository<Paquete, Integer> {
    Optional<Paquete> findByCodigoSeguimiento(String codigoSeguimiento);
}