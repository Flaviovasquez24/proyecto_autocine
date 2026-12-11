package com.example.proyectocine.autocine.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class CategoriaRequest {

    @NotBlank (message = "El nombre es obligatorio")
    @Size (max = 80, message = "El nombre no puede superar lo 80 caracteres")
    private String nombre;

    @Size (max = 255, message = "La descripcion no puede superar los 255 caracteres")
    private String descripcion;
    
}
