package com.example.proyectocine.autocine.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.proyectocine.autocine.dto.response.FuncionResponse;
import com.example.proyectocine.autocine.service.ConfiteriaService;
import com.example.proyectocine.autocine.service.FuncionService;
import com.example.proyectocine.autocine.service.PeliculaService;

import lombok.RequiredArgsConstructor;

@Controller 
@RequiredArgsConstructor 
public class ReservaController {

    private final FuncionService funcionService;
    private final PeliculaService peliculaService;
    private final ConfiteriaService confiteriaService;

    @GetMapping("/funciones/reservar")
    public String reservar(@RequestParam Long funcionId, Model model) {
        FuncionResponse funcion = funcionService.obtenerPorId(funcionId);

        List<FuncionResponse> funciones = funcionService.listarPorPelicula(funcion.getPeliculaId())
                .stream()
                .filter(f -> Boolean.TRUE.equals(f.getEstado()))
                .toList();

        model.addAttribute("pelicula", peliculaService.obtenerPorId(funcion.getPeliculaId()));
        model.addAttribute("funciones", funciones);
        model.addAttribute("productos", confiteriaService.listarPorSede(funcion.getSedeId()));
        model.addAttribute("funcionId", String.valueOf(funcionId));
        return "funciones/reservar_funcion";
    }

    @GetMapping("/mis-entradas")
    public String misEntradas(Model model) {
        model.addAttribute("reservas", List.of());
        return "funciones/mis_entradas";
    }
    
}
