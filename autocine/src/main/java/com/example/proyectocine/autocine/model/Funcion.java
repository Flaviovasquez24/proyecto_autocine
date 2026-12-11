package com.example.proyectocine.autocine.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
@Builder 
@Entity 
@Table (name = "funciones")
public class Funcion {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;

    @Column (nullable = false, precision = 8, scale = 2)
    private BigDecimal precio;

    @Builder .Default
    @Column (nullable = false)
    private Boolean estado = true;

    @ManyToOne (fetch = FetchType.LAZY, optional = false)
    @JoinColumn (name = "pelicula_id", nullable = false)
    private Pelicula pelicula;

    @ManyToOne (fetch = FetchType.LAZY, optional = false)
    @JoinColumn (name = "sala_id", nullable = false)
    private Sala sala;
    
}
