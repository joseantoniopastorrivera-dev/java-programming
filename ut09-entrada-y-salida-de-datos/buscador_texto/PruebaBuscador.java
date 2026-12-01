//Autor: JAPR
//Fecha: 01/Dic/2026
//Programa PruebaBuscador.java

package buscador_texto;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class PruebaBuscador {

    private static void escribir(Path f, String... lineas) throws IOException {
        Files.createDirectories(f.getParent());
        Files.write(f, Arrays.asList(lineas), StandardCharsets.UTF_8);
    }

    public static void main(String[] args) throws IOException {
        Path base = Files.createTempDirectory("apuntes");
        escribir(base.resolve("ut07/mapas.txt"),
                "Un HashMap guarda pares clave-valor.",
                "TreeMap ordena por clave; el mapa ordenado usa la clave.");
        escribir(base.resolve("ut07/listas.txt"), "ArrayList y LinkedList no tienen clave.");
        escribir(base.resolve("ut09/ficheros.txt"), "Files.walk recorre carpetas.", "Sin coincidencias aquí.");
        escribir(base.resolve("ut09/codigo.java"), "// clave en un .java: no se mira");
        // Fichero con un byte que no es UTF-8 válido (0xFF)
        Files.write(base.resolve("ut09/roto.txt"), new byte[] {'c', 'l', 'a', 'v', 'e', (byte) 0xFF});

        BuscadorTexto b = new BuscadorTexto();
        List<Coincidencia> r = b.buscar(base, "clave", false);
        System.out.println("--- \"clave\" (distinguiendo mayúsculas) ---");
        for (Coincidencia c : r) {
            System.out.println("  " + c);
        }
        System.out.println("Total: " + r.size() + " | ficheros ilegibles: " + b.getIlegibles());
        System.out.println("Por fichero: " + BuscadorTexto.resumenPorFichero(r));

        System.out.println("\n--- \"MAP\" ---");
        System.out.println("Distinguiendo mayúsculas: " + b.buscar(base, "MAP", false).size() + " coincidencias");
        System.out.println("Sin distinguir:           " + b.buscar(base, "MAP", true).size() + " coincidencias");

        try {
            b.buscar(base, "", true);
        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        }

        try (Stream<Path> s = Files.walk(base)) { // Limpieza: primero ficheros, luego carpetas
            for (Path p : (Iterable<Path>) s.sorted(Comparator.reverseOrder())::iterator) {
                Files.delete(p);
            }
        }
    }
}
