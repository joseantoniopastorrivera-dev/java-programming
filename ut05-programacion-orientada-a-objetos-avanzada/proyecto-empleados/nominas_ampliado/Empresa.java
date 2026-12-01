//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase Empresa.java
//Empresa que gestiona la plantilla: contratar, despedir, masa salarial, ordenaciones y recuento por tipo.

//Carpeta a la que pertenece
package nominas_ampliado;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

//Nombre de la clase
public class Empresa {

    // 1.Atributos
    private final String nombre;
    private final List<Empleado> plantilla = new ArrayList<>();

    // 2.Constructor
    public Empresa(String nombre) {
        this.nombre = nombre;
    }

    // 3.Getters
    public String getNombre() { return nombre; }

    // 4.Métodos
    // MÉTODO PARA CONTRATAR
    public void contratar(Empleado e) {
        // Comprobamos que el DNI no está repetido
        for (Empleado actual : plantilla) {
            if (actual.getDni().equals(e.getDni())) { // equals compara el texto; == compararía referencias
                throw new IllegalArgumentException("Ya hay un empleado con DNI " + e.getDni());
            }
        }
        plantilla.add(e);
    }

    // MÉTODO PARA DESPEDIR
    // Usamos Iterator porque es la forma segura de borrar mientras se recorre (con for-each daría ConcurrentModificationException)
    public boolean despedir(String dni) {
        Iterator<Empleado> it = plantilla.iterator();
        while (it.hasNext()) {
            if (it.next().getDni().equalsIgnoreCase(dni)) {
                it.remove(); // Borra el último elemento devuelto por next()
                return true;
            }
        }
        return false;
    }

    // Sumamos los brutos de toda la plantilla
    public double masaSalarial() {
        double total = 0;
        for (Empleado e : plantilla) {
            total += e.salarioBruto(); // Cada uno usa su versión: polimorfismo
        }
        return total;
    }

    // Devolvemos una copia ordenada por sueldo, sin tocar el orden de la plantilla original
    public List<Empleado> ordenadosPorSueldo() {
        List<Empleado> copia = new ArrayList<>(plantilla);
        // comparingDouble compara por el bruto y reversed() invierte el orden (de mayor a menor)
        copia.sort(Comparator.comparingDouble(Empleado::salarioBruto).reversed());
        return copia;
    }

    // Orden natural (compareTo de Empleado): por DNI
    public List<Empleado> ordenadosPorDni() {
        List<Empleado> copia = new ArrayList<>(plantilla);
        Collections.sort(copia);
        return copia;
    }

    // Contamos empleados por clase. Usamos TreeMap para que salga en orden alfabético
    public Map<String, Integer> contarPorTipo() {
        Map<String, Integer> cuenta = new TreeMap<>();
        for (Empleado e : plantilla) {
            String tipo = e.getClass().getSimpleName();
            cuenta.put(tipo, cuenta.getOrDefault(tipo, 0) + 1);
        }
        return cuenta;
    }

    // Buscamos el mejor pagado
    public Empleado mejorPagado() {
        if (plantilla.isEmpty()) {
            throw new IllegalStateException("La empresa no tiene empleados");
        }
        // Collections.max con un Comparator devuelve el mayor según ese criterio
        return Collections.max(plantilla, Comparator.comparingDouble(Empleado::salarioBruto));
    }

    // Devolvemos la plantilla como vista de solo lectura: desde fuera no se puede añadir
    public List<Empleado> getPlantilla() {
        return Collections.unmodifiableList(plantilla);
    }
}
