//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que encuentre el elemento mayoritario de un array: el que aparece más de n/2 veces.
//Se usa el voto de Boyer-Moore (una pasada para elegir candidato y otra para comprobarlo).
//Si no hay mayoritario, el método devuelve -1. Ejemplo: {3,3,4,2,3,3,1} -> 3.

//Nombre de la clase
public class ElementoMayoritario {

    // MÉTODO DE BOYER-MOORE
    static int mayoritario(int[] v) {
        // 1ª pasada: cada elemento distinto del candidato "anula" un voto suyo
        int candidato = 0;
        int votos = 0;
        for (int x : v) {
            if (votos == 0) {
                candidato = x; // Sin votos, el actual pasa a ser el candidato
            }
            votos += (x == candidato) ? 1 : -1;
        }
        // 2ª pasada: el candidato solo es bueno si de verdad supera la mitad
        int veces = 0;
        for (int x : v) {
            if (x == candidato) {
                veces++;
            }
        }
        return veces > v.length / 2 ? candidato : -1;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        int[][] casos = {{3, 3, 4, 2, 3, 3, 1}, {1, 2, 3, 4}, {7}, {2, 2, 1, 1}, {5, 1, 5, 2, 5}, {}};
        int[] esperado = {3, -1, 7, -1, 5, -1};
        int fallos = 0;

        System.out.println("---ELEMENTO MAYORITARIO---");
        for (int i = 0; i < casos.length; i++) {
            int r = mayoritario(casos[i]);
            System.out.println(java.util.Arrays.toString(casos[i]) + " -> " + (r == -1 ? "no hay" : r));
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
