//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule la persistencia multiplicativa de un número: cuántas veces hay que
//multiplicar sus cifras hasta quedarnos con una sola. Por ejemplo, 39 -> 27 -> 14 -> 4 tiene persistencia 3.

//Nombre de la clase
public class PersistenciaMultiplicativa {

    // Método que calcula la persistencia
    static int persistencia(long n) {
        int pasos = 0;
        while (n >= 10) { // Seguimos mientras tenga más de una cifra
            long producto = 1;
            while (n > 0) {
                producto *= n % 10;
                n /= 10;
            }
            n = producto;
            pasos++;
        }
        return pasos;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        long[] casos = {39, 999, 4, 25, 77};
        int[] esperado = {3, 4, 0, 2, 4};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---PERSISTENCIA MULTIPLICATIVA---");
        for (int i = 0; i < casos.length; i++) {
            int r = persistencia(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
