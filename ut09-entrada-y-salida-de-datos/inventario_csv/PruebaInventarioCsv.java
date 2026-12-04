//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase PruebaInventarioCsv.java
//Programa principal: guarda el inventario en CSV, le añade líneas erróneas, lo vuelve a cargar y lo compara.

//Carpeta a la que pertenece
package inventario_csv;

//Importamos las clases que necesitamos
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Nombre de la clase
public class PruebaInventarioCsv {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Creamos el inventario con algunos productos
        Inventario inv = new Inventario();
        inv.anadir(new Producto("P03", "Teclado", 24.90, 12));
        inv.anadir(new Producto("P01", "Ratón", 9.50, 40));
        inv.anadir(new Producto("P02", "Monitor 24", 129.00, 3));
        inv.anadir(new Producto("P04", "Cable HDMI", 5.25, 2));

        Path csv = null; // Lo declaramos fuera del try para poder borrarlo en el finally
        try {
            // Guardamos en un fichero temporal y mostramos su contenido
            csv = Files.createTempFile("inventario", ".csv"); // Fichero temporal único
            inv.guardar(csv);
            System.out.println("--- Contenido de " + csv.getFileName() + " ---");
            for (String linea : Files.readAllLines(csv, StandardCharsets.UTF_8)) { // Leemos todo de una vez
                System.out.println(linea);
            }

            // Añadimos dos líneas erróneas al final (APPEND: sin borrar lo anterior)
            Files.write(csv, Arrays.asList("P05;Altavoz;doce;4", "P06;Webcam;30.00"),
                    StandardCharsets.UTF_8, StandardOpenOption.APPEND);

            // Cargamos el fichero en otro inventario
            System.out.println("\n--- Carga ---");
            List<Producto> antes = new ArrayList<>(inv.getProductos()); // Copia para comparar luego
            Inventario cargado = new Inventario();
            int malas = cargado.cargar(csv);
            System.out.println("Productos cargados: " + cargado.getProductos().size() + " | descartadas: " + malas);
            for (Producto p : cargado.getProductos()) {
                System.out.println("  " + p);
            }
            // equals de List compara elemento a elemento con el equals de Producto
            System.out.println("¿Lo cargado coincide con lo guardado? " + antes.equals(new ArrayList<>(cargado.getProductos())));

            // Mostramos el valor total y el bajo stock
            System.out.printf("%nValor total: %.2f €%n", cargado.valorTotal());
            System.out.println("Con menos de 5 unidades:");
            for (Producto p : cargado.bajoStock(5)) {
                System.out.println("  " + p);
            }

            // Si la carga falla, el inventario conserva lo que tenía
            System.out.println("\n--- Carga de un fichero que no existe ---");
            try {
                cargado.cargar(csv.resolveSibling("no-existe.csv"));
            } catch (IOException e) {
                System.out.println("Error de E/S: " + e.getClass().getSimpleName());
            }
            System.out.println("Productos que conserva: " + cargado.getProductos().size());

            // Un ; en el código rompería las columnas del CSV
            try {
                new Producto("P0;7", "Funda", 3.00, 10);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } catch (IOException e) {
            System.out.println("Error de E/S: " + e.getMessage());
        } finally {
            // Borramos el temporal pase lo que pase
            if (csv != null) {
                try {
                    Files.deleteIfExists(csv);
                } catch (IOException e) {
                    System.out.println("No se pudo borrar el temporal: " + e.getMessage());
                }
            }
        }
    }
}
