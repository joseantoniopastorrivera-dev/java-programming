//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase FusionIntervalos.java
//Une los intervalos que se solapan de una lista (merge intervals) y devuelve el resultado ordenado.

//Carpeta a la que pertenece
package intervalo_ampliado;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//Nombre de la clase
public final class FusionIntervalos {

    // 1.Constructor
    private FusionIntervalos() { } // Lo hacemos privado porque es una clase de utilidad y no se crean objetos

    // 2.Métodos
    // MÉTODO PARA FUSIONAR
    // Devolvemos una lista nueva con los solapados unidos. No modificamos la lista recibida
    public static List<Intervalo> fusionar(List<Intervalo> entrada) {
        // Hacemos una copia para no desordenar la lista del que nos llama y la ordenamos
        List<Intervalo> ordenados = new ArrayList<>(entrada);
        Collections.sort(ordenados);  // Usa compareTo: quedan ordenados por mínimo

        // Recorremos los intervalos ordenados
        List<Intervalo> resultado = new ArrayList<>();
        for (Intervalo actual : ordenados) {
            if (resultado.isEmpty()) {    // El primero entra tal cual
                resultado.add(actual);
                continue;                 // continue salta a la siguiente vuelta del bucle
            }
            int ultimoIndice = resultado.size() - 1;
            Intervalo ultimo = resultado.get(ultimoIndice);
            if (ultimo.seSolapa(actual)) {
                // Como están ordenados, solo puede solaparse con el último que hemos añadido
                resultado.set(ultimoIndice, ultimo.union(actual)); // set reemplaza esa posición
            } else {
                resultado.add(actual);    // Hay hueco entre medias: empezamos un grupo nuevo
            }
        }
        return resultado; // Coste: O(n log n) por la ordenación; el recorrido es O(n)
    }
}
