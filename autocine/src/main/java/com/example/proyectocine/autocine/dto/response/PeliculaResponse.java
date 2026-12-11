package com.example.proyectocine.autocine.dto.response;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor 
public class PeliculaResponse {

    private Long id;
    private String titulo;
    private String sinopsis;
    private Integer duracionMin;
    private String clasificacion;
    private LocalDate fechaEstreno;
    private String imagenUrl;
    private Boolean estado;
    private Long categoriaId;
    private String categoriaNombre;
    
}
