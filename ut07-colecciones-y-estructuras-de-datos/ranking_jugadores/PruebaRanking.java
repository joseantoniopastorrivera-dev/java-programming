//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaRanking.java
//Prueba el Ranking con los resultados de varias partidas.

//Carpeta a la que pertenece
package ranking_jugadores;

//Importamos las clases que necesitamos
import java.util.List;
import java.util.Map;

//Nombre de la clase
public class PruebaRanking {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Repartimos los puntos de las partidas
        Ranking r = new Ranking();
        String[] partidas = {"ana:30", "luis:50", "eva:20", "ana:25", "zoe:55", "luis:5", "eva:35"};
        for (String p : partidas) {
            String[] trozos = p.split(":");
            r.sumarPuntos(trozos[0], Integer.parseInt(trozos[1]));
        }

        // Mostramos el orden alfabético
        System.out.println("---ORDEN ALFABÉTICO---");
        System.out.println(r.alfabetico());

        // Mostramos el top 3
        System.out.println("\n--TOP 3--");
        List<Map.Entry<String, Integer>> top = r.top(3);
        for (int i = 0; i < top.size(); i++) {
            System.out.println((i + 1) + ". " + top.get(i).getKey() + " - " + top.get(i).getValue());
        }
        // ana 55, luis 55, zoe 55, eva 55: ¡empate a cuatro! Gana el orden alfabético
        if (!top.get(0).getKey().equals("ana") || !top.get(2).getKey().equals("luis")) fallos++;

        // Desempatamos y comprobamos las posiciones
        r.sumarPuntos("zoe", 1);
        System.out.println("\nZoe suma 1 punto: ahora es " + r.posicion("zoe") + "ª");
        if (r.posicion("zoe") != 1 || r.posicion("eva") != 3 || r.posicion("nadie") != -1) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "\nTodas las pruebas correctas" : "\nFallos: " + fallos);
    }
}
