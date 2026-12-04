//Autor: JAPR
//Fecha: 03/Dic/2026
//Escribe un programa que genere 30 notas enteras aleatorias entre 0 y 10 (usa la semilla 7 para que salgan
//siempre las mismas) y cuente cuántas veces aparece cada nota usando un array de contadores de 11 posiciones.
//Muestra un histograma con asteriscos, la moda (la nota más repetida) y el porcentaje de aprobados.

//Importamos las clases que necesitamos
import java.util.Random;

//Nombre de la clase
public class FrecuenciaNotas {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Generamos las notas con semilla fija
        Random rnd = new Random(7);
        int[] notas = new int[30];
        for (int i = 0; i < notas.length; i++) {
            notas[i] = rnd.nextInt(11); // nextInt(11) da un número de 0 a 10
        }

        // Contamos: la nota sirve directamente de índice del array de contadores
        int[] contador = new int[11];
        for (int n : notas) {
            contador[n]++;
        }

        // Mostramos el histograma y buscamos la moda
        System.out.println("---HISTOGRAMA DE NOTAS---");
        int moda = 0;
        int aprobados = 0;
        for (int nota = 0; nota <= 10; nota++) {
            String barra = "";
            for (int k = 0; k < contador[nota]; k++) {
                barra += "*";
            }
            System.out.printf("%2d | %-8s %d%n", nota, barra, contador[nota]); // %-8s alinea a la izquierda en 8 huecos
            if (contador[nota] > contador[moda]) {
                moda = nota;
            }
            if (nota >= 5) {
                aprobados += contador[nota];
            }
        }
        System.out.println("Moda: " + moda + " (" + contador[moda] + " veces)");
        System.out.printf("Aprobados: %d de %d (%.1f %%)%n", aprobados, notas.length, aprobados * 100.0 / notas.length);

        // Veredicto final: contamos cada nota otra vez, comparando valor a valor, y debe coincidir con su contador
        int fallos = 0;
        for (int nota = 0; nota <= 10; nota++) {
            int veces = 0;
            for (int n : notas) {
                if (n == nota) {
                    veces++;
                }
            }
            if (veces != contador[nota]) {
                fallos++;
            }
        }
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
