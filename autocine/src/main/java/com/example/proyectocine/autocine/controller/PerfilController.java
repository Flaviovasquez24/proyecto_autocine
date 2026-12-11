package com.example.proyectocine.autocine.controller;

import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.proyectocine.autocine.model.Usuario;
import com.example.proyectocine.autocine.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Controller 
@RequestMapping ("/perfil")
@RequiredArgsConstructor 
public class PerfilController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public String perfil(Authentication auth, Model model) {
        Usuario u = actual(auth);
        // Map para que "usuario.rol == 'ADMIN'" compare String con String en Thymeleaf
        model.addAttribute("usuario", Map.of(
                "nombre", u.getNombre(),
                "email", u.getEmail(),
                "rol", u.getRol().name()));
        model.addAttribute("vehiculo", null);
        return "fragments/mi_perfil";
    }

    @PostMapping
    @Transactional 
    public String actualizarDatos(Authentication auth,
                                  @RequestParam String nombre,
                                  @RequestParam String email,
                                  RedirectAttributes ra) {
        Usuario u = actual(auth);
        String nuevoEmail = email.trim();
        String nuevoNombre = nombre.trim();

        if (nuevoNombre.isEmpty() || nuevoNombre.length() > 100) {
            ra.addFlashAttribute("error", "El nombre es obligatorio (máximo 100 caracteres).");
            return "redirect:/perfil";
        }
        if (!nuevoEmail.equalsIgnoreCase(u.getEmail()) && usuarioRepository.existsByEmail(nuevoEmail)) {
            ra.addFlashAttribute("error", "Ese correo ya está en uso.");
            return "redirect:/perfil";
        }

        u.setNombre(nuevoNombre);
        u.setEmail(nuevoEmail);
        usuarioRepository.save(u);
        ra.addFlashAttribute("mensaje", "Datos actualizados correctamente.");
        return "redirect:/perfil";
    }

    @PostMapping("/password")
    @Transactional
    public String cambiarPassword(Authentication auth,
                                  @RequestParam String passwordActual,
                                  @RequestParam String passwordNueva,
                                  @RequestParam String passwordConfirma,
                                  RedirectAttributes ra) {
        Usuario u = actual(auth);

        if (!passwordEncoder.matches(passwordActual, u.getPassword())) {
            ra.addFlashAttribute("error", "La contraseña actual es incorrecta.");
        } else if (passwordNueva.length() < 8 || passwordNueva.length() > 60) {
            ra.addFlashAttribute("error", "La nueva contraseña debe tener entre 8 y 60 caracteres.");
        } else if (!passwordNueva.equals(passwordConfirma)) {
            ra.addFlashAttribute("error", "Las contraseñas no coinciden.");
        } else {
            u.setPassword(passwordEncoder.encode(passwordNueva));
            usuarioRepository.save(u);
            ra.addFlashAttribute("mensaje", "Contraseña actualizada correctamente.");
        }
        return "redirect:/perfil";
    }

    private Usuario actual(Authentication auth) {
        return usuarioRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new IllegalStateException("Usuario autenticado no encontrado"));
    }
    
}
