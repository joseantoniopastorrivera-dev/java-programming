//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule el producto escalar de dos arrays del mismo tamaño:
//la suma de multiplicar cada posición de uno por la misma posición del otro.

//Nombre de la clase
public class ProductoEscalar {

    // Método que calcula el producto escalar
    static int productoEscalar(int[] a, int[] b) {
        int suma = 0;
        for (int i = 0; i < a.length; i++) {
            suma += a[i] * b[i];
        }
        return suma;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] as = {{1, 2, 3}, {}, {-1, 2}};
        int[][] bs = {{4, 5, 6}, {}, {3, 4}};
        int[] esperado = {32, 0, 5};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---PRODUCTO ESCALAR---");
        for (int i = 0; i < as.length; i++) {
            int r = productoEscalar(as[i], bs[i]);
            System.out.println("Caso " + (i + 1) + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
