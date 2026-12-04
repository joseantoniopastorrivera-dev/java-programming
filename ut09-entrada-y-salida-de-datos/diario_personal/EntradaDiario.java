//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase EntradaDiario.java
//Una entrada del diario (fecha y texto) que sabe pasarse a una línea del fichero y leerse desde ella.

//Carpeta a la que pertenece
package diario_personal;

//Importamos las clases que necesitamos
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

//Nombre de la clase
public class EntradaDiario {

    // 1.Atributos
    // Formato para mostrarla: "29 nov 2026". Ponemos el Locale fijo para que no dependa del sistema
    private static final DateTimeFormatter BONITO = DateTimeFormatter.ofPattern("dd MMM yyyy", new Locale("es", "ES"));

    private final LocalDate fecha; // LocalDate: solo fecha, sin hora ni zona horaria
    private final String texto;

    // 2.Constructor
    public EntradaDiario(LocalDate fecha, String texto) {
        // Romperían el formato de una línea (readAllLines también corta en \r)
        if (texto.contains("|") || texto.contains("\n") || texto.contains("\r")) {
            throw new IllegalArgumentException("El texto no puede contener '|' ni saltos de línea");
        }
        this.fecha = fecha;
        this.texto = texto.trim();
    }

    // 3.Getters
    public LocalDate getFecha() { return fecha; }
    public String getTexto() { return texto; }

    // 4.Métodos
    // Pasamos la entrada a una línea. LocalDate.toString() ya da el formato ISO "2026-11-29", que parse() sabe leer
    public String aLinea() {
        return fecha + "|" + texto;
    }

    // MÉTODO PARA LEER UNA LÍNEA
    // Devolvemos null si la línea no es válida (el diario la cuenta como descartada)
    public static EntradaDiario desdeLinea(String linea) {
        int barra = linea.indexOf('|');
        if (barra < 0) {
            return null;
        }
        try {
            return new EntradaDiario(LocalDate.parse(linea.substring(0, barra)), linea.substring(barra + 1));
        } catch (DateTimeParseException e) { // Fecha mal escrita o imposible (2026-02-30)
            return null;
        }
    }

    // 5.toString
    @Override
    public String toString() {
        return fecha.format(BONITO) + " - " + texto;
    }
}
