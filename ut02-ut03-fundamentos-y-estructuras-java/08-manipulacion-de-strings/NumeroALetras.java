//Autor: JAPR
//Fecha: 03/Dic/2026
//Escribe un programa que escriba con letras cualquier número entero entre 0 y 999 999.
//Ejemplos: 21 -> "veintiuno", 101 -> "ciento uno", 1000 -> "mil", 2026 -> "dos mil veintiséis",
//500 000 -> "quinientos mil". Ojo con los casos especiales: 100 es "cien" y del 16 al 29 van en una palabra.

//Nombre de la clase
public class NumeroALetras {

    // Tablas con las palabras que necesitamos
    static final String[] UNIDADES = {"cero", "uno", "dos", "tres", "cuatro", "cinco", "seis", "siete", "ocho",
        "nueve", "diez", "once", "doce", "trece", "catorce", "quince", "dieciséis", "diecisiete", "dieciocho",
        "diecinueve", "veinte", "veintiuno", "veintidós", "veintitrés", "veinticuatro", "veinticinco",
        "veintiséis", "veintisiete", "veintiocho", "veintinueve"};
    static final String[] DECENAS = {"", "", "", "treinta", "cuarenta", "cincuenta", "sesenta", "setenta",
        "ochenta", "noventa"};
    static final String[] CENTENAS = {"", "ciento", "doscientos", "trescientos", "cuatrocientos", "quinientos",
        "seiscientos", "setecientos", "ochocientos", "novecientos"};

    // MÉTODO PARA NÚMEROS DE 0 A 999
    static String hasta999(int n) {
        if (n == 100) {
            return "cien"; // Único caso en que "ciento" se queda en "cien"
        }
        String texto = "";
        int c = n / 100;      // Cifra de las centenas
        int resto = n % 100;  // Lo que queda (0-99)
        if (c > 0) {
            texto = CENTENAS[c];
        }
        if (resto > 0 || n == 0) {
            if (!texto.isEmpty()) {
                texto += " ";
            }
            if (resto < 30) {
                texto += UNIDADES[resto]; // Del 0 al 29 tienen nombre propio
            } else {
                texto += DECENAS[resto / 10];
                if (resto % 10 != 0) {
                    texto += " y " + UNIDADES[resto % 10]; // Treinta y uno, cuarenta y dos...
                }
            }
        }
        return texto;
    }

    // MÉTODO PRINCIPAL DE CONVERSIÓN
    static String aLetras(int n) {
        if (n < 0 || n > 999999) {
            // Fuera del rango, la tabla se saldría de sus límites (o devolvería "")
            throw new IllegalArgumentException("Solo de 0 a 999 999: " + n);
        }
        if (n < 1000) {
            return hasta999(n);
        }
        int miles = n / 1000;
        int resto = n % 1000;
        String texto;
        if (miles == 1) {
            texto = "mil"; // Se dice "mil", no "uno mil"
        } else {
            // "uno" delante de "mil" se apocopa: veintiún mil, treinta y un mil
            texto = hasta999(miles).replaceAll("uno$", "ún").replaceAll(" ún$", " un") + " mil";
            texto = texto.replace("y ún mil", "y un mil");
        }
        if (resto > 0) {
            texto += " " + hasta999(resto);
        }
        return texto;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los números de prueba y su resultado esperado
        int[] numeros = {0, 15, 21, 30, 45, 100, 101, 199, 555, 1000, 2026, 21000, 31000, 500000, 999999};
        String[] esperado = {"cero", "quince", "veintiuno", "treinta", "cuarenta y cinco", "cien", "ciento uno",
            "ciento noventa y nueve", "quinientos cincuenta y cinco", "mil", "dos mil veintiséis",
            "veintiún mil", "treinta y un mil", "quinientos mil",
            "novecientos noventa y nueve mil novecientos noventa y nueve"};
        int fallos = 0;

        // Convertimos cada número y lo comparamos
        System.out.println("---NÚMEROS EN LETRAS---");
        for (int i = 0; i < numeros.length; i++) {
            String r = aLetras(numeros[i]);
            System.out.println(numeros[i] + " -> " + r);
            if (!r.equals(esperado[i])) {
                System.out.println("   ERROR, se esperaba: " + esperado[i]);
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
