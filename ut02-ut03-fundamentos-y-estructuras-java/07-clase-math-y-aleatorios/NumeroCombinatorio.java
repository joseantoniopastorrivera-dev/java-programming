//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule el número combinatorio C(n, k), las formas de elegir k elementos de n.
//No calcules los factoriales enteros, que se desbordan enseguida: multiplica y divide a la vez.

//Nombre de la clase
public class NumeroCombinatorio {

    // Método que calcula C(n, k)
    static long combinatorio(int n, int k) {
        long r = 1;
        for (int i = 1; i <= k; i++) {
            r = r * (n - k + i) / i; // La división siempre es exacta porque r es otro combinatorio
        }
        return r;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba (n, k) y lo que esperamos
        int[][] casos = {{5, 2}, {10, 0}, {10, 10}, {20, 10}, {30, 15}};
        long[] esperado = {10, 1, 1, 184756, 155117520};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---NÚMERO COMBINATORIO---");
        for (int i = 0; i < casos.length; i++) {
            long r = combinatorio(casos[i][0], casos[i][1]);
            System.out.println("C(" + casos[i][0] + ", " + casos[i][1] + ") = " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
