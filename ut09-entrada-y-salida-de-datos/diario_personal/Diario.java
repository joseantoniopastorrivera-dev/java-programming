//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Diario.java
//Diario personal guardado en un fichero de texto: escribir entradas, leerlas, buscar, filtrar por fechas y racha.

//Carpeta a la que pertenece
package diario_personal;

//Importamos las clases que necesitamos
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

//Nombre de la clase
public class Diario {

    // 1.Atributos
    private final Path fichero;
    private int descartadas = 0; // Líneas mal formadas en la última lectura

    // 2.Constructor
    public Diario(Path fichero) {
        this.fichero = fichero;
    }

    // 3.Métodos
    // MÉTODO PARA ESCRIBIR
    public void escribir(EntradaDiario e) throws IOException {
        // CREATE crea el fichero si no existe. APPEND escribe al final sin borrar lo anterior
        Files.write(fichero, Collections.singletonList(e.aLinea()), StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    // MÉTODO PARA LEER TODAS
    public List<EntradaDiario> leerTodas() throws IOException {
        List<EntradaDiario> entradas = new ArrayList<>();
        descartadas = 0;
        if (!Files.exists(fichero)) {
            return entradas; // Diario nuevo: todavía no hay nada
        }
        // Leemos el fichero entero y convertimos cada línea
        for (String linea : Files.readAllLines(fichero, StandardCharsets.UTF_8)) {
            EntradaDiario e = EntradaDiario.desdeLinea(linea);
            if (e == null) {
                descartadas++;
            } else {
                entradas.add(e);
            }
        }
        entradas.sort(Comparator.comparing(EntradaDiario::getFecha)); // Ordenamos por fecha (LocalDate es Comparable)
        return entradas;
    }

    // Devolvemos cuántas líneas descartamos
    public int getDescartadas() {
        return descartadas;
    }

    // Buscamos las entradas que contienen una palabra, sin distinguir mayúsculas
    public List<EntradaDiario> buscar(String palabra) throws IOException {
        List<EntradaDiario> resultado = new ArrayList<>();
        String p = palabra.toLowerCase();
        for (EntradaDiario e : leerTodas()) {
            if (e.getTexto().toLowerCase().contains(p)) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // Filtramos las entradas entre dos fechas
    public List<EntradaDiario> entre(LocalDate desde, LocalDate hasta) throws IOException {
        List<EntradaDiario> resultado = new ArrayList<>();
        for (EntradaDiario e : leerTodas()) {
            // Usamos !isBefore y !isAfter para que las dos fechas límite cuenten
            if (!e.getFecha().isBefore(desde) && !e.getFecha().isAfter(hasta)) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // MÉTODO DE LA RACHA MÁS LARGA
    public int rachaMasLarga() throws IOException {
        TreeSet<LocalDate> dias = new TreeSet<>(); // Días distintos y ordenados (puede haber 2 entradas el mismo día)
        for (EntradaDiario e : leerTodas()) {
            dias.add(e.getFecha());
        }
        int mejor = 0;
        int actual = 0;
        LocalDate anterior = null;
        // Recorremos los días contando los seguidos
        for (LocalDate d : dias) {
            // plusDays(1) sabe de meses y años bisiestos: 31 de diciembre + 1 = 1 de enero
            if (anterior != null && anterior.plusDays(1).equals(d)) {
                actual++;
            } else {
                actual = 1; // Se corta la racha
            }
            mejor = Math.max(mejor, actual);
            anterior = d;
        }
        return mejor;
    }
}
