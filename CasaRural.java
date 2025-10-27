package Inmuebles;

/*
 * Author: Geovany A
 * Fecha y Versión: 26/10/2025 - Versión 2.0
 * Descripción: Casa situada en zona rural. Incluye distancia a la capital y altitud.
 */

public class CasaRural extends Casa {
    private static final int TARIFA_M2 = 200;
    private final int distanciaCapitalKm;
    private final int altitudMsnm;

    public CasaRural(int idCatastral, int metrosCuadrados, String direccionPostal,
                     int habitaciones, int banos, int pisos,
                     int distanciaCapitalKm, int altitudMsnm) {
        super(idCatastral, metrosCuadrados, direccionPostal, habitaciones, banos, pisos);
        this.distanciaCapitalKm = Math.max(0, distanciaCapitalKm);
        this.altitudMsnm = Math.max(0, altitudMsnm);
    }

    @Override
    protected int getTarifaPorMetro() { return TARIFA_M2; }

    @Override
    public String toString() {
        return "\n[ CASA RURAL ] " + super.toString() +
               String.format(" | Distancia capital: %d km | Altitud: %d msnm",
                              distanciaCapitalKm, altitudMsnm);
    }
}
