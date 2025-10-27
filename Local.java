package Inmuebles;

/*
 * Author: Geovany A
 * Fecha y Versión: 26/10/2025 - Versión 2.0
 * Descripción: Clase abstracta para locales. Incluye el tipo de localización (interno o calle).
 */

public abstract class Local extends Inmueble {
    public enum Localizacion { INTERNO, CALLE }

    protected Localizacion localizacion;

    public Local(int idCatastral, int metrosCuadrados, String direccionPostal,
                 Localizacion localizacion) {
        super(idCatastral, metrosCuadrados, direccionPostal);
        this.localizacion = localizacion == null ? Localizacion.INTERNO : localizacion;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Localización: %s", localizacion);
    }
}
