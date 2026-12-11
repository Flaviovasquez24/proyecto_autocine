package com.example.proyectocine.autocine.dto.response;

import java.math.BigDecimal;

import com.example.proyectocine.autocine.model.TipoSala;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SalaResponse {

    private Long id;
    private String nombre;
    private Integer capacidad;
    private TipoSala tipo;
    private BigDecimal frecuenciaFm;
    private Boolean estado;
    private Long sedeId;
    private String sedeNombre;

}
