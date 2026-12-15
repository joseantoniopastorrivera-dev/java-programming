//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que redondee un número al múltiplo de m más cercano con Math.round.
//Por ejemplo, 17 redondeado a múltiplos de 5 es 15, y 18 es 20.

//Nombre de la clase
public class RedondeoMultiplo {

    // Método que redondea al múltiplo más cercano
    static int redondear(int n, int m) {
        return (int) (Math.round((double) n / m) * m); // Pasamos a double para que la división no sea entera
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba (número, múltiplo) y lo que esperamos
        int[][] casos = {{17, 5}, {18, 5}, {25, 10}, {0, 7}};
        int[] esperado = {15, 20, 30, 0};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---REDONDEO A MÚLTIPLO---");
        for (int i = 0; i < casos.length; i++) {
            int r = redondear(casos[i][0], casos[i][1]);
            System.out.println(casos[i][0] + " a múltiplos de " + casos[i][1] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
