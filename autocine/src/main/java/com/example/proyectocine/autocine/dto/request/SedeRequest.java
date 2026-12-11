package com.example.proyectocine.autocine.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class SedeRequest {

    @NotBlank (message = "El nombre es obligatorio")
    @Size (max = 100, message = "El nombre no puede superar los 100 caracteres")
    private String nombre;

    @NotBlank (message = "La direccion es obligatorio")
    @Size (max = 200, message = "La direccion no puede superar los 200 caracteres")
    private String direccion;

    @NotBlank (message = "La ciudad es obligatorio")
    @Size (max = 80, message = "La ciudad no puede superar los 80 caracteres")
    private String ciudad;
    
    @Size (max = 20, message = "El telefono no puede superar los 20 caracteres")
    private String telefono;

    private Boolean estado;
    
}
