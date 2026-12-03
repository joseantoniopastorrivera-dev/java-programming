//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaConversor.java
//Prueba el Conversor y pide un número por teclado con como mucho tres intentos.

//Carpeta a la que pertenece
package conversor_seguro;

//Importamos el scanner
import java.util.Scanner;

//Nombre de la clase
public class PruebaConversor {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Probamos las conversiones
        System.out.println("---CONVERSIONES---");
        System.out.println("aEntero(\" 42 \", 0) = " + Conversor.aEntero(" 42 ", 0));
        System.out.println("aEntero(\"cuatro\", -1) = " + Conversor.aEntero("cuatro", -1));
        System.out.println("aDecimal(\"3,75\") = " + Conversor.aDecimal("3,75"));
        double[] r = Conversor.sumarLinea("3;4,5;x;10;;2.5");
        System.out.println("sumarLinea(\"3;4,5;x;10;;2.5\") = " + r[0] + " (ignorados " + (int) r[1] + ")");
        if (Conversor.aEntero(" 42 ", 0) != 42 || Conversor.aEntero("cuatro", -1) != -1) fallos++;
        if (r[0] != 20 || r[1] != 2) fallos++;
        try {
            Conversor.aDecimal("doce");
            fallos++;
        } catch (NumberFormatException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // Activamos el scanner
        Scanner scanner = new Scanner(System.in);

        // Pedimos una nota entre 1 y 10 con tres intentos
        System.out.println("\n--PEDIMOS UNA NOTA--");
        int nota = -1;
        for (int intento = 1; intento <= 3 && nota == -1; intento++) {
            System.out.print("Intento " + intento + ". Nota (1-10): ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String linea = scanner.nextLine();
            try {
                int n = Integer.parseInt(linea.trim());
                if (n < 1 || n > 10) {
                    throw new IllegalArgumentException("fuera de rango");
                }
                nota = n;
            } catch (NumberFormatException e) {
                System.out.println("  \"" + linea + "\" no es un número entero");
            } catch (IllegalArgumentException e) {
                // NumberFormatException hereda de IllegalArgumentException, por eso va antes
                System.out.println("  " + linea + " está " + e.getMessage());
            }
        }
        System.out.println(nota == -1 ? "Sin nota válida tras 3 intentos" : "Nota guardada: " + nota);

        // Apagamos el scanner para liberar memoria
        scanner.close();

        // Veredicto final
        System.out.println(fallos == 0 ? "\nTodas las pruebas correctas" : "\nFallos: " + fallos);
    }
}
