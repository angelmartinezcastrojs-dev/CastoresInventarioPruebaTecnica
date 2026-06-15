package com.DesTiCastores.inventario.service;

import com.DesTiCastores.inventario.model.Producto;
import com.DesTiCastores.inventario.repository.ProductoRepository;
import com.DesTiCastores.inventario.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public List<Producto> listarActivos() {
        return productoRepository.findByEstatus(1);
    }

    public Producto agregarProducto(Producto producto) {
        // Al registrar un producto nuevo, su stock inicial es siempre 0 y estatus activo
        // para garantizar la consistencia en el catálogo antes de cualquier movimiento físico.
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
