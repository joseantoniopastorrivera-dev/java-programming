//Autor: JAPR
//Fecha: 30/Nov/2026
//NumerosRomanos.java (ampliación de manipulación de Strings)
//Enunciado: convertir números del 1 al 3999 a romanos y al revés. Al leer, rechazar los romanos
//mal escritos (IIII, VX, MMMM…): un romano es válido si al convertirlo a número y otra vez a
//romano sale exactamente el mismo texto. Comprobar los 3999 números en los dos sentidos.
//Ejecutar: javac NumerosRomanos.java && java NumerosRomanos

public class NumerosRomanos {
    // Tablas paralelas, de mayor a menor, incluyendo las restas (CM, CD, XC…)
    static final int[] VALORES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    static final String[] SIMBOLOS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

    // Método voraz: se resta el mayor valor posible tantas veces como quepa
    static String aRomano(int n) {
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

    // Si una cifra es menor que la siguiente, resta (IV = 5 - 1); si no, suma
    static int aNumero(String romano) {
        String r = romano.trim().toUpperCase();
        if (r.isEmpty()) {
            throw new IllegalArgumentException("Texto vacío");
        }
        int total = 0;
        for (int i = 0; i < r.length(); i++) {
            int actual = valor(r.charAt(i));
            boolean haySiguiente = i + 1 < r.length();
            if (haySiguiente && actual < valor(r.charAt(i + 1))) {
                total -= actual;
            } else {
                total += actual;
            }
        }
        // Comprobación de forma canónica: "IIII" daría 4, pero 4 se escribe "IV"
        if (total < 1 || total > 3999 || !aRomano(total).equals(r)) {
            throw new IllegalArgumentException("\"" + romano + "\" no es un romano bien escrito");
        }
        return total;
    }

    public static void main(String[] args) {
        int[] ejemplos = {4, 9, 14, 40, 90, 400, 1994, 2026, 3999};
        for (int n : ejemplos) {
            System.out.printf("%4d = %s%n", n, aRomano(n));
        }

        int fallos = 0;
        for (int n = 1; n <= 3999; n++) {
            if (aNumero(aRomano(n)) != n) {
                fallos++;
            }
        }
        System.out.println("\nIda y vuelta del 1 al 3999: " + fallos + " fallos");

        System.out.println("mcmxcix = " + aNumero("mcmxcix")); // Minúsculas: se aceptan

        String[] malos = {"IIII", "VX", "MMMM", "IC", "ABC", ""};
        for (String m : malos) {
            try {
                aNumero(m);
                System.out.println("FALLO: \"" + m + "\" debería rechazarse");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
