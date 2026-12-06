//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que muestre las parejas de primos gemelos (primos que se diferencian en 2) hasta un límite.
//Ejemplo hasta 50: (3,5) (5,7) (11,13) (17,19) (29,31) (41,43). Por debajo de 1000 hay 35 parejas.

//Nombre de la clase
public class PrimosGemelos {

    // MÉTODO QUE DICE SI UN NÚMERO ES PRIMO
    static boolean esPrimo(int n) {
        if (n < 2) return false;
        if (n % 2 == 0) return n == 2; // El único par primo es el 2
        // Probamos solo impares hasta la raíz
        for (int d = 3; d * d <= n; d += 2) {
            if (n % d == 0) return false;
        }
        return true;
    }

    // MÉTODO QUE CUENTA (Y MUESTRA SI SE PIDE) LAS PAREJAS HASTA EL LÍMITE
    static int contarGemelos(int limite, boolean mostrar) {
        int parejas = 0;
        for (int p = 3; p + 2 <= limite; p += 2) { // Empezamos en 3: con el 2 no hay pareja
            if (esPrimo(p) && esPrimo(p + 2)) {
                parejas++;
                if (mostrar) System.out.print("(" + p + "," + (p + 2) + ") ");
            }
        }
        if (mostrar) System.out.println();
        return parejas;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        System.out.println("---PRIMOS GEMELOS HASTA 50---");
        if (contarGemelos(50, true) != 6) fallos++;

        int hastaMil = contarGemelos(1000, false);
        System.out.println("Parejas por debajo de 1000: " + hastaMil);
        if (hastaMil != 35) fallos++;

        // Comprobaciones del método esPrimo
        if (esPrimo(1) || !esPrimo(2) || esPrimo(9) || !esPrimo(97)) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
