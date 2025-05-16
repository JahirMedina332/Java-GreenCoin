package com.example.reciclaje.servicio;

import java.util.List;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.reciclaje.entidades.Nivel;
import com.example.reciclaje.entidades.Usuario;
import com.example.reciclaje.repositorio.NivelRepositorio;
import com.example.reciclaje.repositorio.UsuarioRepositorio;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioServicio {

    private final UsuarioRepositorio usuarioRepository;
    private final NivelRepositorio nivelRepository;
    private final PasswordEncoder passwordEncoder;

    public Usuario registrarUsuario(Usuario usuario) {
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }

        if (usuarioRepository.existsByNombre(usuario.getNombre())) {
            throw new IllegalArgumentException("El nombre de usuario ya está registrado");
        }

        // Codificar contraseña y guardar
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return usuarioRepository.save(usuario);
    }
    
   


    public Usuario obtenerPerfil(Long id) {
        return usuarioRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public Usuario obtenerPerfilPorEmail(String email) {
        return usuarioRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    private Nivel obtenerNivelPorPuntos(int puntos) {
        List<Nivel> niveles = nivelRepository.findAll()
                .stream()
                .sorted((n1, n2) -> Integer.compare(n2.getPuntosMinimos(), n1.getPuntosMinimos()))
                .toList();

        for (Nivel nivel : niveles) {
            if (puntos >= nivel.getPuntosMinimos()) {
                return nivel;
            }
        }

        return niveles.isEmpty() ? null : niveles.get(niveles.size() - 1);
    }

    public Usuario agregarPuntos(Long usuarioId, int puntosGanados) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setPuntos(usuario.getPuntos() + puntosGanados);
        actualizarNivel(usuario);

        return usuarioRepository.save(usuario);
    }

    public void actualizarNivel(Usuario usuario) {
        usuario.setNivel(obtenerNivelPorPuntos(usuario.getPuntos()));
        usuarioRepository.save(usuario);
    }




    public boolean existeEmail(String email) {
        return usuarioRepository.existsByEmail(email);
    }

    public boolean existeNombre(String nombre) {
        return usuarioRepository.existsByNombre(nombre);
    }
}


