package com.DesTiCastores.inventario.controller;

import com.DesTiCastores.inventario.service.MovimientoService;
import com.DesTiCastores.inventario.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/movimientos")
public class MovimientoController {

    @Autowired
    private MovimientoService movimientoService;
    @Autowired
    private ProductoService productoService;

    @GetMapping
    public String verPantallaMovimientos(Model model) {
        model.addAttribute("productosActivos", productoService.listarActivos());
        return "movimientos";
    }

    @PostMapping("/salida")
    public String procesarMovimiento(
            @RequestParam Integer idProducto,
            @RequestParam Integer cantidad,
            @AuthenticationPrincipal UserDetails userDetails,
            RedirectAttributes redirectAttrs) {

        try {
            movimientoService.registrarTransaccion(idProducto, userDetails.getUsername(), "SALIDA", cantidad);
            redirectAttrs.addFlashAttribute("exito", "Salida registrada correctamente.");
        } catch (RuntimeException e) {
            System.err.println("Falló el registro de salida del producto ID " + idProducto + " por parte del usuario " + userDetails.getUsername() + ". Razón: " + e.getMessage());
            redirectAttrs.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/movimientos";
    }
}