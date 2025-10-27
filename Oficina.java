package Inmuebles;

/*
 * Author: Geovany A
 * Fecha y Versión: 26/10/2025 - Versión 2.0
 * Descripción: Oficina: indica si pertenece al gobierno (pública) o no (privada).
 */

public class Oficina extends Local {
    private static final int TARIFA_M2 = 450;
    private boolean esGobierno;

    public Oficina(int idCatastral, int metrosCuadrados, String direccionPostal,
                   Localizacion localizacion, boolean esGobierno) {
        super(idCatastral, metrosCuadrados, direccionPostal, localizacion);
        this.esGobierno = esGobierno;
    }

    @Override
    protected int getTarifaPorMetro() { return TARIFA_M2; }

    @Override
    public String toString() {
        return "\n[ OFICINA ] " + super.toString() +
               String.format(" | Gobierno: %s", esGobierno ? "Sí" : "No");
    }
}
