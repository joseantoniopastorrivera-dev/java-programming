//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule base elevado a exponente sin usar Math.pow, con el método de la
//potencia rápida: si el exponente es par, a^e = (a^2)^(e/2), así damos muchas menos vueltas.

//Nombre de la clase
public class PotenciaRapida {

    // Método que calcula la potencia rápida
    static long potencia(long base, int exponente) {
        long resultado = 1;
        while (exponente > 0) {
            if (exponente % 2 == 1) resultado *= base; // Si el exponente es impar, nos guardamos una base
            base *= base;                               // Elevamos la base al cuadrado
            exponente /= 2;                             // Y partimos el exponente por la mitad
        }
        return resultado;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba (base, exponente) y lo que esperamos
        int[][] casos = {{2, 10}, {3, 5}, {5, 0}, {2, 30}, {7, 3}};
        long[] esperado = {1024, 243, 1, 1073741824L, 343};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---POTENCIA RÁPIDA---");
        for (int i = 0; i < casos.length; i++) {
            long r = potencia(casos[i][0], casos[i][1]);
            System.out.println(casos[i][0] + "^" + casos[i][1] + " = " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
