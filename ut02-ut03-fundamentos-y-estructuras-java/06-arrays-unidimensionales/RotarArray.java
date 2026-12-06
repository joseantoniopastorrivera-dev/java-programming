//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que rote un array k posiciones a la derecha sin usar un segundo array.
//Truco: se da la vuelta al array entero, luego a los k primeros y luego al resto.
//Ejemplo: {1,2,3,4,5} rotado 2 -> {4,5,1,2,3}. Si k es negativo, rota a la izquierda.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class RotarArray {

    // MÉTODO QUE DA LA VUELTA A UN TROZO DEL ARRAY (de desde a hasta, ambos incluidos)
    static void invertir(int[] v, int desde, int hasta) {
        while (desde < hasta) {
            int aux = v[desde]; // Intercambio clásico con variable auxiliar
            v[desde] = v[hasta];
            v[hasta] = aux;
            desde++;
            hasta--;
        }
    }

    // MÉTODO QUE ROTA k POSICIONES A LA DERECHA
    static void rotar(int[] v, int k) {
        int n = v.length;
        if (n == 0) {
            return; // Nada que rotar (y evitamos dividir entre 0 en el módulo)
        }
        // Rotar n posiciones deja el array igual, así que solo cuenta el resto
        // Sumamos n antes del segundo % para que un k negativo quede entre 0 y n-1
        k = ((k % n) + n) % n;
        invertir(v, 0, n - 1);
        invertir(v, 0, k - 1);
        invertir(v, k, n - 1);
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Declaramos los casos: array, k y resultado esperado
        int[][] arrays = {{1, 2, 3, 4, 5}, {1, 2, 3, 4, 5}, {1, 2, 3}, {7}, {}, {1, 2, 3, 4, 5}};
        int[] ks = {2, 7, 3, 4, 3, -1};
        int[][] esperado = {{4, 5, 1, 2, 3}, {4, 5, 1, 2, 3}, {1, 2, 3}, {7}, {}, {2, 3, 4, 5, 1}};

        System.out.println("---ROTAR ARRAY---");
        for (int i = 0; i < arrays.length; i++) {
            String antes = Arrays.toString(arrays[i]);
            rotar(arrays[i], ks[i]); // Rota el propio array: no devuelve nada
            System.out.println(antes + " rotado " + ks[i] + " -> " + Arrays.toString(arrays[i]));
            if (!Arrays.equals(arrays[i], esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
