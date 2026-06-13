package com.DesTiCastores.inventario.repository;

import com.DesTiCastores.inventario.model.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovimientoRepository extends JpaRepository<Movimiento, Integer> {

    List<Movimiento> findByTipoMovimiento(String tipoMovimiento);

    @Query("SELECT m FROM Movimiento m ORDER BY m.fechaHora DESC")
    List<Movimiento> obtenerTodosOrdenados();

    @Query("SELECT m FROM Movimiento m WHERE m.tipoMovimiento = :tipo ORDER BY m.fechaHora DESC")
    List<Movimiento> obtenerPorTipoOrdenados(@Param("tipo") String tipo);
}
