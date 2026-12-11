package com.example.proyectocine.autocine.service;

import com.example.proyectocine.autocine.dto.request.CategoriaRequest;
import com.example.proyectocine.autocine.dto.response.CategoriaResponse;

import java.util.List;

public interface CategoriaService {

    List<CategoriaResponse> listar();

    CategoriaResponse obtenerPorId(Long id);

    CategoriaResponse crear(CategoriaRequest request);

    CategoriaResponse actualizar(Long id, CategoriaRequest request);

    void eliminar(Long id);
}