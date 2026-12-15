//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que aproxime el número e sumando 1/0! + 1/1! + 1/2! + ... + 1/n!
//y compruebe que con 20 términos coincide con Math.E.

//Nombre de la clase
public class NumeroE {

    // Método que aproxima e con n + 1 términos
    static double aproximarE(int n) {
        double suma = 0;
        double termino = 1; // 1/0! vale 1
        for (int k = 0; k <= n; k++) {
            suma += termino;
            termino /= (k + 1); // Pasamos de 1/k! a 1/(k+1)! sin calcular el factorial entero
        }
        return suma;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos variables
        int[] terminos = {1, 2, 5, 10, 20};
        int fallos = 0;

        // Mostramos cómo se acerca a e
        System.out.println("---NÚMERO E---");
        for (int n : terminos) {
            System.out.println("n = " + n + " -> " + aproximarE(n));
        }
        System.out.println("Math.E = " + Math.E);
        if (Math.abs(aproximarE(20) - Math.E) > 1e-12) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
