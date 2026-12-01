//Autor: JAPR
//Fecha: 01/Dic/2026
//Realiza un programa que resuelva las Torres de Hanói con recursividad, mostrando los movimientos para
//3 discos y el estado de las torres en cada paso. Comprueba que el número de movimientos es 2^n - 1 y que
//nunca se pone un disco grande sobre uno pequeño. Resuélvelo también sin recursividad (versión iterativa)
//y comprueba que da los mismos movimientos.

//Importamos las clases que necesitamos
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

//Nombre de la clase
public class TorresHanoi {

    // MÉTODO RECURSIVO
    // Para mover n discos de "origen" a "destino" usando "aux":
    // 1) movemos n-1 discos a aux, 2) el grande a destino, 3) los n-1 de aux a destino
    static void resolver(int n, int origen, int destino, int aux, List<int[]> movimientos) {
        if (n == 0) {
            return; // Caso base: no hay nada que mover
        }
        resolver(n - 1, origen, aux, destino, movimientos);
        movimientos.add(new int[] {origen, destino});
        resolver(n - 1, aux, destino, origen, movimientos);
    }

    // MÉTODO ITERATIVO
    // El disco pequeño gira siempre en el mismo sentido y, entre sus movimientos,
    // hacemos el único movimiento posible entre las otras dos torres
    static List<int[]> iterativo(int n) {
        List<int[]> movs = new ArrayList<>();
        // Creamos las tres torres como pilas
        @SuppressWarnings({"unchecked", "rawtypes"}) // Array de genéricos: Java no permite new Deque<Integer>[3]
        Deque<Integer>[] t = new Deque[3];
        for (int i = 0; i < 3; i++) t[i] = new ArrayDeque<>();
        // Ponemos todos los discos en la primera torre, el más grande abajo
        for (int d = n; d >= 1; d--) t[0].push(d);
        // Con n par, el pequeño va 0→1→2→0; con n impar, 0→2→1→0, para acabar en la torre 2
        int paso = (n % 2 == 0) ? 1 : 2;
        int pequeno = 0;
        int total = (1 << n) - 1; // 1 << n es 2 elevado a n
        // Hacemos todos los movimientos
        for (int m = 1; m <= total; m++) {
            if (m % 2 == 1) { // En los movimientos impares movemos el disco pequeño
                int a = (pequeno + paso) % 3;
                t[a].push(t[pequeno].pop());
                movs.add(new int[] {pequeno, a});
                pequeno = a;
            } else {           // En los pares, el único movimiento legal entre las otras dos
                int x = (pequeno + 1) % 3;
                int y = (pequeno + 2) % 3;
                boolean xAy = !t[x].isEmpty() && (t[y].isEmpty() || t[x].peek() < t[y].peek());
                int de = xAy ? x : y;
                int a = xAy ? y : x;
                t[a].push(t[de].pop());
                movs.add(new int[] {de, a});
            }
        }
        return movs;
    }

    // MÉTODO PARA SIMULAR
    // Repetimos los movimientos sobre tres pilas y comprobamos que todos son legales
    static boolean simular(int n, List<int[]> movs, boolean mostrar) {
        List<Deque<Integer>> t = new ArrayList<>();
        for (int i = 0; i < 3; i++) t.add(new ArrayDeque<>());
        for (int d = n; d >= 1; d--) t.get(0).push(d); // Ponemos el más grande abajo
        for (int[] m : movs) {
            Deque<Integer> de = t.get(m[0]);
            Deque<Integer> a = t.get(m[1]);
            if (de.isEmpty() || (!a.isEmpty() && a.peek() < de.peek())) {
                return false; // La torre está vacía o ponemos un disco grande sobre uno pequeño
            }
            a.push(de.pop());
            if (mostrar) {
                System.out.printf("Disco %d: %c -> %c   %s%n", a.peek(), 'A' + m[0], 'A' + m[1], t);
            }
        }
        return t.get(2).size() == n; // Al final tienen que estar todos en la torre C
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Resolvemos y mostramos 3 discos paso a paso
        List<int[]> movs = new ArrayList<>();
        resolver(3, 0, 2, 1, movs);
        System.out.println("3 discos (el primer número de cada torre es el de arriba):");
        simular(3, movs, true);

        // Comprobamos de 1 a 12 discos las dos versiones
        System.out.println("\nn  movimientos  2^n-1  legal  iterativo igual");
        for (int n = 1; n <= 12; n++) {
            List<int[]> rec = new ArrayList<>();
            resolver(n, 0, 2, 1, rec);
            List<int[]> it = iterativo(n);
            // Comparamos los movimientos uno a uno
            boolean iguales = rec.size() == it.size();
            for (int i = 0; iguales && i < rec.size(); i++) {
                iguales = rec.get(i)[0] == it.get(i)[0] && rec.get(i)[1] == it.get(i)[1];
            }
            // Mostramos la fila de la tabla
            System.out.printf("%2d %12d %6d  %-5b  %b%n", n, rec.size(), (1 << n) - 1, simular(n, rec, false), iguales);
        }
    }
}
