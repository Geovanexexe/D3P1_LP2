package Inmuebles;

/*
 * Author: Geovany A
 * Fecha y Versión: 26/10/2025 - Versión 2.0
 * Descripción: Casa urbana independiente (no pertenece a conjunto).
 */

public class CasaIndependiente extends CasaUrbana {
    private static final int TARIFA_M2 = 400;

    public CasaIndependiente(int idCatastral, int metrosCuadrados, String direccionPostal,
                             int habitaciones, int banos, int pisos) {
        super(idCatastral, metrosCuadrados, direccionPostal, habitaciones, banos, pisos);
    }

    @Override
    protected int getTarifaPorMetro() { return TARIFA_M2; }

    @Override
    public String toString() {
        return "\n[ CASA INDEPENDIENTE ] " + super.toString();
    }
}
