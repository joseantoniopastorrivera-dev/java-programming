//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que aplique la rutina de Kaprekar a un número de 4 cifras que no las tenga todas iguales:
//se ordenan sus cifras de mayor a menor y de menor a mayor, se restan, y se repite con el resultado.
//Siempre se llega a 6174 en 7 pasos como mucho. Ejemplo: 3524 -> 3087 -> 8352 -> 6174 (3 pasos).

//Nombre de la clase
public class ConstanteKaprekar {

    // MÉTODO QUE HACE UN PASO: mayor - menor con las cifras ordenadas
    static int paso(int n) {
        // Sacamos las 4 cifras (si n < 1000 la primera es un 0, que también cuenta)
        int[] c = new int[4];
        for (int i = 0; i < 4; i++) {
            c[i] = n % 10;
            n /= 10;
        }
        // Ordenamos de menor a mayor con burbuja (son solo 4 cifras)
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3 - i; j++) {
                if (c[j] > c[j + 1]) {
                    int aux = c[j];
                    c[j] = c[j + 1];
                    c[j + 1] = aux;
                }
            }
        }
        int menor = c[0] * 1000 + c[1] * 100 + c[2] * 10 + c[3];
        int mayor = c[3] * 1000 + c[2] * 100 + c[1] * 10 + c[0];
        return mayor - menor;
    }

    // MÉTODO QUE CUENTA LOS PASOS HASTA 6174 (-1 si el número no vale)
    static int pasosHasta6174(int n) {
        if (n < 0 || n > 9999 || n % 1111 == 0) {
            return -1; // 1111, 2222... dan 0 y no llegan nunca
        }
        int pasos = 0;
        while (n != 6174) {
            n = paso(n);
            pasos++;
        }
        return pasos;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Casos con resultado conocido
        int[] numeros = {3524, 6174, 2111, 1000, 5555};
        int[] esperado = {3, 0, 5, 5, -1};
        System.out.println("---RUTINA DE KAPREKAR---");
        for (int i = 0; i < numeros.length; i++) {
            int r = pasosHasta6174(numeros[i]);
            System.out.println(numeros[i] + " -> " + (r == -1 ? "no vale" : r + " pasos"));
            if (r != esperado[i]) fallos++;
        }

        // Comprobamos la propiedad con todos los números válidos
        int maximo = 0;
        for (int n = 1; n <= 9999; n++) {
            if (n % 1111 != 0) {
                maximo = Math.max(maximo, pasosHasta6174(n));
            }
        }
        System.out.println("Máximo de pasos entre 1 y 9999: " + maximo);
        if (maximo != 7) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
