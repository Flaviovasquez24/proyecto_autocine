package com.example.proyectocine.autocine.service.impl;

import com.example.proyectocine.autocine.exception.BadRequestException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.proyectocine.autocine.dto.request.RegisterRequest;
import com.example.proyectocine.autocine.model.Rol;
import com.example.proyectocine.autocine.model.Usuario;
import com.example.proyectocine.autocine.repository.UsuarioRepository;
import com.example.proyectocine.autocine.service.AuthService;

import lombok.RequiredArgsConstructor;


@Service 
@RequiredArgsConstructor 
public class AuthServiceImpl implements AuthService{

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;


    @Override
    @Transactional 
    public void register(RegisterRequest request) {
        String email = request.getEmail().trim();

        if (usuarioRepository.existsByEmail(email)){
            throw new BadRequestException("Error ya existe este correo, usa otro.");
        }

        //El usuario publico siempre crea usuarios con el User
        Usuario usuario = Usuario.builder()
                .nombre(request.getNombre().trim())
                .email(email)
                .password(passwordEncoder.encode(request.getPassword()))
                .rol(Rol.USER)
                .estado(true)
                .build();

        usuarioRepository.save(usuario);

    }
    
}
