package com.DesTiCastores.inventario.controller;

import com.DesTiCastores.inventario.model.Movimiento;
import com.DesTiCastores.inventario.model.Producto;
import com.DesTiCastores.inventario.model.Usuario;
import com.DesTiCastores.inventario.repository.MovimientoRepository;
import com.DesTiCastores.inventario.repository.ProductoRepository;
import com.DesTiCastores.inventario.repository.UsuarioRepository;
import com.DesTiCastores.inventario.service.MovimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/movimientos")
@CrossOrigin("*")
public class MovimientoController {

    @Autowired
    private MovimientoService movimientoService;

    @GetMapping
    public List<Movimiento> obtenerHistorial(@RequestParam(required = false) String tipo) {
        return movimientoService.obtenerHistorial(tipo);
    }

    @PostMapping
    public ResponseEntity<?> registrarMovimiento(
            @RequestParam Integer idProducto,
            @RequestParam Integer idUsuario,
            @RequestParam String tipoMovimiento,
            @RequestParam Integer cantidad) {

        try {
            // El Service hace todo el trabajo pesado
            Movimiento nuevoMovimiento = movimientoService.registrarMovimiento(idProducto, idUsuario, tipoMovimiento, cantidad);
            return ResponseEntity.ok(nuevoMovimiento); // Código 200 OK

        } catch (RuntimeException e) {
            // Si falta inventario o el tipo está mal, mandamos el mensaje de error del Service
            return ResponseEntity.badRequest().body(e.getMessage()); // Código 400 Bad Request
        }
    }
}