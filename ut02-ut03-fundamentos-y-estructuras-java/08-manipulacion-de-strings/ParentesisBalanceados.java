//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que diga si los paréntesis de una expresión están bien cerrados, sin usar pilas.
//Basta con un contador: sube con "(" y baja con ")"; nunca puede bajar de 0 y al final tiene que valer 0.
//Ejemplo: "(a+b)*(c-d)" está bien y "(a+b))(" no.

//Nombre de la clase
public class ParentesisBalanceados {

    // MÉTODO QUE COMPRUEBA LOS PARÉNTESIS
    static boolean balanceados(String expresion) {
        int abiertos = 0; // Paréntesis abiertos que aún no se han cerrado
        for (int i = 0; i < expresion.length(); i++) {
            char c = expresion.charAt(i);
            if (c == '(') {
                abiertos++;
            } else if (c == ')') {
                abiertos--;
                // Un ")" sin su "(" delante ya no tiene arreglo
                if (abiertos < 0) {
                    return false;
                }
            }
        }
        return abiertos == 0; // Si sobra alguno abierto, tampoco vale
    }

    // MÉTODO QUE DICE LA PROFUNDIDAD MÁXIMA (cuántos paréntesis hay uno dentro de otro)
    static int profundidad(String expresion) {
        int abiertos = 0;
        int maximo = 0;
        for (int i = 0; i < expresion.length(); i++) {
            char c = expresion.charAt(i);
            if (c == '(') {
                abiertos++;
                maximo = Math.max(maximo, abiertos);
            } else if (c == ')') {
                abiertos--;
            }
        }
        return maximo;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos las expresiones de prueba y lo que debería salir
        String[] expresiones = {"(a+b)*(c-d)", "(a+b))(", "((x))", ")(", "", "((2*3)+(4/(1+1)))"};
        boolean[] esperado = {true, false, true, false, true, true};
        int[] profundidadEsperada = {1, 1, 2, 0, 0, 3};
        int fallos = 0;

        System.out.println("---PARÉNTESIS BALANCEADOS---");
        for (int i = 0; i < expresiones.length; i++) {
            boolean r = balanceados(expresiones[i]);
            System.out.println("\"" + expresiones[i] + "\" -> " + (r ? "bien" : "mal")
                    + (r ? ", profundidad " + profundidad(expresiones[i]) : ""));
            if (r != esperado[i]) fallos++;
            // La profundidad solo tiene sentido si están bien
            if (r && profundidad(expresiones[i]) != profundidadEsperada[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
