package com.example.proyectocine.autocine.dto.request;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeliculaRequest {

    @NotBlank (message = "El titulo es obligatorio")
    @Size (max = 150, message = "El titulo no puede superar los 150 caracteres")
    private String titulo;

    private String sinopsis;

    @NotNull (message = "la duracion es obligatorio")
    @Min (value = 1, message = "La duracion debe ser mayor a 0 minutos")
    private Integer duracionMin;

    @Size (max = 20, message = "La clasificacion no puede superer los 20 caracteres")
    private String clasificacion;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaEstreno;

    private String imagenUrl;

    private Boolean estado;

    @NotNull (message = "La categoria es obligatorio")
    private Long categoriaId;

}
