package com.example.proyectocine.autocine.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.proyectocine.autocine.dto.request.RegisterRequest;
import com.example.proyectocine.autocine.exception.BadRequestException;
import com.example.proyectocine.autocine.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller 
@RequiredArgsConstructor
public class AuthController {

   private final AuthService authService;

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String registroForm() {
        return "auth/register";
    }

    @PostMapping("/register")
    public String registrar(@Valid @ModelAttribute RegisterRequest request,
                            BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("error", result.getFieldErrors().get(0).getDefaultMessage());
            return "auth/register";
        }
        request.setRol(null); // el rol nunca se toma del formulario público
        try {
            authService.register(request);
        } catch (BadRequestException ex) {
            model.addAttribute("error", ex.getMessage());
            return "auth/register";
        }
        return "redirect:/login?registrado";
    }

}