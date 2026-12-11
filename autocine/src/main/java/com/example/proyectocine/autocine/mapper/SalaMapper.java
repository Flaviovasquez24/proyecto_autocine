package com.example.proyectocine.autocine.mapper;

import com.example.proyectocine.autocine.dto.request.SalaRequest;
import com.example.proyectocine.autocine.dto.response.SalaResponse;
import com.example.proyectocine.autocine.model.Sala;
import com.example.proyectocine.autocine.model.Sede;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SalaMapper {

    public Sala toEntity(SalaRequest request, Sede sede) {
        return Sala.builder()
                .nombre(request.getNombre().trim())
                .capacidad(request.getCapacidad())
                .tipo(request.getTipo())
                .frecuenciaFm(request.getFrecuenciaFm())
                .estado(request.getEstado() != null ? request.getEstado() : true)
                .sede(sede)
                .build();
    }

    public void updateEntity(Sala sala, SalaRequest request, Sede sede) {
        sala.setNombre(request.getNombre().trim());
        sala.setCapacidad(request.getCapacidad());
        sala.setTipo(request.getTipo());
        sala.setFrecuenciaFm(request.getFrecuenciaFm());
        if (request.getEstado() != null) {
            sala.setEstado(request.getEstado());
        }
        sala.setSede(sede);
    }

    public SalaResponse toResponse(Sala sala) {
        return SalaResponse.builder()
                .id(sala.getId())
                .nombre(sala.getNombre())
                .capacidad(sala.getCapacidad())
                .tipo(sala.getTipo())
                .frecuenciaFm(sala.getFrecuenciaFm())
                .estado(sala.getEstado())
                .sedeId(sala.getSede().getId())
                .sedeNombre(sala.getSede().getNombre())
                .build();
    }

    public List<SalaResponse> toResponseList(List<Sala> salas) {
        return salas.stream().map(this::toResponse).toList();
    }
}
