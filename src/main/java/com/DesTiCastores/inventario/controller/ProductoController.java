package com.DesTiCastores.inventario.controller;

import com.DesTiCastores.inventario.model.Producto;
import com.DesTiCastores.inventario.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
@CrossOrigin("*")
public class ProductoController {
    // Ahora inyectamos el Service, no el Repository
    @Autowired
    private ProductoService productoService;

    @GetMapping
    public List<Producto> listarTodos() {
        return productoService.listarTodos();
    }

    @GetMapping("/activos")
    public List<Producto> listarActivos() {
        return productoService.listarActivos();
    }

    @PostMapping
    public ResponseEntity<Producto> agregarProducto(@RequestBody Producto producto) {
        Producto nuevoProducto = productoService.agregarProducto(producto);
        return ResponseEntity.ok(nuevoProducto);
    }

    @PutMapping("/{id}/baja")
    public ResponseEntity<Producto> darDeBaja(@PathVariable Integer id) {
        // Le mandamos un 0 para indicar que es baja
        Producto productoActualizado = productoService.cambiarEstatus(id, 0);
        return ResponseEntity.ok(productoActualizado);
    }

    @PutMapping("/{id}/activar")
    public ResponseEntity<Producto> reactivar(@PathVariable Integer id) {
        // Le mandamos un 1 para indicar que se activa
        Producto productoActualizado = productoService.cambiarEstatus(id, 1);
        return ResponseEntity.ok(productoActualizado);
    }
}
