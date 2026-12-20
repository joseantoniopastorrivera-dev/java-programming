//Autor: JAPR
//Fecha: 20/Dic/2026
//Escribe un programa que calcule la mayor suma de k elementos seguidos de un array.
//Usa la técnica de la ventana deslizante: en vez de volver a sumar los k elementos cada vez,
//resta el que sale de la ventana y suma el que entra.
//Ejemplo: {2, 1, 5, 1, 3, 2} con k = 3 -> 9 (5 + 1 + 3).

//Nombre de la clase
public class SumaMaximaVentana {

    // MÉTODO DE LA VENTANA DESLIZANTE
    static int sumaMaxima(int[] numeros, int k) {
        // Sumamos la primera ventana completa
        int suma = 0;
        for (int i = 0; i < k; i++) {
            suma += numeros[i];
        }
        int maxima = suma;
        // Desplazamos la ventana una posición cada vez
        for (int i = k; i < numeros.length; i++) {
            suma += numeros[i] - numeros[i - k]; // Entra numeros[i] y sale el que se queda atrás
            if (suma > maxima) {
                maxima = suma;
            }
        }
        return maxima;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        int[][] arrays = {{2, 1, 5, 1, 3, 2}, {1, 2, 3, 4, 5}, {-3, -1, -2, -5}, {7}};
        int[] ventanas = {3, 2, 2, 1};
        int[] esperado = {9, 9, -3, 7};
        int fallos = 0;

        // Comprobamos cada caso
        System.out.println("---SUMA MÁXIMA EN VENTANA---");
        for (int i = 0; i < arrays.length; i++) {
            int resultado = sumaMaxima(arrays[i], ventanas[i]);
            System.out.println(java.util.Arrays.toString(arrays[i]) + " k=" + ventanas[i] + " -> " + resultado);
            if (resultado != esperado[i]) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
