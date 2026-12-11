package com.example.proyectocine.autocine.service.impl;

import com.example.proyectocine.autocine.dto.request.ConfiteriaRequest;
import com.example.proyectocine.autocine.dto.response.ConfiteriaResponse;
import com.example.proyectocine.autocine.exception.ResourceNotFoundException;
import com.example.proyectocine.autocine.mapper.ConfiteriaMapper;
import com.example.proyectocine.autocine.model.Confiteria;
import com.example.proyectocine.autocine.model.Sede;
import com.example.proyectocine.autocine.repository.ConfiteriaRepository;
import com.example.proyectocine.autocine.repository.SedeRepository;
import com.example.proyectocine.autocine.service.ConfiteriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConfiteriaServiceImpl implements ConfiteriaService {

    private final ConfiteriaRepository confiteriaRepository;
    private final SedeRepository sedeRepository;
    private final ConfiteriaMapper confiteriaMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ConfiteriaResponse> listar() {
        return confiteriaMapper.toResponseList(confiteriaRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConfiteriaResponse> listarPorSede(Long sedeId) {
        return confiteriaMapper.toResponseList(confiteriaRepository.findBySedeId(sedeId));
    }

    @Override
    @Transactional(readOnly = true)
    public ConfiteriaResponse obtenerPorId(Long id) {
        return confiteriaMapper.toResponse(buscar(id));
    }

    @Override
    @Transactional
    public ConfiteriaResponse crear(ConfiteriaRequest request) {
        Sede sede = buscarSede(request.getSedeId());
        Confiteria confiteria = confiteriaRepository.save(confiteriaMapper.toEntity(request, sede));
        return confiteriaMapper.toResponse(confiteria);
    }

    @Override
    @Transactional
    public ConfiteriaResponse actualizar(Long id, ConfiteriaRequest request) {
        Confiteria confiteria = buscar(id);
        Sede sede = buscarSede(request.getSedeId());
        confiteriaMapper.updateEntity(confiteria, request, sede);
        return confiteriaMapper.toResponse(confiteriaRepository.save(confiteria));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        confiteriaRepository.delete(buscar(id));
    }

    private Confiteria buscar(Long id) {
        return confiteriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto de confitería", id));
    }

    private Sede buscarSede(Long id) {
        return sedeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sede", id));
    }
}