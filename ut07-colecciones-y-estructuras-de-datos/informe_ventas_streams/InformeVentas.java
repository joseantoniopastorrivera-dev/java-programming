//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase InformeVentas.java: bucles frente a streams

package informe_ventas_streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class InformeVentas {
    private final List<Venta> ventas;

    public InformeVentas(List<Venta> ventas) {
        this.ventas = new ArrayList<>(ventas); // Copia defensiva
    }

    // --- Total ---
    public double totalBucle() {
        double total = 0;
        for (Venta v : ventas) {
            total += v.importe();
        }
        return total;
    }

    public double totalStream() {
        return ventas.stream()               // Convierte la lista en un flujo de elementos
                .mapToDouble(Venta::importe) // Transforma cada venta en su importe (double)
                .sum();                      // Operación final: suma todo
    }

    // --- Categorías distintas y ordenadas ---
    public List<String> categoriasBucle() {
        TreeSet<String> conjunto = new TreeSet<>(); // Quita repetidos y ordena
        for (Venta v : ventas) {
            conjunto.add(v.getCategoria());
        }
        return new ArrayList<>(conjunto);
    }

    public List<String> categoriasStream() {
        return ventas.stream()
                .map(Venta::getCategoria)  // Venta → String
                .distinct()                // Sin repetidos
                .sorted()                  // Orden natural de String
                .collect(Collectors.toList()); // Junta el resultado en una lista
    }

    // --- Importe por categoría ---
    public Map<String, Double> importePorCategoria() {
        // groupingBy(clave, mapa a usar, cómo combinar los de cada grupo)
        return ventas.stream().collect(Collectors.groupingBy(
                Venta::getCategoria, TreeMap::new, Collectors.summingDouble(Venta::importe)));
    }

    // --- Productos con más importe acumulado ---
    public List<String> topProductos(int n) {
        Map<String, Double> porProducto = ventas.stream().collect(
                Collectors.groupingBy(Venta::getProducto, Collectors.summingDouble(Venta::importe)));
        return porProducto.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed()) // De mayor a menor importe
                .limit(n)                                                      // Solo los n primeros
                .map(e -> String.format("%s (%.2f €)", e.getKey(), e.getValue())) // Entrada → texto
                .collect(Collectors.toList());
    }

    // --- Mes con más importe. Optional: puede que no haya ninguno ---
    public Optional<Integer> mejorMes() {
        return ventas.stream()
                .collect(Collectors.groupingBy(Venta::getMes, Collectors.summingDouble(Venta::importe)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue()) // max devuelve Optional<Entry>
                .map(Map.Entry::getKey);           // Si hay valor, se queda con la clave (el mes)
    }
}
