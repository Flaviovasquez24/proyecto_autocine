package com.example.proyectocine.autocine.service.impl;

import com.example.proyectocine.autocine.dto.request.SalaRequest;
import com.example.proyectocine.autocine.dto.response.SalaResponse;
import com.example.proyectocine.autocine.exception.BadRequestException;
import com.example.proyectocine.autocine.exception.ResourceNotFoundException;
import com.example.proyectocine.autocine.mapper.SalaMapper;
import com.example.proyectocine.autocine.model.Sala;
import com.example.proyectocine.autocine.model.Sede;
import com.example.proyectocine.autocine.repository.FuncionRepository;
import com.example.proyectocine.autocine.repository.SalaRepository;
import com.example.proyectocine.autocine.repository.SedeRepository;
import com.example.proyectocine.autocine.service.SalaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SalaServiceImpl implements SalaService {

    private final SalaRepository salaRepository;
    private final SedeRepository sedeRepository;
    private final FuncionRepository funcionRepository;
    private final SalaMapper salaMapper;

    @Override
    @Transactional(readOnly = true)
    public List<SalaResponse> listar() {
        return salaMapper.toResponseList(salaRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<SalaResponse> listarPorSede(Long sedeId) {
        return salaMapper.toResponseList(salaRepository.findBySedeId(sedeId));
    }

    @Override
    @Transactional(readOnly = true)
    public SalaResponse obtenerPorId(Long id) {
        return salaMapper.toResponse(buscar(id));
    }

    @Override
    @Transactional
    public SalaResponse crear(SalaRequest request) {
        Sede sede = buscarSede(request.getSedeId());
        String nombre = request.getNombre().trim();
        if (salaRepository.existsByNombreIgnoreCaseAndSedeId(nombre, sede.getId())) {
            throw new BadRequestException("Ya existe una sala con el nombre '" + nombre + "' en esta sede");
        }
        validarFrecuencia(sede.getId(), request.getFrecuenciaFm(), null);
        Sala sala = salaRepository.save(salaMapper.toEntity(request, sede));
        return salaMapper.toResponse(sala);
    }

    @Override
    @Transactional
    public SalaResponse actualizar(Long id, SalaRequest request) {
        Sala sala = buscar(id);
        Sede sede = buscarSede(request.getSedeId());
        String nombre = request.getNombre().trim();

        boolean cambio = !sala.getNombre().equalsIgnoreCase(nombre)
                || !sala.getSede().getId().equals(sede.getId());
        if (cambio && salaRepository.existsByNombreIgnoreCaseAndSedeId(nombre, sede.getId())) {
            throw new BadRequestException("Ya existe una sala con el nombre '" + nombre + "' en esta sede");
        }

        validarFrecuencia(sede.getId(), request.getFrecuenciaFm(), id);

        salaMapper.updateEntity(sala, request, sede);
        return salaMapper.toResponse(salaRepository.save(sala));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Sala sala = buscar(id);
        if (funcionRepository.existsBySalaId(id)) {
            throw new BadRequestException("No se puede eliminar la sala porque tiene funciones programadas");
        }
        salaRepository.delete(sala);
    }

    /** Dos pantallas de la misma sede no pueden compartir frecuencia FM. */
    private void validarFrecuencia(Long sedeId, BigDecimal fm, Long idActual) {
        if (fm == null) {
            return;
        }
        boolean repetida = salaRepository.findBySedeId(sedeId).stream()
                .filter(s -> !s.getId().equals(idActual))
                .anyMatch(s -> s.getFrecuenciaFm() != null && s.getFrecuenciaFm().compareTo(fm) == 0);
        if (repetida) {
            throw new BadRequestException("Esa frecuencia FM ya está en uso por otra pantalla de la sede");
        }
    }

    private Sala buscar(Long id) {
        return salaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sala", id));
    }

    private Sede buscarSede(Long id) {
        return sedeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sede", id));
    }
}
