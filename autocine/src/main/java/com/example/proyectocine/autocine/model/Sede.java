package com.example.proyectocine.autocine.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Entity 
@Table (name = "sedes")
@Builder 
public class Sede {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 100)
    private String nombre;

    @Column (nullable = false, length = 200)
    private String direccion;

    @Column (nullable = false, length = 80)
    private String ciudad;

    @Column (length = 20)
    private String telefono;

    @Builder .Default
    @Column (nullable = false)
    private Boolean estado = true;

    @Builder .Default
    @OneToMany (mappedBy = "sede")
    private List<Sala> salas = new ArrayList<>();

    @Builder .Default
    @OneToMany (mappedBy = "sede")
    private List<Confiteria> productos = new ArrayList<>();
    
}
