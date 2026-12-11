package com.example.proyectocine.autocine.service;

import com.example.proyectocine.autocine.dto.request.RegisterRequest;

public interface AuthService {

    void register(RegisterRequest request);
}