package Inmuebles;

/*
 * Author: Geovany A
 * Fecha y Versión: 26/10/2025 - Versión 2.0
 * Descripción: Departamento familiar con tarifa propia por m².
 */

public class DepartamentoFamiliar extends Departamento {
    private static final int TARIFA_M2 = 300;

    public DepartamentoFamiliar(int idCatastral, int metrosCuadrados, String direccionPostal,
                                int habitaciones, int banos, double cuotaAdministracion) {
        super(idCatastral, metrosCuadrados, direccionPostal, habitaciones, banos, cuotaAdministracion);
    }

    @Override
    protected int getTarifaPorMetro() { return TARIFA_M2; }

    @Override
    public String toString() {
        return "\n[ DEPARTAMENTO FAMILIAR ] " + super.toString();
    }
}
