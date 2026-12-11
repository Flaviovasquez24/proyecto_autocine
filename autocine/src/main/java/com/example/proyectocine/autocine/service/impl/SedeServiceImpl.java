package com.example.proyectocine.autocine.service.impl;

import com.example.proyectocine.autocine.dto.request.SedeRequest;
import com.example.proyectocine.autocine.dto.response.SedeResponse;
import com.example.proyectocine.autocine.exception.BadRequestException;
import com.example.proyectocine.autocine.exception.ResourceNotFoundException;
import com.example.proyectocine.autocine.mapper.SedeMapper;
import com.example.proyectocine.autocine.model.Sede;
import com.example.proyectocine.autocine.repository.ConfiteriaRepository;
import com.example.proyectocine.autocine.repository.SalaRepository;
import com.example.proyectocine.autocine.repository.SedeRepository;
import com.example.proyectocine.autocine.service.SedeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SedeServiceImpl implements SedeService {

    private final SedeRepository sedeRepository;
    private final SalaRepository salaRepository;
    private final ConfiteriaRepository confiteriaRepository;
    private final SedeMapper sedeMapper;

    @Override
    @Transactional(readOnly = true)
    public List<SedeResponse> listar() {
        return sedeMapper.toResponseList(sedeRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public SedeResponse obtenerPorId(Long id) {
        return sedeMapper.toResponse(buscar(id));
    }

    @Override
    @Transactional
    public SedeResponse crear(SedeRequest request) {
        if (sedeRepository.existsByNombreIgnoreCase(request.getNombre().trim())) {
            throw new BadRequestException("Ya existe una sede con el nombre: " + request.getNombre());
        }
        Sede sede = sedeRepository.save(sedeMapper.toEntity(request));
        return sedeMapper.toResponse(sede);
    }

    @Override
    @Transactional
    public SedeResponse actualizar(Long id, SedeRequest request) {
        Sede sede = buscar(id);
        String nuevoNombre = request.getNombre().trim();
        if (!sede.getNombre().equalsIgnoreCase(nuevoNombre)
                && sedeRepository.existsByNombreIgnoreCase(nuevoNombre)) {
            throw new BadRequestException("Ya existe una sede con el nombre: " + nuevoNombre);
        }
        sedeMapper.updateEntity(sede, request);
        return sedeMapper.toResponse(sedeRepository.save(sede));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Sede sede = buscar(id);
        if (salaRepository.existsBySedeId(id) || confiteriaRepository.existsBySedeId(id)) {
            throw new BadRequestException("No se puede eliminar la sede porque tiene salas o productos de confitería asociados");
        }
        sedeRepository.delete(sede);
    }

    private Sede buscar(Long id) {
        return sedeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sede", id));
    }
}