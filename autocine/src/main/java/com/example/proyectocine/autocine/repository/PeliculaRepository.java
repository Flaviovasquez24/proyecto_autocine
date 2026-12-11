package com.example.proyectocine.autocine.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.proyectocine.autocine.model.Pelicula;

public interface  PeliculaRepository extends JpaRepository<Pelicula, Long>{

    List<Pelicula> findByEstadoTrue();
    List<Pelicula> findByCategoriaId(Long categoriaId);
    List<Pelicula> findByTituloContainingIgnoreCase(String titulo);
    boolean existsByCategoriaId(Long categoriaId);

    
}
