//Autor: JAPR
//Fecha: 01/Dic/2026
//Realiza un programa que comprima un texto con RLE (Run-Length Encoding): cada racha de caracteres iguales
//se escribe como número + carácter ("AAAB" → "3A1B"). Descomprímelo, comprueba que la ida y vuelta da el
//texto original (también con rachas de más de 9) y calcula cuánto se ha ahorrado. El texto de entrada
//no puede contener cifras, porque se confundirían con los contadores.

//Nombre de la clase
public class CompresionRLE {

    // Método que dice si un carácter es una cifra del 0 al 9. No usamos Character.isDigit porque también acepta
    // cifras de otros alfabetos (como el ٣ árabe), y entonces c - '0' no daría su valor
    static boolean esCifra(char c) {
        return c >= '0' && c <= '9';
    }

    // MÉTODO PARA COMPRIMIR
    static String comprimir(String s) {
        // Comprobamos que el texto no lleva cifras. Miramos carácter a carácter: matches(".*\\d.*") no ve
        // las cifras que hay después de un salto de línea, porque el punto no incluye el \n
        for (char c : s.toCharArray()) {
            if (esCifra(c)) {
                throw new IllegalArgumentException("El texto no puede llevar cifras");
            }
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        // Recorremos el texto racha a racha
        while (i < s.length()) {
            char c = s.charAt(i);
            int j = i;
            while (j < s.length() && s.charAt(j) == c) {
                j++; // Avanzamos hasta el final de la racha
            }
            sb.append(j - i).append(c); // Escribimos la longitud de la racha y el carácter
            i = j;                      // La siguiente racha empieza donde acabó esta
        }
        return sb.toString();
    }

    // MÉTODO PARA DESCOMPRIMIR
    static String descomprimir(String s) {
        StringBuilder sb = new StringBuilder();
        int numero = 0;
        // Recorremos el texto comprimido
        for (char c : s.toCharArray()) {
            if (esCifra(c)) {
                numero = numero * 10 + (c - '0'); // Juntamos varias cifras seguidas: "12A" son 12 aes
            } else {
                if (numero == 0) {
                    throw new IllegalArgumentException("Falta el número antes de '" + c + "'");
                }
                // Repetimos el carácter tantas veces como diga el número
                for (int k = 0; k < numero; k++) {
                    sb.append(c);
                }
                numero = 0;
            }
        }
        // Si acaba en un número, está mal escrito
        if (numero != 0) {
            throw new IllegalArgumentException("Termina en un número sin carácter");
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los textos de prueba y lo que esperamos al comprimirlos
        String[] textos = {
            "AAAABBBCCD",
            "WWWWWWWWWWWWBWWWWWWWWWWWWBBBWWWWWWWWWWWWWWWWWWWWWWWWBWWWWWWWWWWWWWW", // Rachas largas: comprime mucho
            "abcdef",                                                              // Sin rachas: crece
            "٣٣x",                                                       // Cifras árabes (٣): no son contadores
            "",
        };
        String[] esperado = {"4A3B2C1D", "12W1B12W3B24W1B14W", "1a1b1c1d1e1f", "2٣1x", ""};
        int fallos = 0;

        // Comprimimos cada uno y mostramos el ahorro
        for (int i = 0; i < textos.length; i++) {
            String t = textos[i];
            String c = comprimir(t);
            boolean ok = descomprimir(c).equals(t);
            if (!ok || !c.equals(esperado[i])) fallos++;
            double ahorro = t.isEmpty() ? 0 : 100.0 * (t.length() - c.length()) / t.length();
            System.out.printf("%-12s -> %-22s ida y vuelta: %-5b ahorro: %6.1f %%%n",
                    t.length() > 12 ? t.substring(0, 9) + "..." : t, c, ok, ahorro);
        }

        // Probamos los errores al descomprimir
        String[] malos = {"A3", "3", "x"};
        for (String m : malos) {
            try {
                descomprimir(m);
                System.out.println("\"" + m + "\": FALLO, no ha detectado el error");
                fallos++;
            } catch (IllegalArgumentException e) {
                System.out.println("\"" + m + "\": " + e.getMessage());
            }
        }
        // Probamos el error al comprimir un texto con cifras, también cuando van después de un salto de línea
        for (String conCifras : new String[] {"R2D2", "Hola\nR2D2"}) {
            String visible = conCifras.replace("\n", "\\n"); // Mostramos el salto de línea como \n
            try {
                comprimir(conCifras);
                System.out.println("\"" + visible + "\": FALLO, no ha detectado las cifras");
                fallos++;
            } catch (IllegalArgumentException e) {
                System.out.println("\"" + visible + "\": " + e.getMessage());
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
