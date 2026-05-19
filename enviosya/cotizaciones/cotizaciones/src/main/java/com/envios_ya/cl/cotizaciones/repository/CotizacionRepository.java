package com.envios_ya.cl.cotizaciones.repository;

import com.envios_ya.cl.cotizaciones.model.Cotizacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CotizacionRepository extends JpaRepository<Cotizacion, Integer> {
}