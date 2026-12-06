//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase Gasto.java
//Gasto con fecha, categoría, importe y concepto, que sabe pasarse a una línea CSV y leerse desde ella.

//Carpeta a la que pertenece
package registro_gastos;

//Importamos las clases que necesitamos
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Locale;

//Nombre de la clase
public class Gasto {

    // 1.Atributos
    public static final String SEPARADOR = ";";
    private final LocalDate fecha;
    private final Categoria categoria;
    private final double importe;
    private final String concepto;

    // 2.Constructor
    public Gasto(LocalDate fecha, Categoria categoria, double importe, String concepto) {
        // !(importe > 0) también rechaza NaN, que no es mayor ni menor que nada
        // El CSV guarda céntimos: un importe por debajo de 0,01 se escribiría como 0.00 y no se podría volver a leer
        if (fecha == null || categoria == null || !(importe >= 0.01)) {
            throw new IllegalArgumentException("Gasto incompleto o con importe menor de 0,01");
        }
        // Un salto de línea partiría el gasto en dos líneas del CSV
        if (concepto == null || concepto.contains(SEPARADOR) || concepto.contains("\n") || concepto.contains("\r")) {
            throw new IllegalArgumentException("El concepto no puede contener '" + SEPARADOR + "' ni saltos de línea");
        }
        this.fecha = fecha;
        this.categoria = categoria;
        this.importe = Math.round(importe * 100) / 100.0; // Redondeamos a céntimos, igual que se guardará
        this.concepto = concepto;
    }

    // 3.Conversión a y desde CSV
    // Formato: 2026-12-06;COMIDA;12.50;Menú del día
    public String aCsv() {
        // Locale.ROOT: el decimal siempre con punto, aunque el ordenador esté en español
        return fecha + SEPARADOR + categoria.name() + SEPARADOR
                + String.format(Locale.ROOT, "%.2f", importe) + SEPARADOR + concepto;
    }

    // Método estático de fábrica: crea un Gasto a partir de una línea o lanza IllegalArgumentException
    public static Gasto desdeCsv(String linea) {
        // El -1 hace que split no tire los campos vacíos del final
        String[] campos = linea.split(SEPARADOR, -1);
        if (campos.length != 4) {
            throw new IllegalArgumentException("Se esperaban 4 campos y hay " + campos.length);
        }
        try {
            LocalDate fecha = LocalDate.parse(campos[0].trim());
            Categoria categoria = Categoria.valueOf(campos[1].trim()); // Lanza IllegalArgumentException si no existe
            double importe = Double.parseDouble(campos[2].trim());
            return new Gasto(fecha, categoria, importe, campos[3].trim());
        } catch (DateTimeParseException | NumberFormatException e) {
            // Multicatch: dos tipos de error, un mismo tratamiento. Guardamos la causa original
            throw new IllegalArgumentException("Dato no válido: " + e.getMessage(), e);
        }
    }

    // 4.Getters
    public LocalDate getFecha() {
        return fecha;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public double getImporte() {
        return importe;
    }

    public String getConcepto() {
        return concepto;
    }
}
