package Inmuebles;

/*
 * Author: Geovany A
 * Fecha y Versión: 26/10/2025 - Versión 2.0
 * Descripción: Clase raíz para cualquier inmueble. Define datos comunes y una plantilla para calcular el valor de compra.
 */

public abstract class Inmueble {
    // ================== Atributos base ==================
    protected int idCatastral;        // Identificador inmobiliario (entero)
    protected int metrosCuadrados;    // Área en m² (entero)
    protected String direccionPostal; // Dirección (String)

    // Valor calculado según el tipo concreto (área * tarifa)
    protected double valorCompra;

    // ================== Constructor ==================
    public Inmueble(int idCatastral, int metrosCuadrados, String direccionPostal) {
        this.idCatastral = idCatastral;
        this.metrosCuadrados = Math.max(0, metrosCuadrados);
        this.direccionPostal = direccionPostal == null ? "" : direccionPostal.trim();
    }

    // ================== Lógica común ==================
    /** Calcula y guarda el valor de compra usando la tarifa específica del tipo. */
    public final void calcularValorCompra() {
        this.valorCompra = metrosCuadrados * getTarifaPorMetro();
    }

    /** Cada subclase define su tarifa por metro cuadrado. */
    protected abstract int getTarifaPorMetro();

    // ================== Utilitarios ==================
    public int getIdCatastral() { return idCatastral; }
    public int getMetrosCuadrados() { return metrosCuadrados; }
    public String getDireccionPostal() { return direccionPostal; }
    public double getValorCompra() { return valorCompra; }

    @Override
    public String toString() {
        return String.format("ID: %d | Área: %d m² | Dirección: %s | Valor: $%.2f",
                idCatastral, metrosCuadrados, direccionPostal, valorCompra);
    }
}
