package com.example.proyectocine.autocine.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor 
public class FuncionResponse {
    
    private Long id;
    private LocalDateTime fechaHora;
    private BigDecimal precio;
    private Boolean estado;
    private Long peliculaId;
    private String peliculaTitulo;
    private Long salaId;
    private String salaNombre;
    private Long sedeId;
    private String sedeNombre;

}
