package Inmuebles;

/*
 * Author: Geovany A
 * Fecha y Versión: 26/10/2025 - Versión 2.0
 * Descripción: Clase abstracta para departamentos. Todos pagan administración.
 */

public abstract class Departamento extends Vivienda {
    protected double cuotaAdministracion;

    public Departamento(int idCatastral, int metrosCuadrados, String direccionPostal,
                        int habitaciones, int banos, double cuotaAdministracion) {
        super(idCatastral, metrosCuadrados, direccionPostal, habitaciones, banos);
        this.cuotaAdministracion = Math.max(0, cuotaAdministracion);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Administración: $%.2f", cuotaAdministracion);
    }
}
