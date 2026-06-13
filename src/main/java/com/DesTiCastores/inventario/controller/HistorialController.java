package com.DesTiCastores.inventario.controller;

import com.DesTiCastores.inventario.service.MovimientoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/historial")
@RequiredArgsConstructor
public class HistorialController {

    private final MovimientoService movimientoService;

    @GetMapping
    public String verHistorial(@RequestParam(required = false) String filtro, Model model){
        model.addAttribute("movimientos", movimientoService.obtenerHistorialFiltrado(filtro));

        model.addAttribute("filtroActual", filtro == null ? "TODOS" : filtro.toUpperCase());

        return "historial";
    }

}
