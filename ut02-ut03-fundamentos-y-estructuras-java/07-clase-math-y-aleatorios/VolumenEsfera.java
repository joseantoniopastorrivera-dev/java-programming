//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule el volumen de una esfera, 4/3 * PI * r^3, y muestre el error típico:
//4 / 3 entre enteros vale 1, así que hay que escribir 4.0 / 3.

//Nombre de la clase
public class VolumenEsfera {

    // Método que calcula el volumen
    static double volumen(double r) {
        return 4.0 / 3 * Math.PI * Math.pow(r, 3); // Con 4.0 la división se hace con decimales
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        double[] radios = {1, 0, 3};
        double[] esperado = {4 * Math.PI / 3, 0, 36 * Math.PI};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---VOLUMEN DE LA ESFERA---");
        for (int i = 0; i < radios.length; i++) {
            double r = volumen(radios[i]);
            System.out.println("Radio " + radios[i] + " -> " + r);
            if (Math.abs(r - esperado[i]) > 1e-9) fallos++;
        }

        // Mostramos el error de la división entera
        int mal = 4 / 3;
        System.out.println("4 / 3 = " + mal + ", 4.0 / 3 = " + (4.0 / 3));
        if (mal != 1) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
