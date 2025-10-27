package Inmuebles;

/*
 * Author: Geovany A
 * Fecha y Versión: 26/10/2025 - Versión 2.0
 * Descripción: Clase ejecutable de demostración. Crea instancias, calcula valores y muestra resultados.
 */

public class DemoInmuebles {
    public static void main(String[] args) {
        // ====== Crear objetos de prueba (diseño distinto a la versión previa) ======
        CasaRural r1 = new CasaRural(1001, 110, "Vía a la Sierra Km 8", 4, 2, 2, 18, 2100);
        r1.calcularValorCompra();

        CasaConjuntoCerrado u1 = new CasaConjuntoCerrado(1002, 140, "Av. República 120 y La Prensa",
                3, 3, 2, 120.0, true);
        u1.calcularValorCompra();

        CasaIndependiente u2 = new CasaIndependiente(1003, 160, "Calle Los Nogales 55",
                4, 3, 2);
        u2.calcularValorCompra();

        ApartaEstudio a1 = new ApartaEstudio(2001, 45, "La Floresta 10-22", 75.0);
        a1.calcularValorCompra();

        DepartamentoFamiliar d1 = new DepartamentoFamiliar(2002, 95, "Av. Colón y 6 de Diciembre",
                3, 2, 110.5);
        d1.calcularValorCompra();

        LocalComercial lc = new LocalComercial(3001, 90, "Centro Histórico 110",
                Local.Localizacion.CALLE, "Galerías del Centro");
        lc.calcularValorCompra();

        Oficina of = new Oficina(3002, 80, "Av. Naciones Unidas 500",
                Local.Localizacion.INTERNO, true);
        of.calcularValorCompra();

        // ====== Mostrar resultados ======
        System.out.println(r1);
        System.out.println(u1);
        System.out.println(u2);
        System.out.println(a1);
        System.out.println(d1);
        System.out.println(lc);
        System.out.println(of);
    }
}
