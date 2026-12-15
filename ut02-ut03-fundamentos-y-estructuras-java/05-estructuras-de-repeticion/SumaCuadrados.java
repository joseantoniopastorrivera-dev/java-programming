//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que sume los cuadrados de 1 a n con un bucle y compruebe, para n de 0 a 50,
//que coincide con la fórmula n * (n + 1) * (2n + 1) / 6.

//Nombre de la clase
public class SumaCuadrados {

    // Método que suma los cuadrados con un bucle
    static int sumaCuadrados(int n) {
        int suma = 0;
        for (int i = 1; i <= n; i++) suma += i * i;
        return suma;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos variables
        int fallos = 0;

        // Comparamos el bucle con la fórmula para cada n
        System.out.println("---SUMA DE CUADRADOS---");
        for (int n = 0; n <= 50; n++) {
            int r = sumaCuadrados(n);
            int formula = n * (n + 1) * (2 * n + 1) / 6; // Dividimos al final para que la división sea exacta
            if (n % 10 == 0) System.out.println("n = " + n + " -> " + r);
            if (r != formula) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
