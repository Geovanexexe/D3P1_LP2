package Inmuebles;

/*
 * Author: Geovany A
 * Fecha y Versión: 26/10/2025 - Versión 2.0
 * Descripción: Base para casas urbanas. Se especializa en conjunto cerrado e independiente.
 */

public abstract class CasaUrbana extends Casa {
    public CasaUrbana(int idCatastral, int metrosCuadrados, String direccionPostal,
                      int habitaciones, int banos, int pisos) {
        super(idCatastral, metrosCuadrados, direccionPostal, habitaciones, banos, pisos);
    }
}
