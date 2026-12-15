//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule el mayor y el menor de tres números anidando Math.max y Math.min,
//que solo reciben dos valores cada vez.

//Nombre de la clase
public class MaximoMinimoTres {

    // Método que calcula el mayor de tres
    static int mayor(int a, int b, int c) {
        return Math.max(Math.max(a, b), c); // Primero el mayor de a y b, luego lo comparamos con c
    }

    // Método que calcula el menor de tres
    static int menor(int a, int b, int c) {
        return Math.min(Math.min(a, b), c);
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{1, 5, 3}, {-1, -5, -3}, {2, 2, 2}, {9, 0, 4}};
        int[] mayores = {5, -1, 2, 9};
        int[] menores = {1, -5, 2, 0};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---MAYOR Y MENOR DE TRES---");
        for (int i = 0; i < casos.length; i++) {
            int[] c = casos[i];
            int ma = mayor(c[0], c[1], c[2]);
            int me = menor(c[0], c[1], c[2]);
            System.out.println(c[0] + ", " + c[1] + ", " + c[2] + " -> mayor " + ma + ", menor " + me);
            if (ma != mayores[i] || me != menores[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
