package com.envios_ya.cl.repartidores.repository;

import com.envios_ya.cl.repartidores.model.Repartidor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RepartidorRepository extends JpaRepository<Repartidor, Integer> {

    List<Repartidor> findByEstado(String estado);

    Optional<Repartidor> findByRun(String run);
}