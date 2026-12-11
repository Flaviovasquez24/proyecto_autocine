package com.example.proyectocine.autocine.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.proyectocine.autocine.model.Sala;

public interface  SalaRepository extends JpaRepository<Sala, Long>{

    List<Sala> findBySedeId(Long sedeId);
    List<Sala> findByEstadoTrue();
    boolean existsBySedeId(Long sedeId);
    boolean existsByNombreIgnoreCaseAndSedeId(String nombre, Long sedeId);

}
