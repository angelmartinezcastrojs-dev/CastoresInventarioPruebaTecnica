package com.DesTiCastores.inventario.service;

import com.DesTiCastores.inventario.model.Producto;
import com.DesTiCastores.inventario.repository.ProductoRepository;
import com.DesTiCastores.inventario.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public List<Producto> listarActivos() {
        return productoRepository.findByEstatus(1);
    }

    public Producto agregarProducto(Producto producto) {
        producto.setCantidad(0);
        producto.setEstatus(1);
        return productoRepository.save(producto);
    }

    public Producto cambiarEstatus(Integer id, Integer estatus) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con ID: " + id));

        producto.setEstatus(estatus);
        return productoRepository.save(producto);
    }
}
