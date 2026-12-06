//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que busque las parejas de números amigos menores que un límite.
//Dos números son amigos si la suma de los divisores propios de cada uno da el otro (y no son iguales).
//Ejemplo: 220 y 284. Por debajo de 10000 hay 5 parejas.

//Nombre de la clase
public class NumerosAmigos {

    // MÉTODO QUE SUMA LOS DIVISORES PROPIOS (todos menos el propio número)
    static int sumaDivisores(int n) {
        if (n < 2) {
            return 0;
        }
        int suma = 1; // El 1 divide a todos
        // Los divisores van por parejas (d y n/d), así que basta con llegar a la raíz
        for (int d = 2; d * d <= n; d++) {
            if (n % d == 0) {
                suma += d;
                int pareja = n / d;
                if (pareja != d) {
                    suma += pareja; // En los cuadrados perfectos la raíz no se suma dos veces
                }
            }
        }
        return suma;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Comprobaciones sueltas de la suma de divisores
        if (sumaDivisores(220) != 284) fallos++;
        if (sumaDivisores(284) != 220) fallos++;
        if (sumaDivisores(28) != 28) fallos++; // 28 es perfecto: amigo de sí mismo, no cuenta
        if (sumaDivisores(16) != 15) fallos++; // 1+2+4+8: el 4 solo una vez

        // Buscamos las parejas por debajo de 10000
        System.out.println("---NÚMEROS AMIGOS MENORES QUE 10000---");
        int parejas = 0;
        int primeraA = 0;
        for (int a = 2; a < 10000; a++) {
            int b = sumaDivisores(a);
            // b > a para no contar cada pareja dos veces ni los perfectos
            if (b > a && b < 10000 && sumaDivisores(b) == a) {
                System.out.println(a + " y " + b);
                if (parejas == 0) primeraA = a;
                parejas++;
            }
        }
        if (parejas != 5) fallos++;
        if (primeraA != 220) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
