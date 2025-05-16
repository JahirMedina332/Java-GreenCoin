package com.example.reciclaje.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.ui.Model;

@Controller
public class ViewController {

	
	/*   @GetMapping("/dashboard")
	    public String dashboard(Authentication auth, Model model) {
	        if (auth != null && auth.isAuthenticated()) {
	            model.addAttribute("userEmail", auth.getName());
	            model.addAttribute("userPoints", 1250); // por ejemplo, fijo o cargar de BD
	            return "dashboard"; // plantilla Thymeleaf: dashboard.html
	        }
	        return "redirect:/login";
	    }*/
}
