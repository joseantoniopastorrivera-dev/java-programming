//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase LectorNotas.java

package lector_notas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class LectorNotas {

    private LectorNotas() { }

    // Clase anidada con todo lo que devuelve la lectura
    public static final class Resultado {
        private final Map<String, Double> notas = new LinkedHashMap<>();
        private final List<NotaInvalidaException> errores = new ArrayList<>();
        private final List<String> avisos = new ArrayList<>();

        public Map<String, Double> getNotas() { return Collections.unmodifiableMap(notas); }
        public List<NotaInvalidaException> getErrores() { return Collections.unmodifiableList(errores); }
        public List<String> getAvisos() { return Collections.unmodifiableList(avisos); }

        public double media() {
            double suma = 0;
            for (double n : notas.values()) suma += n;
            return notas.isEmpty() ? 0 : suma / notas.size();
        }

        public int aprobados() {
            int a = 0;
            for (double n : notas.values()) if (n >= 5) a++;
            return a;
        }

        public int suspensos() {
            return notas.size() - aprobados();
        }

        public String mejor() {
            String mejor = null;
            for (Map.Entry<String, Double> e : notas.entrySet()) {
                if (mejor == null || e.getValue() > notas.get(mejor)) mejor = e.getKey();
            }
            return mejor;
        }
    }

    public static Resultado leer(List<String> lineas) {
        Resultado r = new Resultado();
        for (int i = 0; i < lineas.size(); i++) {
            int numero = i + 1; // Las personas cuentan las líneas desde 1
            String linea = lineas.get(i).trim();
            if (linea.isEmpty() || linea.startsWith("#")) continue;
            try {
                String[] partes = parsear(numero, linea);
                String nombre = partes[0];
                double nota = convertir(numero, partes[1]);
                if (r.notas.containsKey(nombre)) {
                    r.avisos.add("Línea " + numero + ": " + nombre + " estaba repetido, se queda la última nota");
                }
                r.notas.put(nombre, nota);
            } catch (NotaInvalidaException e) {
                r.errores.add(e); // Se apunta y el bucle sigue: una línea mala no para la lectura
            }
        }
        return r;
    }

    private static String[] parsear(int numero, String linea) throws NotaInvalidaException {
        int pos = linea.indexOf(';');
        if (pos < 0) {
            throw new NotaInvalidaException(numero, "falta el ';' entre el nombre y la nota");
        }
        String nombre = linea.substring(0, pos).trim();
        if (nombre.isEmpty()) {
            throw new NotaInvalidaException(numero, "el nombre está vacío");
        }
        return new String[] {nombre, linea.substring(pos + 1).trim()};
    }

    private static double convertir(int numero, String texto) throws NotaInvalidaException {
        double nota;
        try {
            nota = Double.parseDouble(texto.replace(',', '.')); // Acepta 7,5 y 7.5
        } catch (NumberFormatException e) {
            throw new NotaInvalidaException(numero, "\"" + texto + "\" no es un número", e);
        }
        // Double.isNaN: "NaN" es un texto que parseDouble acepta, pero no es una nota
        if (Double.isNaN(nota) || nota < 0 || nota > 10) {
            throw new NotaInvalidaException(numero, "la nota " + texto + " está fuera de 0-10");
        }
        return nota;
    }
}
