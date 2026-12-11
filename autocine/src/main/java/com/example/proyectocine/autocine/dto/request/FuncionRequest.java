package com.example.proyectocine.autocine.dto.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FuncionRequest {

    @NotNull (message = "La fecha y hora son obligatorios")
    @DateTimeFormat (iso = DateTimeFormat.ISO.DATE_TIME) // <input type="datetime-local">
    private LocalDateTime fechaHora;

    @NotNull (message = "El precio es obligatorio")
    @DecimalMin (value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    @Digits (integer = 6, fraction = 2, message = "El precio admite hasta 6 enteros y 2 decimales")
    private BigDecimal precio;

    private Boolean estado;

    @NotNull (message = "La pelicula es obligatorio")
    private Long peliculaId;

    @NotNull (message = "La sala es obligatorio")
    private Long salaId;

}
