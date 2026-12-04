//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase PruebaPreferencias.java
//Simula dos ejecuciones que comparten las preferencias, un fichero editado a mano con un error y la validación.

//Carpeta a la que pertenece
package preferencias_properties;

//Importamos las clases que necesitamos
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;

//Nombre de la clase
public class PruebaPreferencias {

    // Método main o puerta de entrada
    public static void main(String[] args) throws IOException {

        // Usamos un fichero dentro de una carpeta temporal
        Path fichero = Files.createTempDirectory("prefs").resolve("preferencias.properties");

        // Primera ejecución: no hay fichero, cambiamos valores y guardamos
        System.out.println("--- Primera ejecución (no hay fichero) ---");
        Preferencias p1 = new Preferencias();
        p1.cargar(fichero);
        System.out.println("Valores: " + p1);
        p1.setTema("oscuro");
        p1.setTamanoLetra(18);
        p1.setSonido(false);
        p1.guardar(fichero);
        System.out.println("Guardado. Contenido del fichero:");
        for (String linea : Files.readAllLines(fichero, StandardCharsets.UTF_8)) {
            // La segunda línea de la cabecera es la fecha: la ocultamos para que la salida no cambie cada día
            System.out.println("  " + (linea.startsWith("#") && !linea.contains("Preferencias") ? "#<fecha>" : linea));
        }

        // Segunda ejecución: leemos lo guardado
        System.out.println("\n--- Segunda ejecución (lee el fichero) ---");
        Preferencias p2 = new Preferencias();
        p2.cargar(fichero);
        System.out.println("Valores: " + p2); // Idioma por defecto; el resto, lo guardado

        // Estropeamos el fichero a mano
        System.out.println("\n--- Fichero editado a mano con un error ---");
        Files.write(fichero, Arrays.asList("letra=grande", "idioma=Español"), StandardCharsets.UTF_8, StandardOpenOption.APPEND);
        Preferencias p3 = new Preferencias();
        p3.cargar(fichero);
        System.out.println("Valores: " + p3 + " (letra e idioma mal escritos: se usan 14 y es)");

        // Probamos la validación y restablecer
        System.out.println("\n--- Validación y restablecer ---");
        try {
            p3.setTamanoLetra(100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            p3.setTema("rosa");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        p3.restablecer();
        System.out.println("Restablecido: " + p3);

        // Borramos el fichero y la carpeta temporal
        Files.deleteIfExists(fichero);
        Files.deleteIfExists(fichero.getParent());
    }
}
