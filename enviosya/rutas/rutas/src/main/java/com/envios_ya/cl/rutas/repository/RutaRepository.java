package com.envios_ya.cl.rutas.repository;

import com.envios_ya.cl.rutas.model.Ruta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RutaRepository extends JpaRepository<Ruta, Integer> {

    List<Ruta> findByZonaAndEstado(String zona, String estado);

    List<Ruta> findByIdVehiculo(Integer idVehiculo);
}