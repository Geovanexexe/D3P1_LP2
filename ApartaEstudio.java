package Inmuebles;

/*
 * Author: Geovany A
 * Fecha y Versión: 26/10/2025 - Versión 2.0
 * Descripción: Apartaestudio: por definición tiene una habitación. Tarifa por m² específica.
 */

public class ApartaEstudio extends Departamento {
    private static final int TARIFA_M2 = 200;

    public ApartaEstudio(int idCatastral, int metrosCuadrados, String direccionPostal,
                         double cuotaAdministracion) {
        super(idCatastral, metrosCuadrados, direccionPostal, 1, 1, cuotaAdministracion);
    }

    @Override
    protected int getTarifaPorMetro() { return TARIFA_M2; }

    @Override
    public String toString() {
        return "\n[ APARTAESTUDIO ] " + super.toString();
    }
}
