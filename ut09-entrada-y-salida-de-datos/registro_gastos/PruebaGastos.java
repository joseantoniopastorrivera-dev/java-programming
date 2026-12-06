//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase PruebaGastos.java
//Prueba el LibroGastos: guarda y vuelve a leer un CSV, aparta las líneas erróneas y suma por categoría.

//Carpeta a la que pertenece
package registro_gastos;

//Importamos las clases que necesitamos
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Map;

//Nombre de la clase
public class PruebaGastos {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;
        final double EPS = 1e-9;
        Path fichero = null;

        try {
            // Fichero temporal: no ensuciamos la carpeta del proyecto
            fichero = Files.createTempFile("gastos", ".csv");

            // Guardamos tres gastos
            System.out.println("---GUARDAR---");
            LibroGastos libro = new LibroGastos();
            libro.anadir(new Gasto(LocalDate.of(2026, 12, 1), Categoria.COMIDA, 12.5, "Menú del día"));
            libro.anadir(new Gasto(LocalDate.of(2026, 12, 2), Categoria.TRANSPORTE, 1.5, "Autobús"));
            libro.anadir(new Gasto(LocalDate.of(2026, 12, 3), Categoria.COMIDA, 30, "Compra semanal"));
            libro.guardar(fichero);
            for (String l : Files.readAllLines(fichero, StandardCharsets.UTF_8)) {
                System.out.println(l);
            }

            // Lo leemos otra vez: tiene que salir lo mismo
            LibroGastos leido = LibroGastos.cargar(fichero);
            if (leido.getGastos().size() != 3 || !leido.getErrores().isEmpty()) fallos++;
            if (!leido.getGastos().get(0).getConcepto().equals("Menú del día")) fallos++; // Tildes bien leídas en UTF-8
            if (Math.abs(leido.total() - 44) > EPS) fallos++;

            // Añadimos líneas con errores a mano
            System.out.println("\n---LÍNEAS CON ERRORES---");
            Files.write(fichero, Arrays.asList(
                    LibroGastos.CABECERA,
                    "2026-12-04;OCIO;8.00;Cine",
                    "2026-13-01;OCIO;5.00;Mes 13",
                    "2026-12-05;ROPA;20.00;Categoría que no existe",
                    "2026-12-05;FACTURAS;-3;Negativo",
                    "",
                    "2026-12-06;FACTURAS;45.90;Luz",
                    "faltan;campos"), StandardCharsets.UTF_8);
            LibroGastos conErrores = LibroGastos.cargar(fichero);
            for (String e : conErrores.getErrores()) {
                System.out.println(e);
            }
            if (conErrores.getGastos().size() != 2 || conErrores.getErrores().size() != 4) fallos++;

            // Totales por categoría
            Map<Categoria, Double> totales = conErrores.totalesPorCategoria();
            System.out.println("\nTotales: " + totales);
            if (Math.abs(totales.get(Categoria.FACTURAS) - 45.9) > EPS) fallos++;
            if (totales.containsKey(Categoria.COMIDA)) fallos++;
        } catch (IOException e) {
            System.out.println("Error de fichero: " + e.getMessage());
            fallos++;
        } finally {
            // finally se ejecuta siempre: borramos el temporal pase lo que pase
            if (fichero != null) {
                try {
                    Files.deleteIfExists(fichero);
                } catch (IOException e) {
                    System.out.println("No se pudo borrar el temporal");
                }
            }
        }

        // Gastos que no se podrían guardar y volver a leer igual
        String[] conceptos = {"uno;dos", "uno\ndos", "Chicle"};
        double[] importes = {3, 3, 0.004};
        for (int i = 0; i < conceptos.length; i++) {
            try {
                new Gasto(LocalDate.of(2026, 12, 6), Categoria.OCIO, importes[i], conceptos[i]);
                fallos++;
            } catch (IllegalArgumentException e) {
                System.out.println("Rechazado: " + e.getMessage());
            }
        }

        // La lista de gastos es de solo lectura
        try {
            new LibroGastos().getGastos().add(null);
            fallos++;
        } catch (UnsupportedOperationException e) {
            System.out.println("getGastos() es de solo lectura");
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
