//Autor: JAPR
//Fecha: 01/Dic/2026
//Programa PruebaCarrito.java

package carrito_compra;

import java.math.BigDecimal;

public class PruebaCarrito {
    public static void main(String[] args) {
        System.out.println("--- Por qué BigDecimal ---");
        System.out.println("double:     0.1 + 0.2 = " + (0.1 + 0.2));
        System.out.println("BigDecimal: 0.1 + 0.2 = " + new BigDecimal("0.1").add(new BigDecimal("0.2")));

        Producto libro = new Producto("L1", "Libro de Java", "24.90", Iva.SUPERREDUCIDO);
        Producto raton = new Producto("R1", "Ratón", "9.99", Iva.GENERAL);
        Producto cafe = new Producto("C1", "Café molido", "3.35", Iva.REDUCIDO);

        Carrito c = new Carrito();
        c.anadir(libro, 1);
        c.anadir(raton, 2);
        c.anadir(cafe, 3);
        c.anadir(raton, 1); // Se suma a la línea del ratón
        System.out.println("\n--- Ticket ---");
        System.out.println(c.ticket());
        // Base: 24,90 + 29,97 + 10,05 = 64,92. IVA: 0,996 + 6,2937 + 1,005 = 8,2947 → 8,29. Total: 73,21
        System.out.println("¿Total exacto 73.21? " + c.total().equals(new BigDecimal("73.21")));
        System.out.println("Líneas: " + c.numeroLineas() + " (el ratón no se duplica)");

        System.out.println("\n--- Quitar y cupón ---");
        c.quitar("C1", 3); // Se queda a 0: desaparece la línea
        c.aplicarCupon("dam10");
        System.out.println(c.ticket());

        System.out.println("\n--- Errores ---");
        try {
            c.aplicarCupon("DAM10");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            c.quitar("R1", 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new Producto("X", "Gratis", "0", Iva.GENERAL);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new Carrito().aplicarCupon("REGALO");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
