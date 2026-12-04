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
        List<Coincidencia> r = new ArrayList<>();
        // Leemos cada fichero línea a línea
        for (Path f : ficheros) {
            try (BufferedReader in = Files.newBufferedReader(f, StandardCharsets.UTF_8)) {
                String linea;
                int numero = 0;
                while ((linea = in.readLine()) != null) {
                    numero++;
                    // Probamos cada posición de la línea con regionMatches, que compara un trozo sin crear una copia
                    // en minúsculas: toLowerCase puede cambiar la longitud (la İ turca pasa a ser dos caracteres)
                    // y entonces la columna ya no sería la de la línea original
                    int pos = 0;
                    while (pos + texto.length() <= linea.length()) {
                        if (linea.regionMatches(ignorarMayusculas, pos, texto, 0, texto.length())) {
                            r.add(new Coincidencia(carpeta.relativize(f), numero, pos + 1, linea)); // Columna desde 1
                            pos += texto.length(); // Seguimos después de la coincidencia para encontrar más en la misma línea
                        } else {
                            pos++;
                        }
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
