package Inmuebles;

/*
 * Author: Geovany A
 * Fecha y Versión: 26/10/2025 - Versión 2.0
 * Descripción: Local comercial con referencia al centro comercial donde opera.
 */

public class LocalComercial extends Local {
    private static final int TARIFA_M2 = 400;
    private String centroComercial;

    public LocalComercial(int idCatastral, int metrosCuadrados, String direccionPostal,
                          Localizacion localizacion, String centroComercial) {
        super(idCatastral, metrosCuadrados, direccionPostal, localizacion);
        this.centroComercial = centroComercial == null ? "" : centroComercial.trim();
    }

    @Override
    protected int getTarifaPorMetro() { return TARIFA_M2; }

    @Override
    public String toString() {
        return "\n[ LOCAL COMERCIAL ] " + super.toString() +
               (centroComercial.isEmpty() ? "" : String.format(" | CC: %s", centroComercial));
    }
}
