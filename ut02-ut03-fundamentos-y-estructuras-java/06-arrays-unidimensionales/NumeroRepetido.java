//Autor: JAPR
//Fecha: 20/Dic/2026
//Escribe un programa que encuentre el primer número repetido de un array de enteros entre 0 y 99.
//Usa un array de booleanos como "lista de vistos": la posición i dice si ya ha salido el número i.
//Si no hay ninguno repetido, devuelve -1.
//Ejemplo: {4, 8, 2, 8, 4} -> 8 (es el primero que vuelve a salir).

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class NumeroRepetido {

    // MÉTODO QUE BUSCA EL PRIMER REPETIDO
    static int primerRepetido(int[] numeros) {
        // Creamos la lista de vistos (todas las posiciones empiezan en false)
        boolean[] visto = new boolean[100];
        // Recorremos el array marcando cada número
        for (int numero : numeros) {
            if (visto[numero]) {
                return numero; // Ya lo habíamos marcado, así que es el primero que se repite
            }
            visto[numero] = true;
        }
        return -1;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        int[][] arrays = {{4, 8, 2, 8, 4}, {1, 2, 3, 4}, {0, 0}, {99, 5, 99}};
        int[] esperado = {8, -1, 0, 99};
        int fallos = 0;

        // Comprobamos cada caso
        System.out.println("---PRIMER NÚMERO REPETIDO---");
        for (int i = 0; i < arrays.length; i++) {
            int resultado = primerRepetido(arrays[i]);
            System.out.println(Arrays.toString(arrays[i]) + " -> " + resultado);
            if (resultado != esperado[i]) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
