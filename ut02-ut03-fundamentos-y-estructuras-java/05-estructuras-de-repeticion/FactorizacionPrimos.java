//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que descomponga un número mayor que 1 en factores primos con potencias.
//Se divide entre 2, 3, 4... mientras se pueda; basta con llegar hasta la raíz cuadrada del número que queda.
//Ejemplo: 360 -> "2^3 x 3^2 x 5" y 97 -> "97" (es primo).

//Nombre de la clase
public class FactorizacionPrimos {

    // MÉTODO QUE DEVUELVE LA FACTORIZACIÓN COMO TEXTO
    static String factorizar(int n) {
        if (n < 2) {
            return "sin factores"; // 0 y 1 no se descomponen
        }
        StringBuilder sb = new StringBuilder();
        // d * d <= n: si n no tiene divisores hasta su raíz, lo que queda es primo
        for (int d = 2; d <= n / d; d++) {
            int exponente = 0;
            while (n % d == 0) {
                n /= d;        // Quitamos el factor todas las veces que esté
                exponente++;
            }
            if (exponente > 0) {
                // Separador solo entre factores, no delante del primero
                if (sb.length() > 0) sb.append(" x ");
                sb.append(d);
                if (exponente > 1) sb.append('^').append(exponente);
            }
        }
        // Lo que sobra (si no es 1) es un primo mayor que la raíz
        if (n > 1) {
            if (sb.length() > 0) sb.append(" x ");
            sb.append(n);
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los números de prueba y lo que debería salir
        int[] numeros = {360, 97, 2, 1024, 1001, 1, 2147483647};
        String[] esperado = {"2^3 x 3^2 x 5", "97", "2", "2^10", "7 x 11 x 13", "sin factores", "2147483647"};
        int fallos = 0;

        System.out.println("---FACTORIZACIÓN EN PRIMOS---");
        for (int i = 0; i < numeros.length; i++) {
            String r = factorizar(numeros[i]);
            System.out.println(numeros[i] + " = " + r);
            if (!r.equals(esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
