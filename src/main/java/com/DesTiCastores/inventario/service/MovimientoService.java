package com.DesTiCastores.inventario.service;

import com.DesTiCastores.inventario.model.Movimiento;
import com.DesTiCastores.inventario.model.Producto;
import com.DesTiCastores.inventario.model.Usuario;
import com.DesTiCastores.inventario.repository.MovimientoRepository;
import com.DesTiCastores.inventario.repository.ProductoRepository;
import com.DesTiCastores.inventario.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MovimientoService {

    @Autowired
    private MovimientoRepository movimientoRepository;
    @Autowired
    private ProductoRepository productoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Movimiento> obtenerHistorial(String tipo) {
        if (tipo != null && !tipo.isEmpty()) {
            return movimientoRepository.findByTipoMovimiento(tipo);
        }
        return movimientoRepository.findAll();
    }

    @Transactional
    public Movimiento registrarMovimiento(Integer idProducto, Integer idUsuario, String tipoMovimiento, Integer cantidad) {

        Producto producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Validaciones de negocio
        if (tipoMovimiento.equalsIgnoreCase("Salida")) {
            if (producto.getCantidad() < cantidad) {
                throw new RuntimeException("Error: No puedes sacar " + cantidad + ". Solo hay " + producto.getCantidad() + " disponibles.");
            }
            producto.setCantidad(producto.getCantidad() - cantidad);

        } else if (tipoMovimiento.equalsIgnoreCase("Entrada")) {
            producto.setCantidad(producto.getCantidad() + cantidad);
        } else {
            throw new RuntimeException("Tipo de movimiento inválido. Usa 'Entrada' o 'Salida'.");
        }

        productoRepository.save(producto);

        Movimiento mov = new Movimiento();
        mov.setProducto(producto);
        mov.setUsuario(usuario);
        mov.setTipoMovimiento(tipoMovimiento);
        mov.setCantidadMovida(cantidad);
        mov.setFechaHora(LocalDateTime.now());

        return movimientoRepository.save(mov);
    }
}
