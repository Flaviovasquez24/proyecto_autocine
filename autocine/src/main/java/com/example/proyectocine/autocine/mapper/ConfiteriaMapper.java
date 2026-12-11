package com.example.proyectocine.autocine.mapper;

import com.example.proyectocine.autocine.dto.request.ConfiteriaRequest;
import com.example.proyectocine.autocine.dto.response.ConfiteriaResponse;
import com.example.proyectocine.autocine.model.Confiteria;
import com.example.proyectocine.autocine.model.Sede;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ConfiteriaMapper {

    public Confiteria toEntity(ConfiteriaRequest request, Sede sede) {
        return Confiteria.builder()
                .nombre(request.getNombre().trim())
                .descripcion(request.getDescripcion())
                .precio(request.getPrecio())
                .stock(request.getStock())
                .tipo(request.getTipo())
                .estado(request.getEstado() != null ? request.getEstado() : true)
                .sede(sede)
                .build();
    }

    public void updateEntity(Confiteria confiteria, ConfiteriaRequest request, Sede sede) {
        confiteria.setNombre(request.getNombre().trim());
        confiteria.setDescripcion(request.getDescripcion());
        confiteria.setPrecio(request.getPrecio());
        confiteria.setStock(request.getStock());
        confiteria.setTipo(request.getTipo());
        if (request.getEstado() != null) {
            confiteria.setEstado(request.getEstado());
        }
        confiteria.setSede(sede);
    }

    public ConfiteriaResponse toResponse(Confiteria confiteria) {
        return ConfiteriaResponse.builder()
                .id(confiteria.getId())
                .nombre(confiteria.getNombre())
                .descripcion(confiteria.getDescripcion())
                .precio(confiteria.getPrecio())
                .stock(confiteria.getStock())
                .tipo(confiteria.getTipo())
                .estado(confiteria.getEstado())
                .sedeId(confiteria.getSede().getId())
                .sedeNombre(confiteria.getSede().getNombre())
                .build();
    }

    public List<ConfiteriaResponse> toResponseList(List<Confiteria> productos) {
        return productos.stream().map(this::toResponse).toList();
    }
}