package Inmuebles;

/*
 * Author: Geovany A
 * Fecha y Versión: 26/10/2025 - Versión 2.0
 * Descripción: Casa urbana ubicada en conjunto cerrado. Controla administración y áreas comunes.
 */

public class CasaConjuntoCerrado extends CasaUrbana {
    private static final int TARIFA_M2 = 350;
    private double valorAdministracion;
    private boolean incluyeAreasComunes; // piscinas, canchas, etc.

    public CasaConjuntoCerrado(int idCatastral, int metrosCuadrados, String direccionPostal,
                               int habitaciones, int banos, int pisos,
                               double valorAdministracion, boolean incluyeAreasComunes) {
        super(idCatastral, metrosCuadrados, direccionPostal, habitaciones, banos, pisos);
        this.valorAdministracion = Math.max(0, valorAdministracion);
        this.incluyeAreasComunes = incluyeAreasComunes;
    }

    @Override
    protected int getTarifaPorMetro() { return TARIFA_M2; }

    @Override
    public String toString() {
        return "\n[ CASA CONJUNTO CERRADO ] " + super.toString() +
               String.format(" | Adm: $%.2f | Áreas comunes: %s",
                             valorAdministracion, incluyeAreasComunes ? "Sí" : "No");
    }
}
