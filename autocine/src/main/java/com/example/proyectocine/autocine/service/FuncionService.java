package com.example.proyectocine.autocine.service;

import com.example.proyectocine.autocine.dto.request.FuncionRequest;
import com.example.proyectocine.autocine.dto.response.FuncionResponse;

import java.util.List;

public interface FuncionService {

    List<FuncionResponse> listar();

    List<FuncionResponse> listarPorPelicula(Long peliculaId);

    List<FuncionResponse> listarPorSala(Long salaId);

    FuncionResponse obtenerPorId(Long id);

    FuncionResponse crear(FuncionRequest request);

    FuncionResponse actualizar(Long id, FuncionRequest request);

    /** Bloquea o desbloquea una función (invierte su estado) y devuelve el resultado. */
    FuncionResponse alternarEstado(Long id);

    void eliminar(Long id);
}
