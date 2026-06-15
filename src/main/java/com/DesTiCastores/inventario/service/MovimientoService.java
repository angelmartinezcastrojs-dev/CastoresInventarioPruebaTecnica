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

    // Usamos Transactional para asegurar que si falla la escritura del historial de movimientos,
    // se haga rollback de la actualización del stock del producto y no queden inconsistencias.
    @Transactional
    public void registrarTransaccion(Integer idProducto, String correoUsuario, String tipo, Integer cantidad) {
        if (cantidad <= 0) {
            throw new InvalidMovementException("La cantidad ingresada no es válida. Tiene que ser mayor a cero para poder registrar un movimiento.");
        }

        Producto producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new ResourceNotFoundException("No pudimos encontrar ningún producto con el ID " + idProducto + " en el inventario."));

        Usuario usuario = usuarioRepository.findByCorreo(correoUsuario)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró ningún usuario registrado con el correo: " + correoUsuario));

        // FIXME: Si dos almacenistas registran salidas del mismo producto al mismo tiempo, podemos tener problemas de concurrencia y stock negativo.
        // Por ahora pasa porque el flujo es bajo, pero a futuro habría que meter un bloqueo pesimista (Pessimistic Write) en la consulta del producto.
        if (tipo.equalsIgnoreCase("SALIDA")) {
            if (producto.getCantidad() < cantidad) {
                throw new InsufficientStockException("No hay suficiente stock para el producto '" + producto.getNombreProducto() + "'. Stock disponible: " + producto.getCantidad() + ", cantidad solicitada: " + cantidad);
            }
            producto.setCantidad(producto.getCantidad() - cantidad);
        } else if (tipo.equalsIgnoreCase("ENTRADA")) {
            producto.setCantidad(producto.getCantidad() + cantidad);
        } else {
            throw new InvalidMovementException("El tipo de movimiento '" + tipo + "' no está soportado por el sistema.");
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
            return movimientoRepository.findAllByOrderByFechaHoraDesc();
        }
        return movimientoRepository.findByTipoMovimientoOrderByFechaHoraDesc(filtro.toUpperCase());
    }
}
