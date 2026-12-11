package com.example.proyectocine.autocine.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Builder
@Entity
@Table (name = "salas")
public class Sala {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 50)
    private String nombre;

    @Column (nullable = false)
    private Integer capacidad;

    /** Frecuencia FM del audio de la pantalla (p. ej. 98.5). Opcional. */
    @Column (name = "frecuencia_fm", precision = 4, scale = 1)
    private BigDecimal frecuenciaFm;

    @Enumerated (EnumType.STRING)
    @Column (nullable = false, length = 20)
    private TipoSala tipo;

    @Builder .Default
    @Column (nullable = false)
    private Boolean estado = true;

    @ManyToOne (fetch = FetchType.LAZY, optional = false)
    @JoinColumn (name = "sede_id", nullable = false)
    private Sede sede;

    @Builder .Default
    @OneToMany (mappedBy = "sala")
    private List<Funcion> funciones = new ArrayList<>();
}
