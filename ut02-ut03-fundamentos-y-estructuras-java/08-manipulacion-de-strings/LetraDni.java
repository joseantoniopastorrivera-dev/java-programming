//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule la letra del DNI (el resto de dividir el número entre 23 indica
//la posición en "TRWAGMYFPDXBNJZSQVHLCKE") y que valide un DNI completo de 8 cifras y letra.

//Nombre de la clase
public class LetraDni {

    // Método que calcula la letra
    static char letra(int numero) {
        return "TRWAGMYFPDXBNJZSQVHLCKE".charAt(numero % 23);
    }

    // Método que valida un DNI completo
    static boolean esValido(String dni) {
        if (dni.length() != 9) return false;
        for (int i = 0; i < 8; i++) {
            if (!Character.isDigit(dni.charAt(i))) return false;
        }
        int numero = Integer.parseInt(dni.substring(0, 8)); // Ya sabemos que son cifras, así que no fallará
        return Character.toUpperCase(dni.charAt(8)) == letra(numero);
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos variables
        int fallos = 0;

        // Probamos el cálculo de la letra
        System.out.println("---LETRA DEL DNI---");
        int[] numeros = {12345678, 0, 11111111};
        char[] letras = {'Z', 'T', 'H'};
        for (int i = 0; i < numeros.length; i++) {
            char r = letra(numeros[i]);
            System.out.println(numeros[i] + " -> " + r);
            if (r != letras[i]) fallos++;
        }

        // Probamos la validación
        System.out.println("\n--VALIDACIÓN--");
        String[] dnis = {"12345678Z", "12345678z", "1234567Z", "12345678A", "1234567AZ"};
        boolean[] validos = {true, true, false, false, false};
        for (int i = 0; i < dnis.length; i++) {
            boolean r = esValido(dnis[i]);
            System.out.println(dnis[i] + " -> " + r);
            if (r != validos[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
