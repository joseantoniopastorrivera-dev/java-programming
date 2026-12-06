//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase LibroGastos.java
//Guarda los gastos en un fichero CSV, los vuelve a leer apartando las líneas erróneas y suma por categoría.

//Carpeta a la que pertenece
package registro_gastos;

//Importamos las clases que necesitamos
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

//Nombre de la clase
public class LibroGastos {

    // 1.Atributos
    public static final String CABECERA = "fecha;categoria;importe;concepto";
    private final List<Gasto> gastos = new ArrayList<>();
    private final List<String> errores = new ArrayList<>(); // Líneas que no se pudieron leer

    // 2.Métodos
    public void anadir(Gasto g) {
        gastos.add(g);
    }

    // Escribe la cabecera y una línea por gasto (sobrescribe el fichero si existía)
    public void guardar(Path fichero) throws IOException {
        // try-with-resources: el writer se cierra solo, aunque salte una excepción
        try (BufferedWriter bw = Files.newBufferedWriter(fichero, StandardCharsets.UTF_8)) {
            bw.write(CABECERA);
            bw.newLine();
            for (Gasto g : gastos) {
                bw.write(g.aCsv());
                bw.newLine();
            }
        }
    }

    // Lee un fichero y crea un libro nuevo. Las líneas malas no paran la lectura: se apuntan en errores
    public static LibroGastos cargar(Path fichero) throws IOException {
        LibroGastos libro = new LibroGastos();
        try (BufferedReader br = Files.newBufferedReader(fichero, StandardCharsets.UTF_8)) {
            String linea;
            int numero = 0;
            // readLine devuelve null al llegar al final del fichero
            while ((linea = br.readLine()) != null) {
                numero++;
                if (numero == 1 && linea.equals(CABECERA)) continue; // Saltamos la cabecera
                if (linea.trim().isEmpty()) continue;                 // Y las líneas en blanco
                try {
                    libro.anadir(Gasto.desdeCsv(linea));
                } catch (IllegalArgumentException e) {
                    libro.errores.add("Línea " + numero + ": " + e.getMessage());
                }
            }
        }
        return libro;
    }

    // Suma por categoría. EnumMap guarda las claves en el orden en que se declaró el enum
    public Map<Categoria, Double> totalesPorCategoria() {
        Map<Categoria, Double> totales = new EnumMap<>(Categoria.class);
        for (Gasto g : gastos) {
            // merge suma el importe al que ya hubiera (o lo pone si es el primero)
            totales.merge(g.getCategoria(), g.getImporte(), Double::sum);
        }
        return totales;
    }

    public double total() {
        double t = 0;
        for (Gasto g : gastos) {
            t += g.getImporte();
        }
        return t;
    }

    // 3.Getters
    // Listas de solo lectura: los gastos se añaden con anadir(), que es quien controla qué entra
    public List<Gasto> getGastos() {
        return Collections.unmodifiableList(gastos);
    }

    public List<String> getErrores() {
        return Collections.unmodifiableList(errores);
    }
}
