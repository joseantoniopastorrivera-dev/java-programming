//Autor: JAPR
//Fecha: 01/Dic/2026
//Realiza un programa que comprima un texto con RLE (Run-Length Encoding): cada racha de caracteres iguales
//se escribe como número + carácter ("AAAB" → "3A1B"). Descomprímelo, comprueba que la ida y vuelta da el
//texto original (también con rachas de más de 9) y calcula cuánto se ha ahorrado. El texto de entrada
//no puede contener cifras, porque se confundirían con los contadores.

//Nombre de la clase
public class CompresionRLE {

    // MÉTODO PARA COMPRIMIR
    static String comprimir(String s) {
        // Comprobamos que el texto no lleva cifras
        if (s.matches(".*\\d.*")) {
            throw new IllegalArgumentException("El texto no puede llevar cifras");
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
            if (Character.isDigit(c)) {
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

        // Declaramos los textos de prueba
        String[] textos = {
            "AAAABBBCCD",
            "WWWWWWWWWWWWBWWWWWWWWWWWWBBBWWWWWWWWWWWWWWWWWWWWWWWWBWWWWWWWWWWWWWW", // Rachas largas: comprime mucho
            "abcdef",                                                              // Sin rachas: crece
            "",
        };
        // Comprimimos cada uno y mostramos el ahorro
        for (String t : textos) {
            String c = comprimir(t);
            boolean ok = descomprimir(c).equals(t);
            double ahorro = t.isEmpty() ? 0 : 100.0 * (t.length() - c.length()) / t.length();
            System.out.printf("%-12s -> %-22s ida y vuelta: %-5b ahorro: %6.1f %%%n",
                    t.length() > 12 ? t.substring(0, 9) + "..." : t, c, ok, ahorro);
        }

        // Probamos los errores al descomprimir
        String[] malos = {"A3", "3", "x"};
        for (String m : malos) {
            try {
                descomprimir(m);
            } catch (IllegalArgumentException e) {
                System.out.println("\"" + m + "\": " + e.getMessage());
            }
        }
        // Probamos el error al comprimir un texto con cifras
        try {
            comprimir("R2D2");
        } catch (IllegalArgumentException e) {
            System.out.println("\"R2D2\": " + e.getMessage());
        }
    }
}
