//Autor: JAPR
//Fecha: 03/Dic/2026
//Dado un array ordenado de menor a mayor y un número objetivo, encuentra dos posiciones cuyos valores
//sumen el objetivo. Hazlo de dos formas y cuenta las comparaciones de cada una:
//  a) fuerza bruta: probar todas las parejas (dos bucles anidados);
//  b) dos punteros: uno al principio y otro al final que se van acercando.
//Ejemplo: {1, 3, 4, 6, 8, 11} con objetivo 10 -> posiciones 2 y 3 (4 + 6).

//Nombre de la clase
public class ParejaSuma {

    // Contador de comparaciones para ver qué método trabaja menos
    static int comparaciones;

    // MÉTODO DE FUERZA BRUTA
    static int[] fuerzaBruta(int[] v, int objetivo) {
        comparaciones = 0;
        for (int i = 0; i < v.length; i++) {
            for (int j = i + 1; j < v.length; j++) { // j empieza en i + 1 para no repetir parejas
                comparaciones++;
                if (v[i] + v[j] == objetivo) {
                    return new int[] {i, j};
                }
            }
        }
        return null; // null significa que no hay ninguna pareja
    }

    // MÉTODO DE LOS DOS PUNTEROS
    static int[] dosPunteros(int[] v, int objetivo) {
        comparaciones = 0;
        int izq = 0;
        int der = v.length - 1;
        // Mientras los punteros no se crucen, miramos la suma
        while (izq < der) {
            comparaciones++;
            int suma = v[izq] + v[der];
            if (suma == objetivo) {
                return new int[] {izq, der};
            } else if (suma < objetivo) {
                izq++; // Nos falta: movemos el de la izquierda a un número mayor
            } else {
                der--; // Nos pasamos: movemos el de la derecha a un número menor
            }
        }
        return null;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos el array ordenado y los objetivos
        int[] v = {1, 3, 4, 6, 8, 11, 15, 20};
        int[] objetivos = {10, 35, 2};
        int fallos = 0;

        // Probamos los dos métodos con cada objetivo
        System.out.println("---PAREJA QUE SUMA---");
        for (int obj : objetivos) {
            int[] a = fuerzaBruta(v, obj);
            int compA = comparaciones;
            int[] b = dosPunteros(v, obj);
            int compB = comparaciones;
            System.out.println("Objetivo " + obj + ": fuerza bruta " + texto(v, a) + " (" + compA
                    + " comparaciones), dos punteros " + texto(v, b) + " (" + compB + " comparaciones)");
            // Las dos formas tienen que coincidir en si hay o no solución, y la solución debe sumar bien
            if ((a == null) != (b == null)) fallos++;
            if (b != null && v[b[0]] + v[b[1]] != obj) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }

    // MÉTODO AUXILIAR PARA MOSTRAR EL RESULTADO
    static String texto(int[] v, int[] r) {
        return r == null ? "sin pareja" : "[" + r[0] + "," + r[1] + "] = " + v[r[0]] + "+" + v[r[1]];
    }
}
