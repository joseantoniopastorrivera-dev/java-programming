//Autor: JAPR
//Fecha: 30/Nov/2026
//Realiza un programa que convierta números del 1 al 3999 a romanos y al revés. Al leer, rechaza los romanos
//mal escritos (IIII, VX, MMMM…): un romano es válido si al convertirlo a número y otra vez a romano sale
//exactamente el mismo texto. Comprueba los 3999 números en los dos sentidos.

//Nombre de la clase
public class NumerosRomanos {

    // Tablas paralelas, de mayor a menor, incluyendo las restas (CM, CD, XC…)
    static final int[] VALORES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    static final String[] SIMBOLOS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

    // MÉTODO DE NÚMERO A ROMANO
    // Método voraz: restamos el mayor valor posible tantas veces como quepa
    static String aRomano(int n) {
        // Comprobamos el rango
        if (n < 1 || n > 3999) {
            throw new IllegalArgumentException("Solo del 1 al 3999: " + n);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < VALORES.length; i++) {
            while (n >= VALORES[i]) {
                sb.append(SIMBOLOS[i]);
                n -= VALORES[i];
            }
        }
        return sb.toString();
    }

    // Método que devuelve el valor de cada cifra romana
    static int valor(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: throw new IllegalArgumentException("'" + c + "' no es una cifra romana");
        }
    }

    // MÉTODO DE ROMANO A NÚMERO
    // Si una cifra es menor que la siguiente, restamos (IV = 5 - 1); si no, sumamos
    static int aNumero(String romano) {
        // Quitamos espacios y lo pasamos a mayúsculas
        String r = romano.trim().toUpperCase();
        if (r.isEmpty()) {
            throw new IllegalArgumentException("Texto vacío");
        }
        int total = 0;
        // Recorremos las cifras sumando o restando
        for (int i = 0; i < r.length(); i++) {
            int actual = valor(r.charAt(i));
            boolean haySiguiente = i + 1 < r.length();
            if (haySiguiente && actual < valor(r.charAt(i + 1))) {
                total -= actual;
            } else {
                total += actual;
            }
        }
        // Comprobamos que está bien escrito: "IIII" daría 4, pero 4 se escribe "IV"
        if (total < 1 || total > 3999 || !aRomano(total).equals(r)) {
            throw new IllegalArgumentException("\"" + romano + "\" no es un romano bien escrito");
        }
        return total;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Mostramos algunos ejemplos
        int[] ejemplos = {4, 9, 14, 40, 90, 400, 1994, 2026, 3999};
        for (int n : ejemplos) {
            System.out.printf("%4d = %s%n", n, aRomano(n));
        }

        // Comprobamos la ida y vuelta de todos los números
        int fallos = 0;
        for (int n = 1; n <= 3999; n++) {
            if (aNumero(aRomano(n)) != n) {
                fallos++;
            }
        }
        System.out.println("\nIda y vuelta del 1 al 3999: " + fallos + " fallos");

        System.out.println("mcmxcix = " + aNumero("mcmxcix")); // Las minúsculas también las aceptamos

        // Probamos romanos mal escritos
        String[] malos = {"IIII", "VX", "MMMM", "IC", "ABC", ""};
        for (String m : malos) {
            try {
                aNumero(m);
                System.out.println("FALLO: \"" + m + "\" debería rechazarse");
                fallos++;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        // Comprobamos dos ejemplos conocidos
        if (!aRomano(1994).equals("MCMXCIV") || aNumero("mcmxcix") != 1999) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
