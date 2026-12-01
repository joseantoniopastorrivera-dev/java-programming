//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase PruebaInformeVentas.java
//Comprueba que bucles y streams dan lo mismo, muestra el informe y prueba el caso sin ventas.

//Carpeta a la que pertenece
package informe_ventas_streams;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Nombre de la clase
public class PruebaInformeVentas {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos las ventas de ejemplo
        List<Venta> ventas = Arrays.asList(
                new Venta("Portátil", "Informática", 2, 650.00, 1),
                new Venta("Ratón", "Informática", 15, 9.90, 1),
                new Venta("Silla", "Mobiliario", 4, 89.00, 2),
                new Venta("Mesa", "Mobiliario", 1, 210.00, 2),
                new Venta("Monitor", "Informática", 3, 139.00, 3),
                new Venta("Lámpara", "Iluminación", 6, 24.50, 3),
                new Venta("Portátil", "Informática", 1, 650.00, 3),
                new Venta("Silla", "Mobiliario", 2, 89.00, 3));

        InformeVentas informe = new InformeVentas(ventas);

        // Comparamos bucle y stream
        System.out.println("--- Bucle frente a stream ---");
        System.out.printf("Total:      %.2f € / %.2f €%n", informe.totalBucle(), informe.totalStream());
        System.out.println("Categorías: " + informe.categoriasBucle() + " / " + informe.categoriasStream());
        System.out.println("¿Coinciden? " + (Math.abs(informe.totalBucle() - informe.totalStream()) < 0.001
                && informe.categoriasBucle().equals(informe.categoriasStream())));

        // Mostramos el informe
        System.out.println("\n--- Informe ---");
        System.out.println("Por categoría: " + informe.importePorCategoria());
        System.out.println("Top 3 productos: " + informe.topProductos(3));
        // ifPresent: solo ejecuta la acción si el Optional tiene valor
        informe.mejorMes().ifPresent(m -> System.out.println("Mejor mes: " + m));

        // Probamos un informe sin ventas
        System.out.println("\n--- Sin ventas ---");
        InformeVentas vacio = new InformeVentas(new ArrayList<>());
        System.out.println("Total: " + vacio.totalStream());
        // orElse: valor por defecto cuando el Optional está vacío (en vez de un null peligroso)
        System.out.println("Mejor mes: " + vacio.mejorMes().map(String::valueOf).orElse("ninguno"));
    }
}
