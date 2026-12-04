//Autor: JAPR
//Fecha: 30/Nov/2026
//Realiza un programa que convierta números enteros no negativos entre cualquier base de 2 a 36 SIN usar
//Integer.toString(n, base) ni Integer.parseInt(s, base). Usa esos métodos de Java solo para comprobar
//que el resultado es correcto, probando con 1000 números aleatorios en bases aleatorias.

//Importamos Random para los números aleatorios
import java.util.Random;

//Nombre de la clase
public class ConversorBases {

    // Constante con todas las cifras posibles, hasta base 36
    static final String DIGITOS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    // MÉTODO DE DECIMAL A BASE
    // Dividimos entre la base y apuntamos los restos, que salen al revés
    static String aBase(long n, int base) {
        // Comprobamos los datos
        comprobarBase(base);
        if (n < 0) {
            throw new IllegalArgumentException("Solo números no negativos");
        }
        if (n == 0) {
            return "0";
        }
        // Vamos sacando las cifras
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            sb.append(DIGITOS.charAt((int) (n % base))); // El resto es la cifra de menos peso
            n /= base;
        }
        return sb.reverse().toString(); // Le damos la vuelta porque las hemos sacado de derecha a izquierda
    }

    // MÉTODO DE BASE A DECIMAL
    // Usamos el método de Horner: resultado = resultado × base + cifra
    static long desdeBase(String texto, int base) {
        // Comprobamos los datos
        comprobarBase(base);
        if (texto.isEmpty()) {
            throw new IllegalArgumentException("Texto vacío");
        }
        long resultado = 0;
        // Recorremos las cifras de izquierda a derecha
        for (char c : texto.toUpperCase().toCharArray()) {
            int valor = DIGITOS.indexOf(c);
            if (valor < 0 || valor >= base) { // La cifra no existe en esa base (por ejemplo un 2 en binario)
                throw new IllegalArgumentException("'" + c + "' no es una cifra válida en base " + base);
            }
            try {
                // multiplyExact y addExact lanzan ArithmeticException si el resultado no cabe en un long
                resultado = Math.addExact(Math.multiplyExact(resultado, base), valor);
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException("\"" + texto + "\" es demasiado grande para un long");
            }
        }
        return resultado;
    }

    // Método que comprueba que la base está entre 2 y 36
    static void comprobarBase(int base) {
        if (base < 2 || base > 36) {
            throw new IllegalArgumentException("Base fuera de 2-36: " + base);
        }
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Mostramos algunos ejemplos
        System.out.println("255 en binario:     " + aBase(255, 2));
        System.out.println("255 en hexadecimal: " + aBase(255, 16));
        System.out.println("2026 en octal:      " + aBase(2026, 8));
        System.out.println("\"ZZ\" en base 36:    " + desdeBase("ZZ", 36));
        System.out.println("\"1010\" de base 2 a base 3: " + aBase(desdeBase("1010", 2), 3));

        // Hacemos una prueba masiva comparando con los métodos de Java
        Random r = new Random(2026);
        int fallos = 0;
        for (int i = 0; i < 1000; i++) {
            int n = r.nextInt(Integer.MAX_VALUE); // Hasta el mayor int
            int base = 2 + r.nextInt(35);          // Base entre 2 y 36
            String nuestro = aBase(n, base);
            if (!nuestro.equalsIgnoreCase(Integer.toString(n, base)) || desdeBase(nuestro, base) != n) {
                fallos++;
            }
        }
        System.out.println("\nPrueba con 1000 aleatorios: " + fallos + " fallos");

        // Probamos los errores
        String[][] malos = {{"102", "2"}, {"G", "16"}, {"10", "40"}, {"ZZZZZZZZZZZZZZ", "36"}};
        for (String[] m : malos) {
            try {
                desdeBase(m[0], Integer.parseInt(m[1]));
                fallos++; // Si llegamos aquí, no ha lanzado el error que esperábamos
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        // Comprobamos los ejemplos con resultados conocidos
        if (!aBase(255, 2).equals("11111111") || !aBase(255, 16).equals("FF") || desdeBase("ZZ", 36) != 1295) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
