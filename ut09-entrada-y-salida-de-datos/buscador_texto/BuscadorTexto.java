//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase BuscadorTexto.java
//Busca un texto en todos los .txt de una carpeta y sus subcarpetas, apuntando fichero, línea y columna.

//Carpeta a la que pertenece
package buscador_texto;

//Importamos las clases que necesitamos
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Nombre de la clase
public class BuscadorTexto {

    // 1.Atributos
    private int ilegibles = 0; // Ficheros que no se pudieron leer en la última búsqueda

    // 2.Métodos
    // MÉTODO PARA BUSCAR
    public List<Coincidencia> buscar(Path carpeta, String texto, boolean ignorarMayusculas) throws IOException {
        // Comprobamos que hay algo que buscar
        if (texto.isEmpty()) {
            throw new IllegalArgumentException("El texto a buscar no puede estar vacío");
        }
        ilegibles = 0;
        // Sacamos la lista de ficheros .txt recorriendo las subcarpetas
        List<Path> ficheros;
        try (Stream<Path> s = Files.walk(carpeta)) {
            ficheros = s.filter(Files::isRegularFile)                      // Solo ficheros, no carpetas
                    .filter(p -> p.toString().toLowerCase().endsWith(".txt"))
                    .sorted()                                               // Resultados en orden estable
                    .collect(Collectors.toList());
        }
        String buscado = ignorarMayusculas ? texto.toLowerCase() : texto;
        List<Coincidencia> r = new ArrayList<>();
        // Leemos cada fichero línea a línea
        for (Path f : ficheros) {
            try (BufferedReader in = Files.newBufferedReader(f, StandardCharsets.UTF_8)) {
                String linea;
                int numero = 0;
                while ((linea = in.readLine()) != null) {
                    numero++;
                    String donde = ignorarMayusculas ? linea.toLowerCase() : linea;
                    // indexOf(texto, desde) busca a partir de una posición; así encontramos varias en la misma línea
                    int pos = donde.indexOf(buscado);
                    while (pos >= 0) {
                        r.add(new Coincidencia(carpeta.relativize(f), numero, pos + 1, linea)); // Columna desde 1
                        pos = donde.indexOf(buscado, pos + buscado.length());
                    }
                }
            } catch (MalformedInputException e) {
                ilegibles++; // Bytes que no son UTF-8 válido: saltamos el fichero y seguimos
            }
        }
        return r;
    }

    // 3.Getters
    public int getIlegibles() {
        return ilegibles;
    }

    // Contamos las coincidencias de cada fichero
    public static Map<Path, Integer> resumenPorFichero(List<Coincidencia> lista) {
        Map<Path, Integer> r = new TreeMap<>();
        for (Coincidencia c : lista) {
            r.merge(c.getFichero(), 1, Integer::sum);
        }
        return r;
    }
}
