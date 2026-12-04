//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase PruebaAlgoritmos.java
//Comprueba QuickSort y ShellSort contra Arrays.sort, compara sus comparaciones y prueba las búsquedas.

//Importamos las clases que necesitamos
import java.util.Arrays;
import java.util.Random;

//Nombre de la clase
public class PruebaAlgoritmos {

    // Método que crea un array de n números aleatorios entre 0 y max-1
    private static int[] aleatorio(Random r, int n, int max) {
        int[] v = new int[n];
        for (int i = 0; i < n; i++) {
            v[i] = r.nextInt(max);
        }
        return v;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        Random r = new Random(2026); // Semilla fija: la prueba sale igual cada vez

        // PRUEBA 1: comprobamos los dos algoritmos con 1000 arrays aleatorios
        System.out.println("--- Comprobación con 1000 arrays aleatorios ---");
        int fallos = 0;
        for (int prueba = 0; prueba < 1000; prueba++) {
            int[] original = aleatorio(r, r.nextInt(50), 100); // Tamaño de 0 a 49, con repetidos
            int[] esperado = original.clone(); // clone() hace una copia del array (si no, los tres serían el mismo)
            Arrays.sort(esperado);             // Esta es la referencia correcta
            int[] q = original.clone();
            int[] s = original.clone();
            QuickSort.ordenar(q);
            ShellSort.ordenar(s);
            // Arrays.equals compara el contenido; == compararía si son el mismo objeto
            if (!Arrays.equals(q, esperado) || !Arrays.equals(s, esperado)) {
                fallos++;
            }
        }
        System.out.println("Fallos: " + fallos);

        // PRUEBA 2: contamos las comparaciones con 10000 elementos
        System.out.println("\n--- Comparaciones con 10000 elementos ---");
        int[] grande = aleatorio(r, 10000, 1000000);
        int[] copia1 = grande.clone();
        int[] copia2 = grande.clone();
        QuickSort.ordenar(copia1);
        ShellSort.ordenar(copia2);
        System.out.println("QuickSort: " + QuickSort.comparaciones);
        System.out.println("ShellSort: " + ShellSort.comparaciones);
        System.out.println("Burbuja (n·(n-1)/2): " + (10000L * 9999 / 2)); // La L hace que el cálculo sea en long

        // Casos extremos de QuickSort: ya ordenado y todos iguales (antes daban StackOverflowError)
        int[] ordenado = new int[20000];
        int[] iguales = new int[20000]; // Un array de int nuevo ya vale 0 en todas sus posiciones
        for (int i = 0; i < ordenado.length; i++) {
            ordenado[i] = i;
        }
        int[] esperadoOrdenado = ordenado.clone();
        QuickSort.ordenar(ordenado);
        QuickSort.ordenar(iguales);
        System.out.println("QuickSort con 20000 ya ordenados y 20000 iguales: "
                + (Arrays.equals(ordenado, esperadoOrdenado) && Arrays.equals(iguales, new int[20000]) ? "correcto" : "incorrecto"));

        // PRUEBA 3: buscamos en el array ya ordenado
        System.out.println("\n--- Búsqueda en el array ordenado ---");
        int[] v = copia1; // Ya está ordenado
        int[] buscados = {v[0], v[5000], v[9999], -7}; // Tres que están y uno que no
        for (int x : buscados) {
            int pos = BusquedaBinaria.buscar(v, x);
            int pasosBin = BusquedaBinaria.pasos;
            int posRec = BusquedaBinaria.buscarRecursivo(v, x);
            BusquedaBinaria.buscarLineal(v, x);
            int pasosLin = BusquedaBinaria.pasos;
            // Con repetidos, la binaria puede encontrar otra posición con el mismo valor, así que comparamos el valor
            boolean coinciden = (pos == -1 && posRec == -1) || (pos != -1 && posRec != -1 && v[pos] == v[posRec]);
            System.out.printf("x=%7d -> pos %5d | binaria %2d pasos | lineal %5d pasos | recursiva coincide: %b%n",
                    x, pos, pasosBin, pasosLin, coinciden);
        }
        // log2(10000) ≈ 13,3: la binaria nunca necesita más de 14 pasos
        System.out.println("Máximo teórico de la binaria: " + (int) Math.ceil(Math.log(10000) / Math.log(2)));
    }
}
