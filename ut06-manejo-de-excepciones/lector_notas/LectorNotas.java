//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase LectorNotas.java
//Lee líneas "nombre;nota" sin pararse en los errores: apunta las notas válidas, los errores y los avisos.

//Carpeta a la que pertenece
package lector_notas;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

//Nombre de la clase
public final class LectorNotas {

    // 1.Constructor
    private LectorNotas() { } // Lo hacemos privado porque solo tiene métodos static y no se crean objetos

    // 2.Clase anidada con todo lo que devuelve la lectura
    public static final class Resultado {
        // Atributos
        private final Map<String, Double> notas = new LinkedHashMap<>();
        private final List<NotaInvalidaException> errores = new ArrayList<>();
        private final List<String> avisos = new ArrayList<>();

        // Getters de solo lectura
        public Map<String, Double> getNotas() { return Collections.unmodifiableMap(notas); }
        public List<NotaInvalidaException> getErrores() { return Collections.unmodifiableList(errores); }
        public List<String> getAvisos() { return Collections.unmodifiableList(avisos); }

        // Calculamos la media
        public double media() {
            double suma = 0;
            for (double n : notas.values()) suma += n;
            return notas.isEmpty() ? 0 : suma / notas.size(); // Si no hay notas devolvemos 0 para no dividir entre 0
        }

        // Contamos los aprobados
        public int aprobados() {
            int a = 0;
            for (double n : notas.values()) if (n >= 5) a++;
            return a;
        }

        // Los suspensos son el resto
        public int suspensos() {
            return notas.size() - aprobados();
        }

        // Buscamos quién tiene la mejor nota
        public String mejor() {
            String mejor = null;
            for (Map.Entry<String, Double> e : notas.entrySet()) {
                if (mejor == null || e.getValue() > notas.get(mejor)) mejor = e.getKey();
            }
            return mejor;
        }
    }

    // 3.Métodos
    // MÉTODO PARA LEER
    public static Resultado leer(List<String> lineas) {
        Resultado r = new Resultado();
        // Recorremos las líneas
        for (int i = 0; i < lineas.size(); i++) {
            int numero = i + 1; // Las personas cuentan las líneas desde 1
            String linea = lineas.get(i).trim();
            if (linea.isEmpty() || linea.startsWith("#")) continue; // Saltamos vacías y comentarios
            try {
                // Separamos el nombre y la nota y la convertimos
                String[] partes = parsear(numero, linea);
                String nombre = partes[0];
                double nota = convertir(numero, partes[1]);
                if (r.notas.containsKey(nombre)) {
                    r.avisos.add("Línea " + numero + ": " + nombre + " estaba repetido, se queda la última nota");
                }
                r.notas.put(nombre, nota);
            } catch (NotaInvalidaException e) {
                r.errores.add(e); // La apuntamos y el bucle sigue: una línea mala no para la lectura
            }
        }
        return r;
    }

    // Método que separa el nombre y la nota por el ';'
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

    // Método que convierte el texto en nota y comprueba que está entre 0 y 10
    private static double convertir(int numero, String texto) throws NotaInvalidaException {
        double nota;
        try {
            nota = Double.parseDouble(texto.replace(',', '.')); // Así aceptamos 7,5 y 7.5
        } catch (NumberFormatException e) {
            throw new NotaInvalidaException(numero, "\"" + texto + "\" no es un número", e); // Guardamos la causa
        }
        // parseDouble también acepta textos que no son notas: "NaN", "8f", "7d" o "0x1p3" (un 8 en hexadecimal).
        // Por eso exigimos además solo cifras, con una coma o un punto opcional y decimales detrás
        if (!texto.matches("\\d+([.,]\\d+)?")) {
            throw new NotaInvalidaException(numero, "\"" + texto + "\" no tiene formato de nota");
        }
        if (nota < 0 || nota > 10) {
            throw new NotaInvalidaException(numero, "la nota " + texto + " está fuera de 0-10");
        }
        return nota;
    }
}
