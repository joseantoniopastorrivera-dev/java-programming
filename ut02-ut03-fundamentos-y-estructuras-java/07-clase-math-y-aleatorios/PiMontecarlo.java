//Autor: JAPR
//Fecha: 03/Dic/2026
//Estima el número π con el método de Montecarlo: lanza puntos al azar en un cuadrado de lado 1 y cuenta
//cuántos caen dentro del cuarto de círculo de radio 1 (x² + y² <= 1). La proporción de aciertos se acerca
//a π/4, así que π ≈ 4 · aciertos / lanzamientos.
//Muestra la estimación con 100, 10.000 y 1.000.000 de puntos (semilla 42) y el error frente a Math.PI.

//Importamos las clases que necesitamos
import java.util.Random;

//Nombre de la clase
public class PiMontecarlo {

    // MÉTODO QUE ESTIMA PI
    static double estimar(int puntos, Random rnd) {
        int dentro = 0;
        for (int i = 0; i < puntos; i++) {
            double x = rnd.nextDouble(); // nextDouble da un número entre 0 (incluido) y 1 (excluido)
            double y = rnd.nextDouble();
            if (x * x + y * y <= 1) {
                dentro++;
            }
        }
        return 4.0 * dentro / puntos; // Ponemos 4.0 para que la división sea con decimales
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos el generador con semilla fija
        Random rnd = new Random(42);
        int[] tamanos = {100, 10000, 1000000};
        double ultimoError = 1;

        // Estimamos con cada número de puntos
        System.out.println("---π POR MONTECARLO---");
        for (int n : tamanos) {
            double pi = estimar(n, rnd);
            ultimoError = Math.abs(pi - Math.PI);
            System.out.printf("%,9d puntos -> π ≈ %.6f (error %.6f)%n", n, pi, ultimoError);
        }

        // Veredicto final: con un millón de puntos el error debe ser pequeño
        System.out.println(ultimoError < 0.01 ? "Todas las pruebas correctas" : "Hay fallos");
    }
}
