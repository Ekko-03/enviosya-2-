package com.envios_ya.cl.sucursales.repository;

import com.envios_ya.cl.sucursales.model.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InventarioRepository extends JpaRepository<Inventario, Integer> {
    List<Inventario> findByIdSucursal(Integer idSucursal);
    void deleteByIdEnvio(Integer idEnvio);
    boolean existsByIdEnvio(Integer idEnvio);
}