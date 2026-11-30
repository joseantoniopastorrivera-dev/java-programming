//Autor: JAPR
//Fecha: 30/Nov/2026
//Programa PruebaCopia.java

package copia_seguridad;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.util.Collections;
import java.util.Comparator;
import java.util.stream.Stream;

public class PruebaCopia {

    private static void escribir(Path f, String texto) throws IOException {
        Files.createDirectories(f.getParent());
        Files.write(f, Collections.singletonList(texto), StandardCharsets.UTF_8);
    }

    // Borra una carpeta con todo su contenido: primero los ficheros y después las carpetas (orden inverso)
    private static void borrarTodo(Path carpeta) throws IOException {
        try (Stream<Path> s = Files.walk(carpeta)) {
            for (Path p : (Iterable<Path>) s.sorted(Comparator.reverseOrder())::iterator) { // Truco para recorrer un Stream con for
                Files.delete(p);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        Path base = Files.createTempDirectory("copia"); // Todo dentro de una carpeta temporal
        Path origen = base.resolve("origen");
        Path destino = base.resolve("copia");

        escribir(origen.resolve("apuntes.txt"), "UT09: ficheros");
        escribir(origen.resolve("ut07/mapas.txt"), "HashMap y TreeMap");
        escribir(origen.resolve("ut07/listas/enlazada.txt"), "Nodos y referencias");

        System.out.println("1ª copia: " + CopiaSeguridad.copiar(origen, destino)); // Copia los 3
        System.out.println("2ª copia sin cambios: " + CopiaSeguridad.copiar(origen, destino)); // Salta los 3

        Path mapas = origen.resolve("ut07/mapas.txt");
        escribir(mapas, "HashMap, TreeMap y LinkedHashMap");
        // Se adelanta la fecha a mano: en un sistema rápido la modificación podría caer en el mismo instante
        Files.setLastModifiedTime(mapas, FileTime.fromMillis(System.currentTimeMillis() + 5000));
        escribir(origen.resolve("ut08/swing.txt"), "JFrame y eventos");
        System.out.println("3ª copia tras 1 cambio y 1 nuevo: " + CopiaSeguridad.copiar(origen, destino));

        String copiado = new String(Files.readAllBytes(destino.resolve("ut07/mapas.txt")), StandardCharsets.UTF_8).trim();
        System.out.println("Contenido copiado de mapas.txt: " + copiado);
        System.out.println("¿Existe la carpeta nueva ut08 en la copia? " + Files.isDirectory(destino.resolve("ut08")));

        try {
            CopiaSeguridad.copiar(origen, origen.resolve("dentro"));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            CopiaSeguridad.copiar(origen.resolve("apuntes.txt"), destino);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage().replace(base.toString(), "<temporal>"));
        }

        borrarTodo(base);
        System.out.println("¿Temporal borrado? " + !Files.exists(base));
    }
}
