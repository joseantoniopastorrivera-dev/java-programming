//Autor: JAPR
//Fecha: 01/Dic/2026
//Realiza un programa que genere contraseñas aleatorias de la longitud pedida que tengan siempre al menos
//una mayúscula, una minúscula, un número y un símbolo, colocados en posiciones al azar. Usa SecureRandom
//(Random no es adecuado para contraseñas porque se puede predecir) y calcula la "entropía" en bits:
//longitud × log2(número de caracteres posibles).

//Importamos SecureRandom
import java.security.SecureRandom;

//Nombre de la clase
public class GeneradorContrasenas {

    // Constantes con los caracteres de cada tipo
    static final String MAYUS = "ABCDEFGHJKLMNPQRSTUVWXYZ";  // Sin I ni O porque se confunden con 1 y 0
    static final String MINUS = "abcdefghijkmnopqrstuvwxyz"; // Sin l
    static final String NUMEROS = "23456789";                // Sin 0 ni 1
    static final String SIMBOLOS = "!@#$%&*?-_+=";
    static final String TODOS = MAYUS + MINUS + NUMEROS + SIMBOLOS;

    // SecureRandom usa una fuente de aleatoriedad del sistema operativo: no se puede adivinar la siguiente
    static final SecureRandom AZAR = new SecureRandom();

    // Método que elige un carácter al azar de un texto
    static char alAzar(String de) {
        return de.charAt(AZAR.nextInt(de.length()));
    }

    // MÉTODO PARA GENERAR LA CONTRASEÑA
    static String generar(int longitud) {
        // Comprobamos la longitud mínima
        if (longitud < 8) {
            throw new IllegalArgumentException("Mínimo 8 caracteres");
        }
        char[] c = new char[longitud];
        c[0] = alAzar(MAYUS);    // Con los cuatro primeros garantizamos un carácter de cada tipo
        c[1] = alAzar(MINUS);
        c[2] = alAzar(NUMEROS);
        c[3] = alAzar(SIMBOLOS);
        for (int i = 4; i < longitud; i++) {
            c[i] = alAzar(TODOS); // El resto los sacamos de cualquier tipo
        }
        // Barajamos con Fisher-Yates: si no, siempre empezaría por mayúscula, minúscula, número y símbolo
        for (int i = longitud - 1; i > 0; i--) {
            int j = AZAR.nextInt(i + 1);
            char aux = c[i];
            c[i] = c[j];
            c[j] = aux;
        }
        return new String(c);
    }

    // Método que comprueba que la contraseña tiene un carácter de cada tipo
    static boolean cumple(String p) {
        return p.matches(".*[A-Z].*") && p.matches(".*[a-z].*") && p.matches(".*\\d.*") && p.matches(".*[^A-Za-z0-9].*");
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Generamos contraseñas de varias longitudes y mostramos su entropía
        for (int longitud : new int[] {8, 12, 16, 24}) { // Creamos el array en el propio for
            String p = generar(longitud);
            double bits = longitud * (Math.log(TODOS.length()) / Math.log(2)); // log2(x) = ln(x) / ln(2)
            System.out.printf("%2d caracteres: %-26s ~%.0f bits%n", longitud, p, bits);
        }

        // Generamos 10.000 contraseñas y comprobamos que cumplen las reglas
        int fallos = 0;
        int empiezaPorMayuscula = 0;
        for (int i = 0; i < 10000; i++) {
            String p = generar(10);
            if (!cumple(p) || p.length() != 10) fallos++;
            if (Character.isUpperCase(p.charAt(0))) empiezaPorMayuscula++;
        }
        System.out.println("\n10.000 contraseñas: " + fallos + " no cumplen las reglas");
        // Si el barajado funciona, empezar por mayúscula no debería pasar siempre (sin barajar sería el 100 %)
        System.out.printf("Empiezan por mayúscula: %.1f %%%n", empiezaPorMayuscula / 100.0);

        // Probamos el error con una longitud demasiado corta
        try {
            generar(5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
