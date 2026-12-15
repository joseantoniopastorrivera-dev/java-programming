//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que, dados los dos catetos de un triángulo rectángulo, calcule en grados el ángulo
//opuesto al primero. Usa Math.atan2 y pasa el resultado a grados con Math.toDegrees.

//Nombre de la clase
public class AnguloRectangulo {

    // Método que calcula el ángulo opuesto al cateto a
    static double angulo(double a, double b) {
        return Math.toDegrees(Math.atan2(a, b)); // atan2 da el ángulo en radianes a partir de opuesto y contiguo
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba (cateto opuesto, cateto contiguo) y lo que esperamos
        double[][] casos = {{1, 1}, {3, 3}, {1, Math.sqrt(3)}, {Math.sqrt(3), 1}};
        double[] esperado = {45, 45, 30, 60};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---ÁNGULO DEL TRIÁNGULO RECTÁNGULO---");
        for (int i = 0; i < casos.length; i++) {
            double r = angulo(casos[i][0], casos[i][1]);
            System.out.printf("Catetos %.3f y %.3f -> %.2f grados%n", casos[i][0], casos[i][1], r);
            if (Math.abs(r - esperado[i]) > 1e-9) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
