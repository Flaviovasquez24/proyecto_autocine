package com.example.proyectocine.autocine.mapper;

import com.example.proyectocine.autocine.dto.request.SedeRequest;
import com.example.proyectocine.autocine.dto.response.SedeResponse;
import com.example.proyectocine.autocine.model.Sede;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SedeMapper {

    public Sede toEntity(SedeRequest request) {
        return Sede.builder()
                .nombre(request.getNombre().trim())
                .direccion(request.getDireccion())
                .ciudad(request.getCiudad())
                .telefono(request.getTelefono())
                .estado(request.getEstado() != null ? request.getEstado() : true)
                .build();
    }

    public void updateEntity(Sede sede, SedeRequest request) {
        sede.setNombre(request.getNombre().trim());
        sede.setDireccion(request.getDireccion());
        sede.setCiudad(request.getCiudad());
        sede.setTelefono(request.getTelefono());
        if (request.getEstado() != null) {
            sede.setEstado(request.getEstado());
        }
    }

    public SedeResponse toResponse(Sede sede) {
        return SedeResponse.builder()
                .id(sede.getId())
                .nombre(sede.getNombre())
                .direccion(sede.getDireccion())
                .ciudad(sede.getCiudad())
                .telefono(sede.getTelefono())
                .estado(sede.getEstado())
                .build();
    }

    public List<SedeResponse> toResponseList(List<Sede> sedes) {
        return sedes.stream().map(this::toResponse).toList();
    }
}