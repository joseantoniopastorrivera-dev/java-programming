//Autor: JAPR
//Fecha: 01/Dic/2026
//CompresionRLE.java (ampliación de manipulación de Strings)
//Enunciado: comprimir un texto con RLE (Run-Length Encoding): cada racha de caracteres iguales se
//escribe como número + carácter ("AAAB" → "3A1B"). Descomprimirlo, comprobar que la ida y vuelta
//da el texto original (también con rachas de más de 9) y calcular cuánto se ha ahorrado. El texto
//de entrada no puede contener cifras, porque se confundirían con los contadores.
//Ejecutar: javac CompresionRLE.java && java CompresionRLE

public class CompresionRLE {

    static String comprimir(String s) {
        if (s.matches(".*\\d.*")) {
            throw new IllegalArgumentException("El texto no puede llevar cifras");
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            int j = i;
            while (j < s.length() && s.charAt(j) == c) {
                j++; // Avanza hasta el final de la racha
            }
            sb.append(j - i).append(c); // Longitud de la racha y el carácter
            i = j;                      // La siguiente racha empieza donde acabó esta
        }
        return sb.toString();
    }

    static String descomprimir(String s) {
        StringBuilder sb = new StringBuilder();
        int numero = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                numero = numero * 10 + (c - '0'); // Varias cifras seguidas: "12A" son 12 aes
            } else {
                if (numero == 0) {
                    throw new IllegalArgumentException("Falta el número antes de '" + c + "'");
                }
                for (int k = 0; k < numero; k++) {
                    sb.append(c);
                }
                numero = 0;
            }
        }
        if (numero != 0) {
            throw new IllegalArgumentException("Termina en un número sin carácter");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String[] textos = {
            "AAAABBBCCD",
            "WWWWWWWWWWWWBWWWWWWWWWWWWBBBWWWWWWWWWWWWWWWWWWWWWWWWBWWWWWWWWWWWWWW", // Rachas largas: comprime mucho
            "abcdef",                                                              // Sin rachas: crece
            "",
        };
        for (String t : textos) {
            String c = comprimir(t);
            boolean ok = descomprimir(c).equals(t);
            double ahorro = t.isEmpty() ? 0 : 100.0 * (t.length() - c.length()) / t.length();
            System.out.printf("%-12s -> %-22s ida y vuelta: %-5b ahorro: %6.1f %%%n",
                    t.length() > 12 ? t.substring(0, 9) + "..." : t, c, ok, ahorro);
        }

        String[] malos = {"A3", "3", "x"};
        for (String m : malos) {
            try {
                descomprimir(m);
            } catch (IllegalArgumentException e) {
                System.out.println("\"" + m + "\": " + e.getMessage());
            }
        }
        try {
            comprimir("R2D2");
        } catch (IllegalArgumentException e) {
            System.out.println("\"R2D2\": " + e.getMessage());
        }
    }
}
