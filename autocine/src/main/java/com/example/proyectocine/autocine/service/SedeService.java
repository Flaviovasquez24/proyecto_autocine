package com.example.proyectocine.autocine.service;

import com.example.proyectocine.autocine.dto.request.SedeRequest;
import com.example.proyectocine.autocine.dto.response.SedeResponse;

import java.util.List;

public interface SedeService {

    List<SedeResponse> listar();

    SedeResponse obtenerPorId(Long id);

    SedeResponse crear(SedeRequest request);

    SedeResponse actualizar(Long id, SedeRequest request);

    void eliminar(Long id);
}