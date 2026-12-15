//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que compare la división entera / y el resto % con Math.floorDiv y Math.floorMod.
//Con negativos no dan lo mismo: / redondea hacia el cero y floorDiv hacia abajo.

//Nombre de la clase
public class DivisionConNegativos {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba (dividendo, divisor) y lo que esperamos de floorDiv y floorMod
        int[][] casos = {{7, 2}, {-7, 2}, {7, -2}, {-7, -2}};
        int[] esperadoDiv = {3, -4, -4, 3};
        int[] esperadoMod = {1, 1, -1, -1};
        int fallos = 0;

        // Recorremos los casos y mostramos las dos formas
        System.out.println("---DIVISIÓN CON NEGATIVOS---");
        for (int i = 0; i < casos.length; i++) {
            int a = casos[i][0];
            int b = casos[i][1];
            int div = Math.floorDiv(a, b);
            int mod = Math.floorMod(a, b); // floorMod siempre tiene el signo del divisor
            System.out.println(a + " y " + b + " -> / " + (a / b) + ", % " + (a % b) + ", floorDiv " + div + ", floorMod " + mod);
            if (div != esperadoDiv[i] || mod != esperadoMod[i]) fallos++;
            if (div * b + mod != a) fallos++; // Se sigue cumpliendo dividendo = cociente * divisor + resto
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
