package com.example.proyectocine.autocine.service.impl;

import com.example.proyectocine.autocine.dto.request.PeliculaRequest;
import com.example.proyectocine.autocine.dto.response.PeliculaResponse;
import com.example.proyectocine.autocine.exception.BadRequestException;
import com.example.proyectocine.autocine.exception.ResourceNotFoundException;
import com.example.proyectocine.autocine.mapper.PeliculaMapper;
import com.example.proyectocine.autocine.model.Categoria;
import com.example.proyectocine.autocine.model.Pelicula;
import com.example.proyectocine.autocine.repository.CategoriaRepository;
import com.example.proyectocine.autocine.repository.FuncionRepository;
import com.example.proyectocine.autocine.repository.PeliculaRepository;
import com.example.proyectocine.autocine.service.PeliculaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PeliculaServiceImpl implements PeliculaService {

    private final PeliculaRepository peliculaRepository;
    private final CategoriaRepository categoriaRepository;
    private final FuncionRepository funcionRepository;
    private final PeliculaMapper peliculaMapper;

    @Override
    @Transactional(readOnly = true)
    public List<PeliculaResponse> listar() {
        return peliculaMapper.toResponseList(peliculaRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PeliculaResponse> listarPorCategoria(Long categoriaId) {
        return peliculaMapper.toResponseList(peliculaRepository.findByCategoriaId(categoriaId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PeliculaResponse> buscarPorTitulo(String titulo) {
        return peliculaMapper.toResponseList(peliculaRepository.findByTituloContainingIgnoreCase(titulo));
    }

    @Override
    @Transactional(readOnly = true)
    public PeliculaResponse obtenerPorId(Long id) {
        return peliculaMapper.toResponse(buscar(id));
    }

    @Override
    @Transactional
    public PeliculaResponse crear(PeliculaRequest request) {
        Categoria categoria = buscarCategoria(request.getCategoriaId());
        Pelicula pelicula = peliculaRepository.save(peliculaMapper.toEntity(request, categoria));
        return peliculaMapper.toResponse(pelicula);
    }

    @Override
    @Transactional
    public PeliculaResponse actualizar(Long id, PeliculaRequest request) {
        Pelicula pelicula = buscar(id);
        Categoria categoria = buscarCategoria(request.getCategoriaId());
        peliculaMapper.updateEntity(pelicula, request, categoria);
        return peliculaMapper.toResponse(peliculaRepository.save(pelicula));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Pelicula pelicula = buscar(id);
        if (funcionRepository.existsByPeliculaId(id)) {
            throw new BadRequestException("No se puede eliminar la película porque tiene funciones programadas");
        }
        peliculaRepository.delete(pelicula);
    }

    private Pelicula buscar(Long id) {
        return peliculaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Película", id));
    }

    private Categoria buscarCategoria(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría", id));
    }
}