//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase PruebaCopia.java
//Prueba la copia incremental en una carpeta temporal: primera copia, sin cambios, con cambios y errores.

//Carpeta a la que pertenece
package copia_seguridad;

//Importamos las clases que necesitamos
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.util.Collections;
import java.util.Comparator;
import java.util.stream.Stream;

//Nombre de la clase
public class PruebaCopia {

    // Método que escribe un fichero creando antes sus carpetas
    private static void escribir(Path f, String texto) throws IOException {
        Files.createDirectories(f.getParent());
        Files.write(f, Collections.singletonList(texto), StandardCharsets.UTF_8);
    }

    // Borramos una carpeta con todo su contenido: primero los ficheros y después las carpetas (orden inverso)
    private static void borrarTodo(Path carpeta) throws IOException {
        try (Stream<Path> s = Files.walk(carpeta)) {
            for (Path p : (Iterable<Path>) s.sorted(Comparator.reverseOrder())::iterator) { // Truco para recorrer un Stream con for
                Files.delete(p);
            }
        }
    }

    // Método main o puerta de entrada
    public static void main(String[] args) throws IOException {

        // Lo hacemos todo dentro de una carpeta temporal
        Path base = Files.createTempDirectory("copia");
        Path origen = base.resolve("origen");
        Path destino = base.resolve("copia");

        // Creamos los ficheros de origen
        escribir(origen.resolve("apuntes.txt"), "UT09: ficheros");
        escribir(origen.resolve("ut07/mapas.txt"), "HashMap y TreeMap");
        escribir(origen.resolve("ut07/listas/enlazada.txt"), "Nodos y referencias");

        // Hacemos dos copias seguidas
        int fallos = 0;
        CopiaSeguridad.Resumen r1 = CopiaSeguridad.copiar(origen, destino);
        System.out.println("1ª copia: " + r1); // Copia los 3
        if (r1.copiados != 3 || r1.saltados != 0) fallos++;
        CopiaSeguridad.Resumen r2 = CopiaSeguridad.copiar(origen, destino);
        System.out.println("2ª copia sin cambios: " + r2); // Salta los 3
        if (r2.copiados != 0 || r2.saltados != 3) fallos++;

        // Cambiamos un fichero y añadimos otro
        Path mapas = origen.resolve("ut07/mapas.txt");
        escribir(mapas, "HashMap, TreeMap y LinkedHashMap");
        // Adelantamos la fecha a mano: en un sistema rápido la modificación podría caer en el mismo instante
        Files.setLastModifiedTime(mapas, FileTime.fromMillis(System.currentTimeMillis() + 5000));
        escribir(origen.resolve("ut08/swing.txt"), "JFrame y eventos");
        CopiaSeguridad.Resumen r3 = CopiaSeguridad.copiar(origen, destino);
        System.out.println("3ª copia tras 1 cambio y 1 nuevo: " + r3);
        if (r3.copiados != 2 || r3.saltados != 2) fallos++;

        // Comprobamos que se ha copiado bien
        String copiado = new String(Files.readAllBytes(destino.resolve("ut07/mapas.txt")), StandardCharsets.UTF_8).trim();
        System.out.println("Contenido copiado de mapas.txt: " + copiado);
        System.out.println("¿Existe la carpeta nueva ut08 en la copia? " + Files.isDirectory(destino.resolve("ut08")));
        if (!copiado.equals("HashMap, TreeMap y LinkedHashMap") || !Files.isDirectory(destino.resolve("ut08"))) fallos++;

        // Probamos los errores
        try {
            CopiaSeguridad.copiar(origen, origen.resolve("dentro"));
            fallos++; // Si llegamos aquí, ha copiado dentro del origen
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        // Un enlace simbólico que apunta dentro del origen tampoco vale como destino
        Path enlace = base.resolve("enlace");
        try {
            Files.createSymbolicLink(enlace, origen.resolve("ut07"));
        } catch (IOException | UnsupportedOperationException e) {
            enlace = null; // En Windows crear enlaces puede necesitar permisos: nos saltamos esta prueba
            System.out.println("Prueba del enlace simbólico saltada: no se pudo crear el enlace");
        }
        if (enlace != null) {
            try {
                CopiaSeguridad.copiar(origen, enlace.resolve("copia"));
                System.out.println("FALLO: ha copiado dentro del origen a través de un enlace");
                fallos++;
            } catch (IllegalArgumentException e) {
                System.out.println("Error con enlace: " + e.getMessage());
            }
        }
        try {
            CopiaSeguridad.copiar(origen.resolve("apuntes.txt"), destino);
            fallos++; // Si llegamos aquí, ha aceptado un fichero como origen
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage().replace(base.toString(), "<temporal>"));
        }

        // Borramos la carpeta temporal
        borrarTodo(base);
        System.out.println("¿Temporal borrado? " + !Files.exists(base));
        if (Files.exists(base)) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
