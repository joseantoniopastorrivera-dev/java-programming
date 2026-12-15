//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule la raíz cúbica de varios números con Math.cbrt y muestre por qué
//no sirve Math.pow(x, 1.0 / 3): con números negativos devuelve NaN (no es un número).

//Nombre de la clase
public class RaizCubica {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        double[] casos = {27, -8, 0, 1000};
        double[] esperado = {3, -2, 0, 10};
        int fallos = 0;

        // Recorremos los casos y comparamos las dos formas
        System.out.println("---RAÍZ CÚBICA---");
        for (int i = 0; i < casos.length; i++) {
            double r = Math.cbrt(casos[i]);
            double conPow = Math.pow(casos[i], 1.0 / 3);
            System.out.println(casos[i] + " -> cbrt " + r + ", pow " + conPow);
            if (Math.abs(r - esperado[i]) > 1e-9) fallos++;
        }

        // Comprobamos que pow falla con los negativos
        if (!Double.isNaN(Math.pow(-8, 1.0 / 3))) fallos++; // Double.isNaN dice si el resultado no es un número

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
