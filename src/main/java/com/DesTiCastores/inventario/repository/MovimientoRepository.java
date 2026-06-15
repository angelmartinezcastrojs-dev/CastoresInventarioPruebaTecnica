package com.DesTiCastores.inventario.repository;

import com.DesTiCastores.inventario.model.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovimientoRepository extends JpaRepository<Movimiento, Integer> {

    List<Movimiento> findByTipoMovimiento(String tipoMovimiento);

    List<Movimiento> findAllByOrderByFechaHoraDesc();

    List<Movimiento> findByTipoMovimientoOrderByFechaHoraDesc(String tipoMovimiento);
}
