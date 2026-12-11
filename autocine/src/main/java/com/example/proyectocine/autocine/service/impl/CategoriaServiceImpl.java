package com.example.proyectocine.autocine.service.impl;

import com.example.proyectocine.autocine.dto.request.CategoriaRequest;
import com.example.proyectocine.autocine.dto.response.CategoriaResponse;
import com.example.proyectocine.autocine.exception.BadRequestException;
import com.example.proyectocine.autocine.exception.ResourceNotFoundException;
import com.example.proyectocine.autocine.mapper.CategoriaMapper;
import com.example.proyectocine.autocine.model.Categoria;
import com.example.proyectocine.autocine.repository.CategoriaRepository;
import com.example.proyectocine.autocine.repository.PeliculaRepository;
import com.example.proyectocine.autocine.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final PeliculaRepository peliculaRepository;
    private final CategoriaMapper categoriaMapper;

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaResponse> listar() {
        return categoriaMapper.toResponseList(categoriaRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public CategoriaResponse obtenerPorId(Long id) {
        return categoriaMapper.toResponse(buscar(id));
    }

    @Override
    @Transactional
    public CategoriaResponse crear(CategoriaRequest request) {
        if (categoriaRepository.existsByNombreIgnoreCase(request.getNombre().trim())) {
            throw new BadRequestException("Ya existe una categoría con el nombre: " + request.getNombre());
        }
        Categoria categoria = categoriaRepository.save(categoriaMapper.toEntity(request));
        return categoriaMapper.toResponse(categoria);
    }

    @Override
    @Transactional
    public CategoriaResponse actualizar(Long id, CategoriaRequest request) {
        Categoria categoria = buscar(id);
        if (categoriaRepository.existsByNombreIgnoreCaseAndIdNot(request.getNombre().trim(), id)) {
            throw new BadRequestException("Ya existe una categoría con el nombre: " + request.getNombre());
        }
        categoriaMapper.updateEntity(categoria, request);
        return categoriaMapper.toResponse(categoriaRepository.save(categoria));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Categoria categoria = buscar(id);
        if (peliculaRepository.existsByCategoriaId(id)) {
            throw new BadRequestException("No se puede eliminar la categoría porque tiene películas asociadas");
        }
        categoriaRepository.delete(categoria);
    }

    private Categoria buscar(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría", id));
    }
}