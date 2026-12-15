//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que compare Math.floor (hacia abajo), Math.ceil (hacia arriba), Math.round
//(al más cercano, los medios hacia arriba) y Math.rint (al más cercano, los medios al par).

//Nombre de la clase
public class RedondeosMath {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos: {floor, ceil, round, rint}
        double[] casos = {2.5, -2.5, 2.4, -2.6, 3.5};
        double[][] esperado = {{2, 3, 3, 2}, {-3, -2, -2, -2}, {2, 3, 2, 2}, {-3, -2, -3, -3}, {3, 4, 4, 4}};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---REDONDEOS CON MATH---");
        for (int i = 0; i < casos.length; i++) {
            double x = casos[i];
            double[] r = {Math.floor(x), Math.ceil(x), Math.round(x), Math.rint(x)}; // round devuelve long y se guarda como double
            System.out.println(x + " -> floor " + r[0] + ", ceil " + r[1] + ", round " + r[2] + ", rint " + r[3]);
            for (int j = 0; j < 4; j++) {
                if (r[j] != esperado[i][j]) fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
