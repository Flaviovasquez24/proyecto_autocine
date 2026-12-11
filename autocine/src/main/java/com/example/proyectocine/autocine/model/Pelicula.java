package com.example.proyectocine.autocine.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
@Entity 
@Table (name = "peliculas")
@Builder 
public class Pelicula {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 150)
    private String titulo;

    @Column (columnDefinition = "TEXT")
    private String sinopsis;

    @Column (name = "duracion_min", nullable = false)
    private Integer duracionMin;

    @Column (length = 20)
    private String clasificacion;

    @Column (name = "fecha_estreno")
    private LocalDate fechaEstreno;

    @Column (name = "imagen_url")
    private String imagenUrl;

    @Builder.Default
    @Column(nullable = false)
    private Boolean estado = true;

    @ManyToOne (fetch = FetchType.LAZY, optional = false)
    @JoinColumn (name = "categoria_id", nullable = false)
    private Categoria categoria;

    @Builder .Default
    @OneToMany (mappedBy = "pelicula")
    private List<Funcion> funciones = new ArrayList<>();
    
}
