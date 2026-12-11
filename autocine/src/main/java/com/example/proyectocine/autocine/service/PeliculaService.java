package com.example.proyectocine.autocine.service;

import com.example.proyectocine.autocine.dto.request.PeliculaRequest;
import com.example.proyectocine.autocine.dto.response.PeliculaResponse;

import java.util.List;

public interface PeliculaService {

    List<PeliculaResponse> listar();

    List<PeliculaResponse> listarPorCategoria(Long categoriaId);

    List<PeliculaResponse> buscarPorTitulo(String titulo);

    PeliculaResponse obtenerPorId(Long id);

    PeliculaResponse crear(PeliculaRequest request);

    PeliculaResponse actualizar(Long id, PeliculaRequest request);

    void eliminar(Long id);
}