//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase Inventario.java
//Inventario de productos que se guarda y se carga en un fichero CSV, descartando las líneas mal escritas.

//Carpeta a la que pertenece
package inventario_csv;

//Importamos las clases que necesitamos
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

//Nombre de la clase
public class Inventario {

    // 1.Atributos
    private static final String CABECERA = "codigo;nombre;precio;unidades";
    private final Map<String, Producto> productos = new TreeMap<>(); // Ordenado por código

    // 2.Métodos
    // Añadimos un producto
    public void anadir(Producto p) {
        productos.put(p.getCodigo(), p);
    }

    // Devolvemos los productos
    public Collection<Producto> getProductos() {
        return productos.values();
    }

    // MÉTODO PARA GUARDAR
    // Lanzamos la IOException hacia fuera: quien llame decide qué hacer si el disco falla
    public void guardar(Path fichero) throws IOException {
        // BufferedWriter junta las escrituras en memoria y las vuelca de golpe: es más rápido
        try (BufferedWriter out = Files.newBufferedWriter(fichero, StandardCharsets.UTF_8)) {
            out.write(CABECERA);
            out.newLine(); // Salto de línea del sistema (\r\n en Windows, \n en Linux)
            for (Producto p : productos.values()) {
                out.write(p.aCsv());
                out.newLine();
            }
        } // Aquí se cierra out y se vacía el búfer. Sin cerrarlo, el fichero podría quedar a medias
    }

    // MÉTODO PARA CARGAR
    // Devolvemos cuántas líneas descartamos
    public int cargar(Path fichero) throws IOException {
        // Leemos en un mapa aparte: si el fichero falla, el inventario actual no se pierde
        Map<String, Producto> leidos = new TreeMap<>();
        int descartadas = 0;
        try (BufferedReader in = Files.newBufferedReader(fichero, StandardCharsets.UTF_8)) {
            String linea = in.readLine(); // Primera línea: la cabecera
            int numero = 1;
            // Leemos el resto línea a línea (si el fichero está vacío, el bucle no entra)
            while (linea != null && (linea = in.readLine()) != null) {
                numero++;
                if (linea.trim().isEmpty()) {
                    continue; // Saltamos las vacías
                }
                try {
                    Producto p = Producto.desdeCsv(linea);
                    leidos.put(p.getCodigo(), p);
                } catch (LineaCsvException e) {
                    // Una línea mala no impide cargar las demás
                    System.out.println("  Línea " + numero + " descartada: " + e.getMessage());
                    descartadas++;
                }
            }
        }
        // Solo llegamos aquí si se ha leído el fichero entero: ahora sí sustituimos el contenido
        productos.clear();
        productos.putAll(leidos);
        return descartadas;
    }

    // Calculamos el valor total del almacén
    public double valorTotal() {
        double total = 0;
        for (Producto p : productos.values()) {
            total += p.getPrecio() * p.getUnidades();
        }
        return total;
    }

    // Devolvemos los productos con menos unidades que el mínimo
    public List<Producto> bajoStock(int minimo) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos.values()) {
            if (p.getUnidades() < minimo) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}
