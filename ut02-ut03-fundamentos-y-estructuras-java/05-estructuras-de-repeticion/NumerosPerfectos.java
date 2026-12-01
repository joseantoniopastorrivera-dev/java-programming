//Autor: JAPR
//Fecha: 01/Dic/2026
//NumerosPerfectos.java (ampliación de bucles)
//Enunciado: un número es perfecto si es igual a la suma de sus divisores propios (6 = 1 + 2 + 3),
//abundante si la suma es mayor y deficiente si es menor. Dos números son amigos si cada uno es la
//suma de los divisores propios del otro (220 y 284). Buscar los perfectos y las parejas de amigos
//menores de 20.000 y contar cuántos hay de cada tipo, sumando divisores solo hasta la raíz.
//Ejecutar: javac NumerosPerfectos.java && java NumerosPerfectos

public class NumerosPerfectos {

    // Los divisores van por parejas (d y n/d): basta con recorrer hasta √n
    static int sumaDivisoresPropios(int n) {
        if (n == 1) return 0;
        int suma = 1; // El 1 divide a todos
        for (int d = 2; d * d <= n; d++) {
            if (n % d == 0) {
                suma += d;
                int pareja = n / d;
                if (pareja != d) {   // En los cuadrados (36 = 6·6) no se suma dos veces
                    suma += pareja;
                }
            }
        }
        return suma;
    }

    public static void main(String[] args) {
        final int LIMITE = 20000;
        int perfectos = 0, abundantes = 0, deficientes = 0; // Tres contadores en una línea
        StringBuilder listaPerfectos = new StringBuilder();
        StringBuilder amigos = new StringBuilder();

        for (int n = 1; n < LIMITE; n++) {
            int s = sumaDivisoresPropios(n);
            if (s == n) {
                perfectos++;
                listaPerfectos.append(n).append(' ');
            } else if (s > n) {
                abundantes++;
                // Amigos: se comprueba solo cuando s > n para no apuntar cada pareja dos veces
                if (s < LIMITE && sumaDivisoresPropios(s) == n) {
                    amigos.append("(").append(n).append(", ").append(s).append(") ");
                }
            } else {
                deficientes++;
            }
        }
        System.out.println("Perfectos menores de " + LIMITE + ": " + listaPerfectos);
        System.out.println("Parejas de amigos: " + amigos);
        System.out.println("Perfectos: " + perfectos + " | abundantes: " + abundantes + " | deficientes: " + deficientes);
        System.out.println("¿Suman " + (LIMITE - 1) + "? " + (perfectos + abundantes + deficientes == LIMITE - 1));

        // Comprobación de la suma rápida contra la lenta (probar todos los divisores) en los primeros 2000
        int fallos = 0;
        for (int n = 1; n <= 2000; n++) {
            int lenta = 0;
            for (int d = 1; d < n; d++) {
                if (n % d == 0) lenta += d;
            }
            if (lenta != sumaDivisoresPropios(n)) fallos++;
        }
        System.out.println("Comprobación con la versión lenta (1-2000): " + fallos + " fallos");
    }
}
