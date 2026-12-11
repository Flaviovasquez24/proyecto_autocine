package com.example.proyectocine.autocine.dto.request;

import java.math.BigDecimal;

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
@NoArgsConstructor 
@AllArgsConstructor 
public class ConfiteriaRequest {

    @NotBlank (message = "El nombre es obligatorio")
    @Size (max = 100, message = "El nombre no puede superar los 100 caracteres")
    private String nombre;

    @Size (max = 255, message = "La descripcion no puede superar los 255 caracteres")
    private String descripcion;

    @NotNull (message = "El precio es obligatorio")
    @DecimalMin (value = "0.0", inclusive = false, message = " EL precio de ser mayor a 0")
    @Digits (integer = 6, fraction = 2, message = "El precio admite hasta 6 enteros y 2 decimales")
    protected BigDecimal precio;

    @NotNull (message = "El stock es obligatorio")
    @Min (value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    @Size (max = 50, message = "El tipo no puede superar los 50 caracteres")
    private String tipo;

    private Boolean estado;

    @NotNull (message = "La sede es obligatorio")
    private Long sedeId;
    
}
