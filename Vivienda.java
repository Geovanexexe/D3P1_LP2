package Inmuebles;

/*
 * Author: Geovany A
 * Fecha y Versión: 26/10/2025 - Versión 2.0
 * Descripción: Clase intermedia para viviendas (casas y departamentos). Añade habitaciones y baños.
 */

public abstract class Vivienda extends Inmueble {
    protected int habitaciones;
    protected int banos;

    public Vivienda(int idCatastral, int metrosCuadrados, String direccionPostal,
                    int habitaciones, int banos) {
        super(idCatastral, metrosCuadrados, direccionPostal);
        this.habitaciones = Math.max(0, habitaciones);
        this.banos = Math.max(0, banos);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Habitaciones: %d | Baños: %d", habitaciones, banos);
    }
}
