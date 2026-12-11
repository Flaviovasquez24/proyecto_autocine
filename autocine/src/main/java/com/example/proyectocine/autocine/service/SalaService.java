package com.example.proyectocine.autocine.service;

import com.example.proyectocine.autocine.dto.request.SalaRequest;
import com.example.proyectocine.autocine.dto.response.SalaResponse;

import java.util.List;

public interface SalaService {

    List<SalaResponse> listar();

    List<SalaResponse> listarPorSede(Long sedeId);

    SalaResponse obtenerPorId(Long id);

    SalaResponse crear(SalaRequest request);

    SalaResponse actualizar(Long id, SalaRequest request);

    void eliminar(Long id);
}