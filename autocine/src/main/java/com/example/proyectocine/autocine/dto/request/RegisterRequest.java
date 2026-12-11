package com.example.proyectocine.autocine.dto.request;

import com.example.proyectocine.autocine.model.Rol;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class RegisterRequest {

    @NotBlank (message = "El nombre es obligatorio")
    @Size (max = 100, message = "El nombre no puede superar los 100 caracteres")
    private String nombre;

    @NotBlank (message = "El email es obligatorio")
    @Email (message = "El email no tiene formato valido")
    @Size (max = 120, message = "El email no puede superar los 120 caracteres")
    private String email;

    @NotBlank (message = "La contraseña es obligatorio")
    @Size (min = 8, max = 60, message = "La contraseña debe tener entre 8 y 60 caracteres")
    private String password;

    private Rol rol;
    
}
