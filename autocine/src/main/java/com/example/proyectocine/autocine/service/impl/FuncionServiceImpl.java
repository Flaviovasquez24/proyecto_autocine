package com.example.proyectocine.autocine.service.impl;

import com.example.proyectocine.autocine.dto.request.FuncionRequest;
import com.example.proyectocine.autocine.dto.response.FuncionResponse;
import com.example.proyectocine.autocine.exception.BadRequestException;
import com.example.proyectocine.autocine.exception.ResourceNotFoundException;
import com.example.proyectocine.autocine.mapper.FuncionMapper;
import com.example.proyectocine.autocine.model.Funcion;
import com.example.proyectocine.autocine.model.Pelicula;
import com.example.proyectocine.autocine.model.Sala;
import com.example.proyectocine.autocine.repository.FuncionRepository;
import com.example.proyectocine.autocine.repository.PeliculaRepository;
import com.example.proyectocine.autocine.repository.SalaRepository;
import com.example.proyectocine.autocine.service.FuncionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FuncionServiceImpl implements FuncionService {

    private final FuncionRepository funcionRepository;
    private final PeliculaRepository peliculaRepository;
    private final SalaRepository salaRepository;
    private final FuncionMapper funcionMapper;

    @Override
    @Transactional(readOnly = true)
    public List<FuncionResponse> listar() {
        return funcionMapper.toResponseList(funcionRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<FuncionResponse> listarPorPelicula(Long peliculaId) {
        return funcionMapper.toResponseList(funcionRepository.findByPeliculaId(peliculaId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<FuncionResponse> listarPorSala(Long salaId) {
        return funcionMapper.toResponseList(funcionRepository.findBySalaId(salaId));
    }

    @Override
    @Transactional(readOnly = true)
    public FuncionResponse obtenerPorId(Long id) {
        return funcionMapper.toResponse(buscar(id));
    }

    @Override
    @Transactional
    public FuncionResponse crear(FuncionRequest request) {
        Pelicula pelicula = buscarPelicula(request.getPeliculaId());
        Sala sala = buscarSala(request.getSalaId());

        if (funcionRepository.existsBySalaIdAndFechaHora(sala.getId(), request.getFechaHora())) {
            throw new BadRequestException("La sala ya tiene una función programada en esa fecha y hora");
        }

        Funcion funcion = funcionRepository.save(funcionMapper.toEntity(request, pelicula, sala));
        return funcionMapper.toResponse(funcion);
    }

    @Override
    @Transactional
    public FuncionResponse actualizar(Long id, FuncionRequest request) {
        Funcion funcion = buscar(id);
        Pelicula pelicula = buscarPelicula(request.getPeliculaId());
        Sala sala = buscarSala(request.getSalaId());

        boolean cambio = !funcion.getSala().getId().equals(sala.getId())
                || !funcion.getFechaHora().equals(request.getFechaHora());
        if (cambio && funcionRepository.existsBySalaIdAndFechaHora(sala.getId(), request.getFechaHora())) {
            throw new BadRequestException("La sala ya tiene una función programada en esa fecha y hora");
        }

        funcionMapper.updateEntity(funcion, request, pelicula, sala);
        return funcionMapper.toResponse(funcionRepository.save(funcion));
    }

    @Override
    @Transactional
    public FuncionResponse alternarEstado(Long id) {
        Funcion funcion = buscar(id);
        funcion.setEstado(!Boolean.TRUE.equals(funcion.getEstado()));
        return funcionMapper.toResponse(funcionRepository.save(funcion));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        funcionRepository.delete(buscar(id));
    }

    private Funcion buscar(Long id) {
        return funcionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Función", id));
    }

    private Pelicula buscarPelicula(Long id) {
        return peliculaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Película", id));
    }

    private Sala buscarSala(Long id) {
        return salaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sala", id));
    }
}
