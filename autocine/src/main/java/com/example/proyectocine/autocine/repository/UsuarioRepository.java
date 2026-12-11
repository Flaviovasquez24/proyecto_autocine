package com.example.proyectocine.autocine.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.proyectocine.autocine.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{

    Optional<Usuario> findByEmail(String email);
    boolean existsByEmail(String email);
    
}
