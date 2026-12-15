//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si un número es un cuadrado perfecto (16 = 4 * 4) sin usar Math.sqrt.

//Nombre de la clase
public class CuadradoPerfecto {

    // Método que comprueba si un número es cuadrado perfecto
    static boolean esCuadrado(int n) {
        for (int i = 0; i * i <= n; i++) { // Paramos en cuanto el cuadrado se pasa del número
            if (i * i == n) return true;
        }
        return false;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {0, 1, 16, 15, 144, 50};
        boolean[] esperado = {true, true, true, false, true, false};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CUADRADOS PERFECTOS---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esCuadrado(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
