//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Flota.java

package flota_ampliada;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Flota {
    // LinkedHashMap: busca por matrícula como un HashMap y mantiene el orden de alta
    private final Map<String, Vehiculo> vehiculos = new LinkedHashMap<>();

    public void alta(Vehiculo v) {
        if (vehiculos.containsKey(v.getMatricula())) {
            throw new IllegalArgumentException("La matrícula " + v.getMatricula() + " ya está en la flota");
        }
        vehiculos.put(v.getMatricula(), v);
    }

    public Vehiculo buscar(String matricula) {
        Vehiculo v = vehiculos.get(matricula.toUpperCase().replace(" ", ""));
        if (v == null) {
            throw new IllegalArgumentException("No hay ningún vehículo con matrícula " + matricula);
        }
        return v;
    }

    // instanceof con una interfaz: pregunta si el objeto la implementa, sea de la clase que sea
    public List<Electrico> electricos() {
        List<Electrico> lista = new ArrayList<>();
        for (Vehiculo v : vehiculos.values()) {
            if (v instanceof Electrico) {
                lista.add((Electrico) v); // Cast a la interfaz: solo se ven sus métodos
            }
        }
        return lista;
    }

    public List<Vehiculo> masUsados(int n) {
        List<Vehiculo> copia = new ArrayList<>(vehiculos.values());
        copia.sort(Comparator.comparingDouble(Vehiculo::getKm).reversed());
        return copia.subList(0, Math.min(n, copia.size()));
    }

    // String... matriculas: se puede llamar con 1, 2 o las que hagan falta
    public double costeAlquiler(int dias, String... matriculas) {
        double total = 0;
        for (String m : matriculas) {
            total += buscar(m).costeAlquiler(dias); // Cada uno con su precio: polimorfismo
        }
        return total;
    }

    public void mostrar() {
        for (Vehiculo v : vehiculos.values()) {
            System.out.println("  " + v);
        }
    }
}
