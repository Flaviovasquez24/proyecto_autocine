package com.example.proyectocine.autocine.mapper;

import com.example.proyectocine.autocine.dto.request.FuncionRequest;
import com.example.proyectocine.autocine.dto.response.FuncionResponse;
import com.example.proyectocine.autocine.model.Funcion;
import com.example.proyectocine.autocine.model.Pelicula;
import com.example.proyectocine.autocine.model.Sala;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FuncionMapper {

    public Funcion toEntity(FuncionRequest request, Pelicula pelicula, Sala sala) {
        return Funcion.builder()
                .fechaHora(request.getFechaHora())
                .precio(request.getPrecio())
                .estado(request.getEstado() != null ? request.getEstado() : true)
                .pelicula(pelicula)
                .sala(sala)
                .build();
    }

    public void updateEntity(Funcion funcion, FuncionRequest request, Pelicula pelicula, Sala sala) {
        funcion.setFechaHora(request.getFechaHora());
        funcion.setPrecio(request.getPrecio());
        if (request.getEstado() != null) {
            funcion.setEstado(request.getEstado());
        }
        funcion.setPelicula(pelicula);
        funcion.setSala(sala);
    }

    public FuncionResponse toResponse(Funcion funcion) {
        return FuncionResponse.builder()
                .id(funcion.getId())
                .fechaHora(funcion.getFechaHora())
                .precio(funcion.getPrecio())
                .estado(funcion.getEstado())
                .peliculaId(funcion.getPelicula().getId())
                .peliculaTitulo(funcion.getPelicula().getTitulo())
                .salaId(funcion.getSala().getId())
                .salaNombre(funcion.getSala().getNombre())
                .sedeId(funcion.getSala().getSede().getId())
                .sedeNombre(funcion.getSala().getSede().getNombre())
                .build();
    }

    public List<FuncionResponse> toResponseList(List<Funcion> funciones) {
        return funciones.stream().map(this::toResponse).toList();
    }
}