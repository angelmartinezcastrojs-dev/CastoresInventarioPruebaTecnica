package com.DesTiCastores.inventario.repository;

import com.DesTiCastores.inventario.model.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Rolrepository extends JpaRepository<Rol, Integer> {
}
