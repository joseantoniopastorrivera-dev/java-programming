//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que busque un número en un array ordenado con búsqueda binaria.
//Devuelve la posición o -1, y cuenta cuántas comparaciones hace para ver que son muchas menos que recorrerlo.
//Ejemplo: en un array de 1000 números ordenados nunca hacen falta más de 10 vueltas.

//Nombre de la clase
public class BusquedaBinaria {

    // Contador de vueltas de la última búsqueda (static para poder leerlo desde main)
    static int vueltas;

    // MÉTODO DE BÚSQUEDA BINARIA
    static int buscar(int[] v, int buscado) {
        int izq = 0;
        int der = v.length - 1;
        vueltas = 0;
        while (izq <= der) {
            vueltas++;
            // (izq + der) / 2 podría desbordar con arrays enormes; así no
            int medio = izq + (der - izq) / 2;
            if (v[medio] == buscado) {
                return medio;
            } else if (v[medio] < buscado) {
                izq = medio + 1; // Está a la derecha: descartamos la mitad izquierda
            } else {
                der = medio - 1; // Está a la izquierda: descartamos la mitad derecha
            }
        }
        return -1;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Casos pequeños con resultado conocido
        int[] v = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        int[] buscados = {23, 2, 91, 7, 100, 1};
        int[] esperado = {5, 0, 9, -1, -1, -1};
        System.out.println("---BÚSQUEDA BINARIA---");
        for (int i = 0; i < buscados.length; i++) {
            int r = buscar(v, buscados[i]);
            System.out.println(buscados[i] + " -> posición " + r + " (" + vueltas + " vueltas)");
            if (r != esperado[i]) fallos++;
        }

        // Array vacío: no puede encontrar nada
        if (buscar(new int[0], 3) != -1) fallos++;

        // Array grande: los pares del 0 al 1998
        int[] grande = new int[1000];
        for (int i = 0; i < grande.length; i++) {
            grande[i] = i * 2;
        }
        int peor = 0;
        for (int i = 0; i < grande.length; i++) {
            if (buscar(grande, i * 2) != i) fallos++;
            peor = Math.max(peor, vueltas);
        }
        System.out.println("Peor caso con 1000 elementos: " + peor + " vueltas");
        if (peor > 10) fallos++; // 2^10 = 1024 > 1000

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
