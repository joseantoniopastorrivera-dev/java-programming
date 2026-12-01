//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase InformeVentas.java
//Informe de ventas resuelto con bucles y con streams: total, categorías, importe por categoría, top y mejor mes.

//Carpeta a la que pertenece
package informe_ventas_streams;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

//Nombre de la clase
public class InformeVentas {

    // 1.Atributos
    private final List<Venta> ventas;

    // 2.Constructor
    public InformeVentas(List<Venta> ventas) {
        this.ventas = new ArrayList<>(ventas); // Copia defensiva: si cambian la lista de fuera, no nos afecta
    }

    // 3.Métodos
    // TOTAL CON BUCLE
    public double totalBucle() {
        double total = 0;
        for (Venta v : ventas) {
            total += v.importe();
        }
        return total;
    }

    // TOTAL CON STREAM
    public double totalStream() {
        return ventas.stream()               // Convertimos la lista en un flujo de elementos
                .mapToDouble(Venta::importe) // Transformamos cada venta en su importe (double)
                .sum();                      // Operación final: lo sumamos todo
    }

    // CATEGORÍAS DISTINTAS Y ORDENADAS CON BUCLE
    public List<String> categoriasBucle() {
        TreeSet<String> conjunto = new TreeSet<>(); // Quita repetidos y ordena
        for (Venta v : ventas) {
            conjunto.add(v.getCategoria());
        }
        return new ArrayList<>(conjunto);
    }

    // CATEGORÍAS DISTINTAS Y ORDENADAS CON STREAM
    public List<String> categoriasStream() {
        return ventas.stream()
                .map(Venta::getCategoria)  // Venta → String
                .distinct()                // Quitamos los repetidos
                .sorted()                  // Orden natural de String
                .collect(Collectors.toList()); // Juntamos el resultado en una lista
    }

    // IMPORTE POR CATEGORÍA
    public Map<String, Double> importePorCategoria() {
        // groupingBy(clave, mapa a usar, cómo combinar los de cada grupo)
        return ventas.stream().collect(Collectors.groupingBy(
                Venta::getCategoria, TreeMap::new, Collectors.summingDouble(Venta::importe)));
    }

    // PRODUCTOS CON MÁS IMPORTE ACUMULADO
    public List<String> topProductos(int n) {
        // Sumamos el importe de cada producto
        Map<String, Double> porProducto = ventas.stream().collect(
                Collectors.groupingBy(Venta::getProducto, Collectors.summingDouble(Venta::importe)));
        // Ordenamos, nos quedamos con los n primeros y los pasamos a texto
        return porProducto.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed()) // De mayor a menor importe
                .limit(n)                                                      // Solo los n primeros
                .map(e -> String.format("%s (%.2f €)", e.getKey(), e.getValue())) // Entrada → texto
                .collect(Collectors.toList());
    }

    // MES CON MÁS IMPORTE. Devolvemos un Optional porque puede que no haya ninguno
    public Optional<Integer> mejorMes() {
        return ventas.stream()
                .collect(Collectors.groupingBy(Venta::getMes, Collectors.summingDouble(Venta::importe)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue()) // max devuelve Optional<Entry>
                .map(Map.Entry::getKey);           // Si hay valor, nos quedamos con la clave (el mes)
    }
}
