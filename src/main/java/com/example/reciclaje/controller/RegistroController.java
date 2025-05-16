package com.example.reciclaje.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.reciclaje.entidades.Usuario;
import com.example.reciclaje.servicio.UsuarioServicio;

@Controller
public class RegistroController {

    private final UsuarioServicio usuarioServicio;

    public RegistroController(UsuarioServicio usuarioServicio) {
        this.usuarioServicio = usuarioServicio;
    }

    @GetMapping("/registro")
    public String mostrarFormularioRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro"; // vista registro.html
    }

    @PostMapping("/registro")
    public String procesarRegistro(@ModelAttribute("usuario") Usuario usuario, Model model) {
        if (usuarioServicio.existeEmail(usuario.getEmail())) {
            model.addAttribute("error", "El correo ya está registrado.");
            return "registro";
        }
        if (usuarioServicio.existeNombre(usuario.getNombre())) {
            model.addAttribute("error", "El nombre de usuario ya está en uso.");
            return "registro";
        }

        usuarioServicio.registrarUsuario(usuario);
        model.addAttribute("exito", "Usuario registrado correctamente. Ahora puedes iniciar sesión.");
        return "login"; // redirigir al login después del registro exitoso
    }
}