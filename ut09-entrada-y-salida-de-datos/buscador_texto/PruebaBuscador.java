//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase PruebaBuscador.java
//Crea una carpeta de apuntes de prueba, busca en ella con y sin mayúsculas y luego la borra.

//Carpeta a la que pertenece
package buscador_texto;

//Importamos las clases que necesitamos
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

//Nombre de la clase
public class PruebaBuscador {

    // Método que escribe un fichero creando antes sus carpetas
    private static void escribir(Path f, String... lineas) throws IOException {
        Files.createDirectories(f.getParent());
        Files.write(f, Arrays.asList(lineas), StandardCharsets.UTF_8);
    }

    // Método main o puerta de entrada
    public static void main(String[] args) throws IOException {

        // Creamos la carpeta temporal con los ficheros de prueba
        Path base = Files.createTempDirectory("apuntes");
        escribir(base.resolve("ut07/mapas.txt"),
                "Un HashMap guarda pares clave-valor.",
                "TreeMap ordena por clave; el mapa ordenado usa la clave.");
        escribir(base.resolve("ut07/listas.txt"), "ArrayList y LinkedList no tienen clave.");
        escribir(base.resolve("ut09/ficheros.txt"), "Files.walk recorre carpetas.", "Sin coincidencias aquí.");
        escribir(base.resolve("ut09/codigo.java"), "// clave en un .java: no se mira");
        // Fichero con un byte que no es UTF-8 válido (0xFF)
        Files.write(base.resolve("ut09/roto.txt"), new byte[] {'c', 'l', 'a', 'v', 'e', (byte) 0xFF});

        // Buscamos "clave" distinguiendo mayúsculas
        BuscadorTexto b = new BuscadorTexto();
        List<Coincidencia> r = b.buscar(base, "clave", false);
        System.out.println("--- \"clave\" (distinguiendo mayúsculas) ---");
        for (Coincidencia c : r) {
            System.out.println("  " + c);
        }
        System.out.println("Total: " + r.size() + " | ficheros ilegibles: " + b.getIlegibles());
        System.out.println("Por fichero: " + BuscadorTexto.resumenPorFichero(r));

        // Comparamos con y sin distinguir mayúsculas
        System.out.println("\n--- \"MAP\" ---");
        System.out.println("Distinguiendo mayúsculas: " + b.buscar(base, "MAP", false).size() + " coincidencias");
        System.out.println("Sin distinguir:           " + b.buscar(base, "MAP", true).size() + " coincidencias");

        // La İ turca en minúsculas ocupa dos caracteres: la columna tiene que ser la de la línea original
        escribir(base.resolve("turco/turco.txt"), "İİ clave");
        int columna = b.buscar(base.resolve("turco"), "CLAVE", true).get(0).getColumna();
        System.out.println("\"CLAVE\" sin distinguir en \"İİ clave\": columna " + columna + " (esperada 4)");

        // Probamos el error de buscar un texto vacío
        try {
            b.buscar(base, "", true);
        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        }

        // Limpiamos: primero los ficheros y luego las carpetas (por eso ordenamos al revés)
        try (Stream<Path> s = Files.walk(base)) {
            for (Path p : (Iterable<Path>) s.sorted(Comparator.reverseOrder())::iterator) {
                Files.delete(p);
            }
        }
    }
}
