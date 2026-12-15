//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que pase un número escrito en binario a decimal recorriendo sus cifras
//de izquierda a derecha: en cada paso se multiplica lo que llevamos por 2 y se suma la cifra.

//Nombre de la clase
public class BinarioADecimal {

    // Método que pasa de binario a decimal
    static int aDecimal(String binario) {
        int valor = 0;
        for (int i = 0; i < binario.length(); i++) {
            valor = valor * 2 + (binario.charAt(i) - '0'); // Restar '0' convierte el carácter en su número
        }
        return valor;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"0", "1011", "11111111", "100000"};
        int[] esperado = {0, 11, 255, 32};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---BINARIO A DECIMAL---");
        for (int i = 0; i < casos.length; i++) {
            int r = aDecimal(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
