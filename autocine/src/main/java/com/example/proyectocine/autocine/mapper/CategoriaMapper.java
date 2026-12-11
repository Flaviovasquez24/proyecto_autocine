package com.example.proyectocine.autocine.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.proyectocine.autocine.dto.request.CategoriaRequest;
import com.example.proyectocine.autocine.dto.response.CategoriaResponse;
import com.example.proyectocine.autocine.model.Categoria;

@Component 
public class CategoriaMapper {

    public Categoria toEntity(CategoriaRequest request){
        return  Categoria.builder()
                .nombre(request.getNombre().trim())
                .descripcion(request.getDescripcion())
                .build();
    }

    public void updateEntity(Categoria categoria, CategoriaRequest request){
        categoria.setNombre(request.getNombre().trim());
        categoria.setDescripcion(request.getDescripcion());
    }

    public CategoriaResponse toResponse(Categoria categoria){
        return CategoriaResponse.builder()
                .id(categoria.getId())
                .nombre(categoria.getNombre())
                .descripcion(categoria.getDescripcion())
                .build();
    }

    public List<CategoriaResponse> toResponseList(List<Categoria> categorias){
        return categorias.stream().map(this::toResponse).toList();
    }

    
}
