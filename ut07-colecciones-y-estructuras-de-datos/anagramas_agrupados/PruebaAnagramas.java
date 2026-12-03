//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaAnagramas.java
//Agrupa una lista de palabras y comprueba los grupos de anagramas.

//Carpeta a la que pertenece
package anagramas_agrupados;

//Importamos las clases que necesitamos
import java.util.Arrays;
import java.util.List;
import java.util.Map;

//Nombre de la clase
public class PruebaAnagramas {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos las palabras
        List<String> palabras = Arrays.asList("Roma", "amor", "mora", "ramo", "Omar", "saco", "cosa", "caso",
                "árbol", "labor", "Java", "perro");

        // Agrupamos y mostramos todos los grupos
        AgrupadorAnagramas a = new AgrupadorAnagramas();
        Map<String, List<String>> grupos = a.agrupar(palabras);
        System.out.println("---TODOS LOS GRUPOS---");
        for (Map.Entry<String, List<String>> e : grupos.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }

        // Mostramos solo los grupos de 2 o más
        System.out.println("\n--GRUPOS DE ANAGRAMAS--");
        List<List<String>> grandes = a.soloGrupos(2);
        System.out.println(grandes);

        // Veredicto final: 3 grupos (amor x5, caso x3, árbol/labor) y 5 claves en total
        boolean ok = grandes.size() == 3 && grandes.get(0).size() == 5 && grupos.size() == 5;
        ok = ok && !AgrupadorAnagramas.clave("año").equals(AgrupadorAnagramas.clave("ano")); // La ñ no es una n
        System.out.println(ok ? "\nTodas las pruebas correctas" : "\nHay fallos");
    }
}
