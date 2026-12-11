package com.example.proyectocine.autocine.service;

import com.example.proyectocine.autocine.dto.request.ConfiteriaRequest;
import com.example.proyectocine.autocine.dto.response.ConfiteriaResponse;

import java.util.List;

public interface ConfiteriaService {

    List<ConfiteriaResponse> listar();

    List<ConfiteriaResponse> listarPorSede(Long sedeId);

    ConfiteriaResponse obtenerPorId(Long id);

    ConfiteriaResponse crear(ConfiteriaRequest request);

    ConfiteriaResponse actualizar(Long id, ConfiteriaRequest request);

    void eliminar(Long id);
}