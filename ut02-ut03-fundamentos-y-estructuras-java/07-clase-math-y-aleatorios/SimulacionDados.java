//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que lance dos dados 60000 veces y muestre cuántas veces sale cada suma (de 2 a 12)
//con una barra de asteriscos. Compara el porcentaje con el teórico: el 7 es el más probable (6 de 36).
//Usa Random con semilla para que el resultado sea siempre el mismo y se pueda comprobar.

//Importamos las clases que necesitamos
import java.util.Random;

//Nombre de la clase
public class SimulacionDados {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;
        final int TIRADAS = 60000;

        // Con la misma semilla, Random da siempre la misma secuencia
        Random azar = new Random(2026);
        int[] veces = new int[13]; // Posiciones 0 y 1 sin usar: así la posición es la suma
        for (int i = 0; i < TIRADAS; i++) {
            // nextInt(6) da de 0 a 5; sumando 1, de 1 a 6
            int suma = (azar.nextInt(6) + 1) + (azar.nextInt(6) + 1);
            veces[suma]++;
        }

        System.out.println("---SUMA DE DOS DADOS (" + TIRADAS + " tiradas)---");
        int masFrecuente = 2;
        for (int s = 2; s <= 12; s++) {
            // Formas de sacar s con dos dados: 1, 2, 3, 4, 5, 6, 5, 4, 3, 2, 1
            int formas = 6 - Math.abs(s - 7);
            double teorico = formas * 100.0 / 36;
            double real = veces[s] * 100.0 / TIRADAS;
            // Una barra de un asterisco por cada 500 tiradas
            StringBuilder barra = new StringBuilder();
            for (int k = 0; k < veces[s] / 500; k++) barra.append('*');
            System.out.printf("%2d: %5.2f%% (teórico %5.2f%%) %s%n", s, real, teorico, barra);
            // Con 60000 tiradas, cada porcentaje queda a menos de un punto del teórico
            if (Math.abs(real - teorico) > 1) fallos++;
            if (veces[s] > veces[masFrecuente]) masFrecuente = s;
        }
        if (masFrecuente != 7) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
