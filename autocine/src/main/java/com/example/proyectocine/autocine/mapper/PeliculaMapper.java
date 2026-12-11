package com.example.proyectocine.autocine.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.proyectocine.autocine.dto.request.PeliculaRequest;
import com.example.proyectocine.autocine.dto.response.PeliculaResponse;
import com.example.proyectocine.autocine.model.Categoria;
import com.example.proyectocine.autocine.model.Pelicula;

@Component 
public class PeliculaMapper {
    
    public Pelicula toEntity(PeliculaRequest request, Categoria categoria){
        return Pelicula.builder()
                .titulo(request.getTitulo().trim())
                .sinopsis(request.getSinopsis())
                .duracionMin(request.getDuracionMin())
                .clasificacion(request.getClasificacion())
                .fechaEstreno(request.getFechaEstreno())
                .imagenUrl(request.getImagenUrl())
                .estado(request.getEstado() != null ? request.getEstado() : true)
                .categoria(categoria)
                .build();
    }

    public  void updateEntity(Pelicula pelicula, PeliculaRequest request, Categoria categoria){
        pelicula.setTitulo(request.getTitulo().trim());
        pelicula.setSinopsis(request.getSinopsis());
        pelicula.setDuracionMin(request.getDuracionMin());
        pelicula.setClasificacion(request.getClasificacion());
        pelicula.setFechaEstreno(request.getFechaEstreno());
        pelicula.setImagenUrl(request.getImagenUrl());

        if(request.getEstado() != null){
            pelicula.setEstado(request.getEstado());
        }

        pelicula.setCategoria(categoria);
    }

    public  PeliculaResponse toResponse(Pelicula pelicula){
        return PeliculaResponse.builder()
                .id(pelicula.getId())
                .titulo(pelicula.getTitulo())
                .sinopsis(pelicula.getSinopsis())
                .duracionMin(pelicula.getDuracionMin())
                .clasificacion(pelicula.getClasificacion())
                .fechaEstreno(pelicula.getFechaEstreno())
                .imagenUrl(pelicula.getImagenUrl())
                .estado(pelicula.getEstado())
                .categoriaId(pelicula.getCategoria().getId())
                .categoriaNombre(pelicula.getCategoria().getNombre())
                .build();
    }

    public List<PeliculaResponse> toResponseList(List<Pelicula> peliculas){
        return peliculas.stream().map(this::toResponse).toList();
    }
}
