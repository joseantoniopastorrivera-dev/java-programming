//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase PruebaRango.java
//Prueba el rango: recorridos, tamaño y contiene en muchos casos, un rango enorme, el límite de int y los errores.

//Carpeta a la que pertenece
package iterador_rango;

//Importamos las clases que necesitamos
import java.util.Iterator;
import java.util.NoSuchElementException;

//Nombre de la clase
public class PruebaRango {

    // Método que recorre un rango con for-each y lo devuelve como texto
    private static String listar(Rango r) {
        StringBuilder sb = new StringBuilder();
        for (int x : r) {
            sb.append(x).append(' ');
        }
        return sb.toString().trim();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Mostramos algunos rangos
        System.out.println(new Rango(0, 5) + ": " + listar(new Rango(0, 5)));
        System.out.println(new Rango(1, 20, 4) + ": " + listar(new Rango(1, 20, 4)));
        System.out.println(new Rango(10, 0, -3) + ": " + listar(new Rango(10, 0, -3)));
        System.out.println(new Rango(5, 5) + ": [" + listar(new Rango(5, 5)) + "] (vacío)");
        System.out.println(new Rango(0, 5, -1) + ": [" + listar(new Rango(0, 5, -1)) + "] (vacío, sentido contrario)");

        // Comparamos tamanio() calculado con contar recorriendo, en muchos rangos
        int fallos = 0;
        for (int d = -6; d <= 6; d++) {
            for (int h = -6; h <= 6; h++) {
                for (int p : new int[] {-3, -2, -1, 1, 2, 3}) {
                    Rango r = new Rango(d, h, p);
                    long contados = 0;
                    for (int x : r) {
                        contados++;
                        if (!r.contiene(x)) fallos++;
                    }
                    if (contados != r.tamanio()) fallos++;
                }
            }
        }
        System.out.println("\nComprobación de tamanio() y contiene() en 1014 rangos: " + fallos + " fallos");
        System.out.println("¿Rango(1,20,4) contiene 13? " + new Rango(1, 20, 4).contiene(13) + " | ¿y 14? " + new Rango(1, 20, 4).contiene(14));

        // Cien millones de valores: una lista ocuparía gigas; el iterador solo guarda uno
        Rango grande = new Rango(0, 100_000_000); // _ separa cifras para leer mejor (Java 7+)
        long t0 = System.nanoTime();
        long suma = grande.suma();
        System.out.printf("%nSuma de 0 a 99.999.999: %d (fórmula: %d) en %.1f s%n",
                suma, 99_999_999L * 100_000_000L / 2, (System.nanoTime() - t0) / 1e9);

        // Cerca del máximo de int: el contador long evita que se desborde y vuelva a empezar
        System.out.println("Últimos valores de int: " + listar(new Rango(Integer.MAX_VALUE - 4, Integer.MAX_VALUE, 2)));

        // Probamos los errores
        Iterator<Integer> it = new Rango(0, 1).iterator();
        it.next();
        try {
            it.next();
        } catch (NoSuchElementException e) {
            System.out.println("next() sin elementos: NoSuchElementException");
        }
        try {
            new Rango(0, 10, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
