package com.envios_ya.cl.pagos.repository;

import com.envios_ya.cl.pagos.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Integer> {

    boolean existsByIdCotizacionAndEstado(Integer idCotizacion, String estado);

    Optional<Pago> findByFolioTransaccion(String folio);
}