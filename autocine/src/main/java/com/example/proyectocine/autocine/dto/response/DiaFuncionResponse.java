package com.example.proyectocine.autocine.dto.response;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Un día del selector de la programación de funciones (p. ej. "Hoy" / "12 Nov"). */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DiaFuncionResponse {

    private LocalDate fecha;
    private String etiqueta;
    private String texto;

}
