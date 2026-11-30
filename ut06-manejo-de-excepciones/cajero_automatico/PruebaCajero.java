//Autor: JAPR
//Fecha: 30/Nov/2026
//Programa PruebaCajero.java

package cajero_automatico;

import cajero_automatico.CajeroException.PinIncorrectoException;
import cajero_automatico.CajeroException.TarjetaBloqueadaException;

public class PruebaCajero {

    private static void pin(Cajero c, String p) {
        try {
            c.introducirPin(p);
            System.out.println("PIN " + p + ": correcto");
        } catch (PinIncorrectoException e) {           // Hija concreta: se pueden leer sus datos
            System.out.println("PIN " + p + ": " + e.getMessage() + (e.getIntentosRestantes() == 1 ? " ¡Último intento!" : ""));
        } catch (TarjetaBloqueadaException e) {
            System.out.println("PIN " + p + ": " + e.getMessage());
        }
    }

    private static void retirar(Cajero c, int cantidad) {
        try {
            System.out.println("Retirar " + cantidad + " € -> billetes " + c.retirar(cantidad) + " | saldo " + c.consultarSaldo() + " €");
        } catch (CajeroException e) { // Madre: captura cualquier fallo del cajero
            System.out.println("Retirar " + cantidad + " € -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // PIN y saldo inventados para la prueba. Billetes: 10 de 50, 5 de 20 y 5 de 10
        Cajero c = new Cajero("1234", 1000, 10, 5, 5);

        System.out.println("--- Sin PIN ---");
        try {
            c.consultarSaldo();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n--- PIN ---");
        pin(c, "0000");
        pin(c, "1234"); // Correcto: reinicia los fallos

        System.out.println("\n--- Retiradas ---");
        retirar(c, 180);  // 3×50 + 1×20 + 1×10
        retirar(c, 75);   // No es múltiplo de 10
        retirar(c, 300);  // 6×50. Llevamos 480: dentro del límite
        retirar(c, 200);  // 480 + 200 > 600
        retirar(c, 100);  // Solo queda 1 de 50: 1×50 + 2×20 + 1×10
        c.retirarTarjeta();

        System.out.println("\n--- Cajero casi vacío ---");
        Cajero vacio = new Cajero("5555", 500, 0, 0, 3); // Solo tiene 3 billetes de 10
        pin(vacio, "5555");
        retirar(vacio, 50);  // Hay saldo, pero no billetes
        retirar(vacio, 600); // 600 > 500 de saldo
        retirar(vacio, 30);  // Justo lo que queda

        System.out.println("\n--- Bloqueo ---");
        Cajero otro = new Cajero("4321", 50, 1, 1, 1);
        pin(otro, "1111");
        pin(otro, "2222");
        pin(otro, "3333"); // Tercer fallo: bloqueada
        pin(otro, "4321"); // Ni con el bueno
    }
}
