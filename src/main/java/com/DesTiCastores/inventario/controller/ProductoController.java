package com.DesTiCastores.inventario.controller;

import com.DesTiCastores.inventario.model.Producto;
import com.DesTiCastores.inventario.service.MovimientoService;
import com.DesTiCastores.inventario.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/inventario")
public class ProductoController {

    @Autowired
    private ProductoService productoService;
    @Autowired
    private MovimientoService movimientoService;

    @GetMapping
    public String verInventario(Model model) {
        model.addAttribute("productos", productoService.listarTodos());
        model.addAttribute("nuevoProducto", new Producto());
        return "inventario";
    }

    @PostMapping("/agregar")
    public String agregarProducto(@ModelAttribute Producto producto, RedirectAttributes redirectAttrs) {
        productoService.agregarProducto(producto);
        redirectAttrs.addFlashAttribute("exito", "Producto agregado exitosamente con 0 cantidades.");
        return "redirect:/inventario";
    }

    @PostMapping("/entrada")
    public String entradaInventario(
            @RequestParam Integer idProducto,
            @RequestParam Integer cantidad,
            @AuthenticationPrincipal UserDetails userDetails,
            RedirectAttributes redirectAttrs) {
        try {
            movimientoService.registrarTransaccion(idProducto, userDetails.getUsername(), "ENTRADA", cantidad);
            redirectAttrs.addFlashAttribute("exito", "Entrada de producto registrada en el historial.");
        } catch (RuntimeException e) {
            System.err.println("No se pudo registrar la entrada de mercancía para el producto ID " + idProducto + ". Detalle del error: " + e.getMessage());
            redirectAttrs.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/inventario";
    }

    @PostMapping("/cambiar-estatus")
    public String cambiarEstatus(
            @RequestParam Integer idProducto,
            @RequestParam Integer estatusActual,
            RedirectAttributes redirectAttrs) {
        
        int nuevoEstatus = (estatusActual == 1) ? 0 : 1;
        productoService.cambiarEstatus(idProducto, nuevoEstatus);

        String mensaje = (nuevoEstatus == 1) ? "Producto reactivado." : "Producto dado de baja.";
        redirectAttrs.addFlashAttribute("exito", mensaje);
        return "redirect:/inventario";
    }
}
