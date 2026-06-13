package com.DesTiCastores.inventario.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String mostrarHome(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        model.addAttribute("correoUsuario", userDetails.getUsername());
        return "home";
    }
}
