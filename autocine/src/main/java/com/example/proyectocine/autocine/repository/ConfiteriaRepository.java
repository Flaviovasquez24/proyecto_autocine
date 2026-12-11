package com.example.proyectocine.autocine.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.proyectocine.autocine.model.Confiteria;

public interface  ConfiteriaRepository extends JpaRepository<Confiteria, Long> {
    
    List<Confiteria> findBySedeId(Long sedeId);
    List<Confiteria> findByTipoIgnoreCase(String tipo);
    List<Confiteria> findByEstadoTrue();
    boolean existsBySedeId(Long sedeId);

}
