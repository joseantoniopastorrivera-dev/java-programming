//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que pase grados a radianes con la fórmula grados * PI / 180
//y compruebe que da lo mismo que Math.toRadians.

//Nombre de la clase
public class GradosARadianes {

    // Método que pasa grados a radianes
    static double aRadianes(double grados) {
        return grados * Math.PI / 180; // Math.PI es la constante pi con toda la precisión de un double
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba
        double[] grados = {0, 90, 180, 360, -45};
        int fallos = 0;

        // Recorremos los casos y comparamos con Math.toRadians
        System.out.println("---GRADOS A RADIANES---");
        for (double g : grados) {
            double r = aRadianes(g);
            System.out.println(g + " grados -> " + r + " radianes");
            if (Math.abs(r - Math.toRadians(g)) > 1e-12) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
