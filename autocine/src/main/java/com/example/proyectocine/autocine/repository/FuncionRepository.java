package com.example.proyectocine.autocine.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.proyectocine.autocine.model.Funcion;

public interface  FuncionRepository extends JpaRepository<Funcion, Long>{

    List<Funcion> findByPeliculaId(Long peliculaId);
    List<Funcion> findBySalaId(Long salaId);
    List<Funcion> findByFechaHoraBetween(LocalDateTime inicio, LocalDateTime fin);
    List<Funcion> findBySalaIdAndFechaHoraBetween(Long salaId, LocalDateTime inicio, LocalDateTime fin);
    boolean existsBySalaIdAndFechaHora(Long salaId, LocalDateTime fechaHora);
    boolean existsByPeliculaId(Long peliculaId);
    boolean existsBySalaId(Long salaId);
    
}
