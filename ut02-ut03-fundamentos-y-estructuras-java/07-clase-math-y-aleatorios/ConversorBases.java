//Autor: JAPR
//Fecha: 30/Nov/2026
//ConversorBases.java (ampliación de la hoja de Math)
//Enunciado: convertir números enteros no negativos entre cualquier base de 2 a 36 SIN usar
//Integer.toString(n, base) ni Integer.parseInt(s, base), y usar esos métodos de Java solo para
//comprobar que el resultado es correcto. Probar con 1000 números aleatorios en bases aleatorias.
//Ejecutar: javac ConversorBases.java && java ConversorBases

import java.util.Random;

public class ConversorBases {
    static final String DIGITOS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ"; // Hasta base 36

    // Decimal → base: se divide entre la base y se apuntan los restos, que salen al revés
    static String aBase(long n, int base) {
        comprobarBase(base);
        if (n < 0) {
            throw new IllegalArgumentException("Solo números no negativos");
        }
        if (n == 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            sb.append(DIGITOS.charAt((int) (n % base))); // El resto es la cifra de menos peso
            n /= base;
        }
        return sb.reverse().toString(); // Se invierte porque se han obtenido de derecha a izquierda
    }

    // Base → decimal, con el método de Horner: resultado = resultado × base + cifra
    static long desdeBase(String texto, int base) {
        comprobarBase(base);
        if (texto.isEmpty()) {
            throw new IllegalArgumentException("Texto vacío");
        }
        long resultado = 0;
        for (char c : texto.toUpperCase().toCharArray()) {
            int valor = DIGITOS.indexOf(c);
            if (valor < 0 || valor >= base) { // Cifra que no existe en esa base (un 2 en binario)
                throw new IllegalArgumentException("'" + c + "' no es una cifra válida en base " + base);
            }
            resultado = resultado * base + valor;
        }
        return resultado;
    }

    static void comprobarBase(int base) {
        if (base < 2 || base > 36) {
            throw new IllegalArgumentException("Base fuera de 2-36: " + base);
        }
    }

    public static void main(String[] args) {
        System.out.println("255 en binario:     " + aBase(255, 2));
        System.out.println("255 en hexadecimal: " + aBase(255, 16));
        System.out.println("2026 en octal:      " + aBase(2026, 8));
        System.out.println("\"ZZ\" en base 36:    " + desdeBase("ZZ", 36));
        System.out.println("\"1010\" de base 2 a base 3: " + aBase(desdeBase("1010", 2), 3));

        // Prueba masiva comparando con los métodos de Java
        Random r = new Random(2026);
        int fallos = 0;
        for (int i = 0; i < 1000; i++) {
            int n = r.nextInt(Integer.MAX_VALUE); // Hasta el mayor int
            int base = 2 + r.nextInt(35);          // 2..36
            String nuestro = aBase(n, base);
            if (!nuestro.equalsIgnoreCase(Integer.toString(n, base)) || desdeBase(nuestro, base) != n) {
                fallos++;
            }
        }
        System.out.println("\nPrueba con 1000 aleatorios: " + fallos + " fallos");

        String[][] malos = {{"102", "2"}, {"G", "16"}, {"10", "40"}};
        for (String[] m : malos) {
            try {
                desdeBase(m[0], Integer.parseInt(m[1]));
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
