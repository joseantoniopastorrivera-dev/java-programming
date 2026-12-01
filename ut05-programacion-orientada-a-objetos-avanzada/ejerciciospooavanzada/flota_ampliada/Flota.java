//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Flota.java
//Flota de vehículos de alquiler: alta, búsqueda por matrícula, eléctricos, los más usados y coste de alquiler.

//Carpeta a la que pertenece
package flota_ampliada;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

//Nombre de la clase
public class Flota {

    // 1.Atributos
    // LinkedHashMap: busca por matrícula como un HashMap y mantiene el orden de alta
    private final Map<String, Vehiculo> vehiculos = new LinkedHashMap<>();

    // 2.Métodos
    // Damos de alta un vehículo, sin repetir matrícula
    public void alta(Vehiculo v) {
        if (vehiculos.containsKey(v.getMatricula())) {
            throw new IllegalArgumentException("La matrícula " + v.getMatricula() + " ya está en la flota");
        }
        vehiculos.put(v.getMatricula(), v);
    }

    // Buscamos un vehículo normalizando la matrícula (mayúsculas y sin espacios)
    public Vehiculo buscar(String matricula) {
        Vehiculo v = vehiculos.get(matricula.toUpperCase().replace(" ", ""));
        if (v == null) {
            throw new IllegalArgumentException("No hay ningún vehículo con matrícula " + matricula);
        }
        return v;
    }

    // MÉTODO DE LOS ELÉCTRICOS
    // instanceof con una interfaz pregunta si el objeto la implementa, sea de la clase que sea
    public List<Electrico> electricos() {
        List<Electrico> lista = new ArrayList<>();
        for (Vehiculo v : vehiculos.values()) {
            if (v instanceof Electrico) {
                lista.add((Electrico) v); // Hacemos el cast a la interfaz: solo se ven sus métodos
            }
        }
        return lista;
    }

    // Devolvemos los n vehículos con más kilómetros
    public List<Vehiculo> masUsados(int n) {
        List<Vehiculo> copia = new ArrayList<>(vehiculos.values());
        copia.sort(Comparator.comparingDouble(Vehiculo::getKm).reversed()); // Ordenamos por km de mayor a menor
        return copia.subList(0, Math.min(n, copia.size()));
    }

    // MÉTODO DEL COSTE DE ALQUILER
    // String... matriculas: se puede llamar con 1, 2 o las que hagan falta
    public double costeAlquiler(int dias, String... matriculas) {
        double total = 0;
        for (String m : matriculas) {
            total += buscar(m).costeAlquiler(dias); // Cada uno con su precio: polimorfismo
        }
        return total;
    }

    // Mostramos la flota por pantalla
    public void mostrar() {
        for (Vehiculo v : vehiculos.values()) {
            System.out.println("  " + v);
        }
    }
}
