//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule la hipotenusa con Math.hypot y compárala con Math.sqrt(a * a + b * b).
//Con números enormes, a * a se desborda a infinito, pero Math.hypot sigue dando el resultado bueno.

//Nombre de la clase
public class Hipotenusa {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba (catetos) y lo que esperamos
        double[][] casos = {{3, 4}, {5, 12}, {8, 15}};
        double[] esperado = {5, 13, 17};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---HIPOTENUSA---");
        for (int i = 0; i < casos.length; i++) {
            double r = Math.hypot(casos[i][0], casos[i][1]);
            System.out.println(casos[i][0] + " y " + casos[i][1] + " -> " + r);
            if (Math.abs(r - esperado[i]) > 1e-9) fallos++;
        }

        // Probamos con números enormes
        System.out.println("\n--NÚMEROS ENORMES--");
        double grande = 1e200;
        double conSqrt = Math.sqrt(grande * grande + grande * grande);
        double conHypot = Math.hypot(grande, grande);
        System.out.println("sqrt: " + conSqrt + ", hypot: " + conHypot);
        if (!Double.isInfinite(conSqrt)) fallos++;                           // 1e400 no cabe en un double
        if (Math.abs(conHypot / grande - Math.sqrt(2)) > 1e-12) fallos++;    // Comparamos en proporción

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
