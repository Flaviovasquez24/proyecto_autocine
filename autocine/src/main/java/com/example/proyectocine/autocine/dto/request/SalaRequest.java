package com.example.proyectocine.autocine.dto.request;

import com.example.proyectocine.autocine.model.TipoSala;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SalaRequest {

    @NotBlank (message = "El nombre es obligatorio")
    @Size (max = 50, message = "El nombre no debe superar los 50 caracteres")
    private String nombre;

    @NotNull (message = "La capacidad es obligatorio")
    @Min (value = 1, message = "La capacidad deber mayor a 0")
    private Integer capacidad;

    @NotNull (message = "El tipo de sala es obligatorio")
    private TipoSala tipo;

    @DecimalMin (value = "76.0", message = "La frecuencia FM debe estar entre 76.0 y 108.0")
    @DecimalMax (value = "108.0", message = "La frecuencia FM debe estar entre 76.0 y 108.0")
    @Digits (integer = 3, fraction = 1, message = "La frecuencia FM admite un solo decimal (p. ej. 98.5)")
    private BigDecimal frecuenciaFm;

    private Boolean estado;

    @NotNull (message = "La sede es obligatorio")
    private Long sedeId;
}
