//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase InformeNotas.java
//Lee las notas de un CSV, calcula la nota final y escribe un informe ordenado.

//Carpeta a la que pertenece
package notas_csv;

//Importamos las clases que necesitamos
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

//Nombre de la clase
public class InformeNotas {

    // 1.Atributos
    private final List<String> nombres = new ArrayList<>();
    private final List<Double> finales = new ArrayList<>();
    private final List<String> errores = new ArrayList<>();

    // 3.Getters
    public List<String> getErrores() {
        return errores;
    }

    public int getAlumnos() {
        return nombres.size();
    }

    // 4.Métodos
    // MÉTODO LEER
    public void leer(Path csv) throws IOException {
        List<String> lineas = Files.readAllLines(csv, StandardCharsets.UTF_8);
        // Empezamos en 1 para saltarnos la cabecera
        for (int i = 1; i < lineas.size(); i++) {
            String[] c = lineas.get(i).split(";");
            try {
                if (c.length != 4) {
                    throw new IllegalArgumentException("se esperaban 4 columnas");
                }
                double e1 = nota(c[1]);
                double e2 = nota(c[2]);
                double p = nota(c[3]);
                nombres.add(c[0].trim());
                finales.add(e1 * 0.35 + e2 * 0.35 + p * 0.30);
            } catch (IllegalArgumentException e) { // También recoge NumberFormatException, que es hija suya
                errores.add("Línea " + (i + 1) + ": " + e.getMessage());
            }
        }
    }

    // Convierte una nota con coma decimal y comprueba que está entre 0 y 10
    private static double nota(String texto) {
        double n = Double.parseDouble(texto.trim().replace(',', '.'));
        if (Double.isNaN(n) || n < 0 || n > 10) { // "NaN" se convierte sin error y no es < 0 ni > 10
            throw new IllegalArgumentException("nota fuera de rango " + n);
        }
        return n;
    }

    // MÉTODO MEDIA
    public double media() {
        double suma = 0;
        for (double f : finales) {
            suma += f;
        }
        return finales.isEmpty() ? 0 : suma / finales.size();
    }

    // MÉTODO ESCRIBIR
    public void escribir(Path salida) throws IOException {
        // Creamos la lista de posiciones y la ordenamos por nota de mayor a menor
        List<Integer> orden = new ArrayList<>();
        for (int i = 0; i < nombres.size(); i++) {
            orden.add(i);
        }
        orden.sort((a, b) -> Double.compare(finales.get(b), finales.get(a)));
        // PrintWriter permite usar printf sobre un fichero
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(salida, StandardCharsets.UTF_8))) {
            pw.println("INFORME DE NOTAS");
            for (int i : orden) {
                // Locale.ROOT para que el decimal salga con punto en cualquier ordenador
                pw.printf(Locale.ROOT, "%-10s %5.2f %s%n", nombres.get(i), finales.get(i),
                        finales.get(i) >= 5 ? "APTO" : "NO APTO");
            }
            pw.printf(Locale.ROOT, "Media de la clase: %.2f%n", media());
        }
    }
}
