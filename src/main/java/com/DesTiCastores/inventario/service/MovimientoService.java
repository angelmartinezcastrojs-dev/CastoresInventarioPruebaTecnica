package com.DesTiCastores.inventario.service;

import com.DesTiCastores.inventario.model.Movimiento;
import com.DesTiCastores.inventario.model.Producto;
import com.DesTiCastores.inventario.model.Usuario;
import com.DesTiCastores.inventario.repository.MovimientoRepository;
import com.DesTiCastores.inventario.repository.ProductoRepository;
import com.DesTiCastores.inventario.repository.UsuarioRepository;
import com.DesTiCastores.inventario.exception.ResourceNotFoundException;
import com.DesTiCastores.inventario.exception.InsufficientStockException;
import com.DesTiCastores.inventario.exception.InvalidMovementException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MovimientoService {

    private final MovimientoRepository movimientoRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    public List<Movimiento> obtenerHistorial(String tipo) {
        if (tipo != null && !tipo.isEmpty()) {
            return movimientoRepository.findByTipoMovimiento(tipo);
        }
        return movimientoRepository.findAll();
    }

    @Transactional
    public void registrarTransaccion(Integer idProducto, String correoUsuario, String tipo, Integer cantidad) {
        if (cantidad <= 0) {
            throw new InvalidMovementException("La cantidad debe ser mayor a cero.");
        }

        Producto producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con ID: " + idProducto));

        Usuario usuario = usuarioRepository.findByCorreo(correoUsuario)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con correo: " + correoUsuario));

        if (tipo.equalsIgnoreCase("SALIDA")) {
            if (producto.getCantidad() < cantidad) {
                throw new InsufficientStockException("Stock insuficiente. Disponible: " + producto.getCantidad() + ", Solicitado: " + cantidad);
            }
            producto.setCantidad(producto.getCantidad() - cantidad);
        } else if (tipo.equalsIgnoreCase("ENTRADA")) {
            producto.setCantidad(producto.getCantidad() + cantidad);
        } else {
            throw new InvalidMovementException("Tipo de movimiento no válido: " + tipo);
        }

        productoRepository.save(producto);

        Movimiento historial = new Movimiento();
        historial.setProducto(producto);
        historial.setUsuario(usuario);
        historial.setTipoMovimiento(tipo.toUpperCase());
        historial.setCantidadMovida(cantidad);
        historial.setFechaHora(LocalDateTime.now());

        movimientoRepository.save(historial);
    }

    public List<Movimiento> obtenerHistorialFiltrado(String filtro) {
        if (filtro == null || filtro.isEmpty() || filtro.equalsIgnoreCase("TODOS")) {
            return movimientoRepository.obtenerTodosOrdenados();
        }
        return movimientoRepository.obtenerPorTipoOrdenados(filtro.toUpperCase());
    }
}
