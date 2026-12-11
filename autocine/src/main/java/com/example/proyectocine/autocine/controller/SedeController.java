package com.example.proyectocine.autocine.controller;

import com.example.proyectocine.autocine.service.SedeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@PreAuthorize ("hasRole('ADMIN')")
@RequestMapping("/sedes")
@RequiredArgsConstructor
public class SedeController {

    private final SedeService sedeService;

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("sedes", sedeService.listar());
        return "sedes/lista_sedes";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("modo", "crear");
        return "sedes/form_sedes";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("modo", "editar");
        model.addAttribute("sede", sedeService.obtenerPorId(id));
        return "sedes/form_sedes";
    }
}