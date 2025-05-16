package com.example.reciclaje.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.reciclaje.seguridad.CustomUserDetails;

import java.util.HashMap;
import java.util.Map;

@Controller
public class DashboardController {

	@GetMapping("/dashboard")
    public String mostrarDashboard(Authentication authentication, Model model) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        model.addAttribute("email", userDetails.getUsername());
        model.addAttribute("points", 1250); // O lógica real para obtener puntos del usuario

        return "dashboard"; // Nombre de la plantilla HTML (dashboard.html)
    }
}