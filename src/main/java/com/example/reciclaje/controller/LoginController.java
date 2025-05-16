package com.example.reciclaje.controller;


import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.reciclaje.servicioDTO.LoginRequest;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    private final AuthenticationManager authenticationManager;

    public LoginController(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @GetMapping("/login")
    public String loginPage() {
       
        return "login";
    }


    @PostMapping("/login")
    public String login(@ModelAttribute LoginRequest loginRequest, Model model) {
        try {
        	Authentication auth = authenticationManager.authenticate(
        		    new UsernamePasswordAuthenticationToken(
        		        loginRequest.getEmail(), loginRequest.getPassword()
        		    )
        		);
        		SecurityContextHolder.getContext().setAuthentication(auth);
            return "redirect:/dashboard";
        } catch (Exception e) {
            model.addAttribute("error", "Credenciales inválidas");
            return "login";
        }
    }
}
