//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule el máximo común divisor de dos números con el algoritmo de Euclides
//por restas: mientras sean distintos, al mayor se le resta el menor.

//Nombre de la clase
public class McdPorRestas {

    // Método que calcula el MCD por restas
    static int mcd(int a, int b) {
        while (a != b) {
            if (a > b) a -= b; // Restamos el menor al mayor
            else b -= a;
        }
        return a; // Cuando son iguales, ese valor es el MCD
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba (a, b) y lo que esperamos
        int[][] casos = {{48, 18}, {7, 7}, {17, 5}, {100, 75}};
        int[] esperado = {6, 7, 1, 25};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---MCD POR RESTAS---");
        for (int i = 0; i < casos.length; i++) {
            int r = mcd(casos[i][0], casos[i][1]);
            System.out.println("mcd(" + casos[i][0] + ", " + casos[i][1] + ") = " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
