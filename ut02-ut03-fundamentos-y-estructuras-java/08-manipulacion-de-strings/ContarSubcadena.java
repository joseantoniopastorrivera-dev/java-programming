//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que cuente cuántas veces aparece una subcadena dentro de un texto.
//Hay que hacerlo de dos formas: sin solapar ("aaaa" contiene "aa" 2 veces) y solapando (3 veces).
//Si la subcadena está vacía, el resultado es 0.

//Nombre de la clase
public class ContarSubcadena {

    // MÉTODO QUE CUENTA LAS APARICIONES
    static int contar(String texto, String buscada, boolean solapando) {
        if (buscada.isEmpty()) {
            return 0; // indexOf("") siempre encuentra algo y el bucle no terminaría
        }
        int veces = 0;
        int desde = 0;
        // indexOf(buscada, desde) devuelve la posición o -1 si ya no hay más
        int pos = texto.indexOf(buscada, desde);
        while (pos != -1) {
            veces++;
            // Solapando avanzamos una sola letra; sin solapar saltamos la subcadena entera
            desde = solapando ? pos + 1 : pos + buscada.length();
            pos = texto.indexOf(buscada, desde);
        }
        return veces;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        String[][] casos = {{"aaaa", "aa"}, {"banana", "ana"}, {"el perro del perrero", "perr"},
            {"hola", "adiós"}, {"abc", ""}};
        int[] sinSolapar = {2, 1, 2, 0, 0};
        int[] conSolape = {3, 2, 2, 0, 0};
        int fallos = 0;

        System.out.println("---CONTAR SUBCADENAS---");
        for (int i = 0; i < casos.length; i++) {
            int a = contar(casos[i][0], casos[i][1], false);
            int b = contar(casos[i][0], casos[i][1], true);
            System.out.println("\"" + casos[i][1] + "\" en \"" + casos[i][0] + "\": " + a + " sin solapar, " + b + " solapando");
            if (a != sinSolapar[i]) fallos++;
            if (b != conSolape[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
