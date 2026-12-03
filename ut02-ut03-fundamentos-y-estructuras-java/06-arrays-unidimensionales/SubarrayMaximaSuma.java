//Autor: JAPR
//Fecha: 03/Dic/2026
//Dado un array con números positivos y negativos, encuentra el tramo de posiciones consecutivas cuya suma
//es la mayor posible y muestra dónde empieza, dónde acaba y cuánto suma.
//Resuélvelo primero probando todos los tramos y después con el algoritmo de Kadane, que lo hace en una
//sola pasada, y comprueba que los dos dan la misma suma.
//Ejemplo: {-2, 1, -3, 4, -1, 2, 1, -5, 4} -> tramo de la posición 3 a la 6, suma 6.

//Nombre de la clase
public class SubarrayMaximaSuma {

    // MÉTODO DE FUERZA BRUTA: devuelve {inicio, fin, suma}
    static int[] todosLosTramos(int[] v) {
        int[] mejor = {0, 0, v[0]};
        for (int i = 0; i < v.length; i++) {
            int suma = 0;
            for (int j = i; j < v.length; j++) {
                suma += v[j]; // Vamos alargando el tramo que empieza en i
                if (suma > mejor[2]) {
                    mejor = new int[] {i, j, suma};
                }
            }
        }
        return mejor;
    }

    // MÉTODO DE KADANE
    // Idea: si lo que llevamos acumulado es negativo, nos estorba y es mejor empezar de cero
    static int[] kadane(int[] v) {
        int[] mejor = {0, 0, v[0]};
        int suma = 0;
        int inicio = 0;
        for (int j = 0; j < v.length; j++) {
            if (suma <= 0) {
                suma = v[j];   // Empezamos un tramo nuevo en j
                inicio = j;
            } else {
                suma += v[j];  // Alargamos el tramo actual
            }
            if (suma > mejor[2]) {
                mejor = new int[] {inicio, j, suma};
            }
        }
        return mejor;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los arrays de prueba
        int[][] pruebas = {{-2, 1, -3, 4, -1, 2, 1, -5, 4}, {-3, -1, -2}, {5, -1, 5}};
        int fallos = 0;

        // Comparamos los dos métodos
        System.out.println("---TRAMO DE SUMA MÁXIMA---");
        for (int[] v : pruebas) {
            int[] a = todosLosTramos(v);
            int[] b = kadane(v);
            System.out.println(java.util.Arrays.toString(v) + " -> posiciones " + b[0] + " a " + b[1]
                    + ", suma " + b[2]);
            if (a[2] != b[2]) {
                fallos++;
            }
        }
        if (kadane(pruebas[0])[2] != 6) {
            fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
