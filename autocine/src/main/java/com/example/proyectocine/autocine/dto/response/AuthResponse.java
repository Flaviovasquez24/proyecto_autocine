package com.example.proyectocine.autocine.dto.response;

import com.example.proyectocine.autocine.model.Rol;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@Builder 
@NoArgsConstructor 
@AllArgsConstructor 
public class AuthResponse {

    private String token;

    @Builder .Default
    private String tipo = "Bearer";

    private Long usuarioId;
    private String nombre;
    private String email;
    private Rol rol;

    
}
