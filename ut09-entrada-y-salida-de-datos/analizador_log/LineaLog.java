//Autor: JAPR
//Fecha: 30/Nov/2026
//Entidad LineaLog.java

package analizador_log;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LineaLog {
    // Pattern.compile una sola vez (static): compilar la expresión en cada línea sería lento.
    // Cada (...) es un grupo que luego se recupera con group(n)
    private static final Pattern FORMATO = Pattern.compile(
            "^(\\d{1,3}(?:\\.\\d{1,3}){3}) \\[([^\\]]+)\\] \"([A-Z]+) (\\S+)\" (\\d{3}) (\\d+)$");
    //        1: IP (4 números con puntos)    2: fecha     3: método   4: ruta   5: código 6: bytes
    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final String ip;
    private final LocalDateTime momento;
    private final String metodo;
    private final String ruta;
    private final int codigo;
    private final long bytes;

    private LineaLog(String ip, LocalDateTime momento, String metodo, String ruta, int codigo, long bytes) {
        this.ip = ip;
        this.momento = momento;
        this.metodo = metodo;
        this.ruta = ruta;
        this.codigo = codigo;
        this.bytes = bytes;
    }

    public static LineaLog parsear(String linea) {
        Matcher m = FORMATO.matcher(linea.trim());
        if (!m.matches()) {
            return null;
        }
        try {
            return new LineaLog(m.group(1), LocalDateTime.parse(m.group(2), FECHA), m.group(3), m.group(4),
                    Integer.parseInt(m.group(5)), Long.parseLong(m.group(6)));
        } catch (DateTimeParseException e) {
            return null; // Formato correcto pero fecha imposible
        }
    }

    public String getIp() { return ip; }
    public LocalDateTime getMomento() { return momento; }
    public String getMetodo() { return metodo; }
    public String getRuta() { return ruta; }
    public int getCodigo() { return codigo; }
    public long getBytes() { return bytes; }

    // 4xx: error del cliente (404 no encontrado…). 5xx: error del servidor
    public boolean esError() {
        return codigo >= 400;
    }
}
