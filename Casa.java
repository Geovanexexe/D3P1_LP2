package Inmuebles;

/*
 * Author: Geovany A
 * Fecha y Versión: 26/10/2025 - Versión 2.0
 * Descripción: Clase abstracta para casas. Añade número de pisos.
 */

public abstract class Casa extends Vivienda {
    protected int pisos;

    public Casa(int idCatastral, int metrosCuadrados, String direccionPostal,
                int habitaciones, int banos, int pisos) {
        super(idCatastral, metrosCuadrados, direccionPostal, habitaciones, banos);
        this.pisos = Math.max(1, pisos);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Pisos: %d", pisos);
    }
}
