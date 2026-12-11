package com.example.proyectocine.autocine.model;

public enum TipoSala {
    SALA_2D("2D"),
    SALA_3D("3D"),
    IMAX("IMAX");

    private final String etiqueta;

    TipoSala(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    /** Texto para mostrar en las vistas (el nombre del enum sigue siendo lo que se guarda en BD). */
    public String getEtiqueta() {
        return etiqueta;
    }
}
