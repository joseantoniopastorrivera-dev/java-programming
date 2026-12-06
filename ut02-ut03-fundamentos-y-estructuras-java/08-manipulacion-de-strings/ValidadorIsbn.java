//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que compruebe si un ISBN-13 es válido. Se ignoran los guiones.
//Las cifras se multiplican alternando por 1 y por 3; el ISBN es válido si la suma es múltiplo de 10.
//Ejemplo: "978-84-376-0494-7" es válido y "978-84-376-0494-6" no.

//Nombre de la clase
public class ValidadorIsbn {

    // MÉTODO QUE VALIDA EL ISBN-13
    static boolean esValido(String isbn) {
        // Quitamos los guiones para quedarnos solo con las cifras
        String cifras = isbn.replace("-", "");
        // Tiene que tener exactamente 13 caracteres y todos dígitos
        if (cifras.length() != 13) {
            return false;
        }
        int suma = 0;
        for (int i = 0; i < 13; i++) {
            char c = cifras.charAt(i);
            if (c < '0' || c > '9') {
                return false; // Una letra o un espacio lo invalida
            }
            int valor = c - '0'; // Restar '0' convierte el carácter '7' en el número 7
            // Las posiciones pares (0, 2, 4...) pesan 1 y las impares pesan 3
            suma += (i % 2 == 0) ? valor : valor * 3;
        }
        return suma % 10 == 0;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los ISBN de prueba y lo que debería salir
        String[] isbns = {"978-84-376-0494-7", "978-84-376-0494-6", "9780306406157", "978030640615",
            "97803064061X7", "978-0-306-40615-7"};
        boolean[] esperado = {true, false, true, false, false, true};
        int fallos = 0;

        System.out.println("---VALIDADOR DE ISBN-13---");
        for (int i = 0; i < isbns.length; i++) {
            boolean r = esValido(isbns[i]);
            System.out.println(isbns[i] + " -> " + (r ? "válido" : "no válido"));
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
