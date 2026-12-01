//Autor: JAPR
//Fecha: 01/Dic/2026
//TorresHanoi.java (recursividad)
//Enunciado: resolver las Torres de Hanói con recursividad, mostrando los movimientos para 3 discos
//y el estado de las torres en cada paso. Comprobar que el número de movimientos es 2^n - 1 y que
//nunca se pone un disco grande sobre uno pequeño. Resolverlo también sin recursividad (versión
//iterativa) y ver que da los mismos movimientos.
//Ejecutar: javac TorresHanoi.java && java TorresHanoi

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class TorresHanoi {

    // Mover n discos de "origen" a "destino" usando "aux":
    // 1) n-1 discos a aux, 2) el grande a destino, 3) los n-1 de aux a destino
    static void resolver(int n, int origen, int destino, int aux, List<int[]> movimientos) {
        if (n == 0) {
            return; // Caso base: nada que mover
        }
        resolver(n - 1, origen, aux, destino, movimientos);
        movimientos.add(new int[] {origen, destino});
        resolver(n - 1, aux, destino, origen, movimientos);
    }

    // Versión iterativa clásica: el disco pequeño gira siempre en el mismo sentido y, entre sus
    // movimientos, se hace el único movimiento posible entre las otras dos torres
    static List<int[]> iterativo(int n) {
        List<int[]> movs = new ArrayList<>();
        @SuppressWarnings({"unchecked", "rawtypes"}) // Array de genéricos: Java no permite new Deque<Integer>[3]
        Deque<Integer>[] t = new Deque[3];
        for (int i = 0; i < 3; i++) t[i] = new ArrayDeque<>();
        for (int d = n; d >= 1; d--) t[0].push(d);
        // Con n par, el pequeño va 0→1→2→0; con n impar, 0→2→1→0, para acabar en la torre 2
        int paso = (n % 2 == 0) ? 1 : 2;
        int pequeno = 0;
        int total = (1 << n) - 1; // 1 << n = 2 elevado a n
        for (int m = 1; m <= total; m++) {
            if (m % 2 == 1) { // Movimientos impares: el disco pequeño
                int a = (pequeno + paso) % 3;
                t[a].push(t[pequeno].pop());
                movs.add(new int[] {pequeno, a});
                pequeno = a;
            } else {           // Pares: el único movimiento legal entre las otras dos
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

    // Repite los movimientos sobre tres pilas y comprueba que todos son legales
    static boolean simular(int n, List<int[]> movs, boolean mostrar) {
        List<Deque<Integer>> t = new ArrayList<>();
        for (int i = 0; i < 3; i++) t.add(new ArrayDeque<>());
        for (int d = n; d >= 1; d--) t.get(0).push(d); // El más grande abajo
        for (int[] m : movs) {
            Deque<Integer> de = t.get(m[0]);
            Deque<Integer> a = t.get(m[1]);
            if (de.isEmpty() || (!a.isEmpty() && a.peek() < de.peek())) {
                return false; // Torre vacía o disco grande sobre pequeño
            }
            a.push(de.pop());
            if (mostrar) {
                System.out.printf("Disco %d: %c -> %c   %s%n", a.peek(), 'A' + m[0], 'A' + m[1], t);
            }
        }
        return t.get(2).size() == n; // Al final, todos en la torre C
    }

    public static void main(String[] args) {
        List<int[]> movs = new ArrayList<>();
        resolver(3, 0, 2, 1, movs);
        System.out.println("3 discos (el primer número de cada torre es el de arriba):");
        simular(3, movs, true);

        System.out.println("\nn  movimientos  2^n-1  legal  iterativo igual");
        for (int n = 1; n <= 12; n++) {
            List<int[]> rec = new ArrayList<>();
            resolver(n, 0, 2, 1, rec);
            List<int[]> it = iterativo(n);
            boolean iguales = rec.size() == it.size();
            for (int i = 0; iguales && i < rec.size(); i++) {
                iguales = rec.get(i)[0] == it.get(i)[0] && rec.get(i)[1] == it.get(i)[1];
            }
            System.out.printf("%2d %12d %6d  %-5b  %b%n", n, rec.size(), (1 << n) - 1, simular(n, rec, false), iguales);
        }
    }
}
