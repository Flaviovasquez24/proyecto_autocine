package com.example.proyectocine.autocine.model;

import java.math.BigDecimal;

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
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
@Entity 
@Table (name = "confiteria")
public class Confiteria {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 100)
    private String nombre;

    @Column (length = 255)
    private String descripcion;

    @Column (nullable = false, precision = 8, scale = 2)
    private BigDecimal precio;

    @Column (nullable = false)
    private Integer stock;

    @Column (length = 50)
    private String tipo;

    @Builder .Default
    @Column (nullable = false)
    private Boolean estado = true;

    @ManyToOne (fetch = FetchType.LAZY, optional = false)
    @JoinColumn (name = "sede_id", nullable = false)
    private Sede sede;
    
}
