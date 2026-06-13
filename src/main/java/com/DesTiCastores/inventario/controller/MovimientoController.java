package com.DesTiCastores.inventario.controller;

import com.DesTiCastores.inventario.service.MovimientoService;
import com.DesTiCastores.inventario.service.ProductoService;
import lombok.RequiredArgsConstructor;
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
@RequiredArgsConstructor
public class MovimientoController {

    private final MovimientoService movimientoService;
    private final ProductoService productoService;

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
            redirectAttrs.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/movimientos";
    }
}