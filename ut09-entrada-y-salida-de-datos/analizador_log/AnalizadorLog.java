//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase AnalizadorLog.java
//Lee un fichero de log de un servidor y saca informes: por código, rutas más visitadas, IP con errores y hora punta.

//Carpeta a la que pertenece
package analizador_log;

//Importamos las clases que necesitamos
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

//Nombre de la clase
public class AnalizadorLog {

    // 1.Atributos
    private final List<LineaLog> lineas = new ArrayList<>();
    private int descartadas = 0;

    // 2.Métodos
    // MÉTODO PARA ANALIZAR EL FICHERO
    // Leemos una vez y guardamos las líneas válidas: los informes se calculan después sin volver a leer
    public static AnalizadorLog analizar(Path fichero) throws IOException {
        AnalizadorLog a = new AnalizadorLog();
        // try-with-resources: el lector se cierra solo al terminar
        try (BufferedReader in = Files.newBufferedReader(fichero, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = in.readLine()) != null) {
                if (linea.trim().isEmpty()) continue; // Saltamos las líneas vacías
                LineaLog l = LineaLog.parsear(linea);
                if (l == null) {
                    a.descartadas++; // No tiene el formato correcto
                } else {
                    a.lineas.add(l);
                }
            }
        }
        return a;
    }

    // Devolvemos cuántas líneas son válidas y cuántas descartamos
    public int validas() { return lineas.size(); }
    public int descartadas() { return descartadas; }

    // Contamos las peticiones por código de respuesta
    public Map<Integer, Integer> porCodigo() {
        Map<Integer, Integer> r = new TreeMap<>();
        for (LineaLog l : lineas) {
            r.merge(l.getCodigo(), 1, Integer::sum);
        }
        return r;
    }

    // MÉTODO DE LAS RUTAS MÁS VISITADAS
    public List<String> rutasMasVisitadas(int n) {
        // Contamos las visitas de cada ruta
        Map<String, Integer> cuenta = new HashMap<>();
        for (LineaLog l : lineas) {
            cuenta.merge(l.getRuta(), 1, Integer::sum);
        }
        // Ordenamos las entradas
        List<Map.Entry<String, Integer>> entradas = new ArrayList<>(cuenta.entrySet());
        entradas.sort((x, y) -> {
            // Usamos Integer.compare y no ==: con Integer, == compara referencias y falla con números grandes
            int porVisitas = Integer.compare(y.getValue(), x.getValue()); // y antes que x: de más a menos
            return porVisitas != 0 ? porVisitas : x.getKey().compareTo(y.getKey()); // Si empatan, alfabético
        });
        // Nos quedamos con las n primeras
        List<String> r = new ArrayList<>();
        for (int i = 0; i < Math.min(n, entradas.size()); i++) {
            r.add(entradas.get(i).getKey() + " (" + entradas.get(i).getValue() + ")");
        }
        return r;
    }

    // MÉTODO DE LAS IP CON ERRORES
    public TreeSet<String> ipsConErrores(int minimo) {
        // Contamos los errores de cada IP
        Map<String, Integer> errores = new HashMap<>();
        for (LineaLog l : lineas) {
            if (l.esError()) {
                errores.merge(l.getIp(), 1, Integer::sum);
            }
        }
        // Nos quedamos con las que pasan del mínimo, ordenadas
        TreeSet<String> r = new TreeSet<>();
        for (Map.Entry<String, Integer> e : errores.entrySet()) {
            if (e.getValue() > minimo) {
                r.add(e.getKey());
            }
        }
        return r;
    }

    // Sumamos los bytes servidos
    public long bytesTotales() {
        long total = 0;
        for (LineaLog l : lineas) {
            total += l.getBytes();
        }
        return total;
    }

    // MÉTODO DE LA HORA PUNTA
    // Devolvemos la hora del día (0-23) con más peticiones, o -1 si no hay ninguna
    public int horaPunta() {
        int[] porHora = new int[24]; // Un contador por cada hora
        for (LineaLog l : lineas) {
            porHora[l.getMomento().getHour()]++;
        }
        int mejor = -1;
        for (int h = 0; h < 24; h++) {
            if (porHora[h] > 0 && (mejor == -1 || porHora[h] > porHora[mejor])) {
                mejor = h;
            }
        }
        return mejor;
    }
}
