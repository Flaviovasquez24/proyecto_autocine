package com.example.proyectocine.autocine.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.proyectocine.autocine.model.Sede;

public interface  SedeRepository extends JpaRepository<Sede, Long>{

    List<Sede> findByEstadoTrue();
    List<Sede> findByCiudadIgnoreCase(String ciudad);
    boolean existsByNombreIgnoreCase(String nombre);

}
