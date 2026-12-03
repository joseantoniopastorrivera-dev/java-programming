//Autor: JAPR
//Fecha: 03/Dic/2026
//Un número de Armstrong (o narcisista) es igual a la suma de sus cifras elevadas al número de cifras.
//Ejemplo: 153 tiene 3 cifras y 1^3 + 5^3 + 3^3 = 153.
//Escribe un programa que muestre todos los números de Armstrong entre 1 y 100.000 sin pasar el número a texto:
//saca las cifras con % 10 y / 10.

//Nombre de la clase
public class NumerosArmstrong {

    // MÉTODO QUE CUENTA LAS CIFRAS
    static int contarCifras(int n) {
        int cifras = 0;
        do {
            cifras++;
            n /= 10; // Quitamos la última cifra
        } while (n > 0);
        return cifras;
    }

    // MÉTODO QUE ELEVA SIN USAR Math.pow (para trabajar solo con enteros)
    static int potencia(int base, int exp) {
        int r = 1;
        for (int i = 0; i < exp; i++) {
            r *= base;
        }
        return r;
    }

    // MÉTODO QUE COMPRUEBA SI ES DE ARMSTRONG
    static boolean esArmstrong(int n) {
        int k = contarCifras(n);
        int suma = 0;
        int resto = n;
        // Recorremos las cifras de derecha a izquierda
        while (resto > 0) {
            suma += potencia(resto % 10, k); // resto % 10 es la última cifra
            resto /= 10;
        }
        return suma == n;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Buscamos los números de Armstrong
        System.out.println("---NÚMEROS DE ARMSTRONG HASTA 100.000---");
        String encontrados = "";
        for (int n = 1; n <= 100000; n++) {
            if (esArmstrong(n)) {
                encontrados += n + " ";
            }
        }
        System.out.println(encontrados.trim());

        // Veredicto final: la lista conocida es esta
        boolean ok = encontrados.trim().equals("1 2 3 4 5 6 7 8 9 153 370 371 407 1634 8208 9474 54748 92727 93084");
        System.out.println(ok ? "Todas las pruebas correctas" : "Hay fallos");
    }
}
