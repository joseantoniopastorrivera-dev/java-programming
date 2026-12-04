//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase PruebaCajero.java
//Prueba el cajero: operar sin PIN, PIN incorrecto, retiradas, falta de billetes y bloqueo de la tarjeta.

//Carpeta a la que pertenece
package cajero_automatico;

//Importamos las excepciones hijas
import cajero_automatico.CajeroException.PinIncorrectoException;
import cajero_automatico.CajeroException.TarjetaBloqueadaException;

//Nombre de la clase
public class PruebaCajero {

    // Método que mete un PIN y muestra el resultado
    private static void pin(Cajero c, String p) {
        try {
            c.introducirPin(p);
            System.out.println("PIN " + p + ": correcto");
        } catch (PinIncorrectoException e) {           // Capturamos la hija concreta para poder leer sus datos
            System.out.println("PIN " + p + ": " + e.getMessage() + (e.getIntentosRestantes() == 1 ? " ¡Último intento!" : ""));
        } catch (TarjetaBloqueadaException e) {
            System.out.println("PIN " + p + ": " + e.getMessage());
        }
    }

    // Método que intenta retirar y muestra el resultado
    private static void retirar(Cajero c, int cantidad) {
        try {
            System.out.println("Retirar " + cantidad + " € -> billetes " + c.retirar(cantidad) + " | saldo " + c.consultarSaldo() + " €");
        } catch (CajeroException e) { // Capturamos la madre: así cogemos cualquier fallo del cajero
            System.out.println("Retirar " + cantidad + " € -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Creamos el cajero con PIN y saldo inventados. Billetes: 10 de 50, 5 de 20 y 5 de 10
        Cajero c = new Cajero("1234", 1000, 10, 5, 5);

        // Probamos a operar sin meter el PIN
        System.out.println("--- Sin PIN ---");
        try {
            c.consultarSaldo();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Probamos un PIN incorrecto y luego el correcto
        System.out.println("\n--- PIN ---");
        pin(c, "0000");
        pin(c, "1234"); // Correcto: reinicia los fallos

        // Probamos varias retiradas
        System.out.println("\n--- Retiradas ---");
        retirar(c, 180);  // 3×50 + 1×20 + 1×10
        retirar(c, 75);   // No es múltiplo de 10
        retirar(c, 300);  // 6×50. Llevamos 480: dentro del límite
        retirar(c, 200);  // 480 + 200 > 600
        retirar(c, 100);  // Solo queda 1 de 50: 1×50 + 2×20 + 1×10
        c.retirarTarjeta();

        // Probamos un cajero casi sin billetes
        System.out.println("\n--- Cajero casi vacío ---");
        Cajero vacio = new Cajero("5555", 500, 0, 0, 3); // Solo tiene 3 billetes de 10
        pin(vacio, "5555");
        retirar(vacio, 50);  // Hay saldo, pero no billetes
        retirar(vacio, 600); // 600 > 500 de saldo
        retirar(vacio, 30);  // Justo lo que queda

        // Probamos el bloqueo
        System.out.println("\n--- Bloqueo ---");
        Cajero otro = new Cajero("4321", 50, 1, 1, 1);
        pin(otro, "1111");
        pin(otro, "2222");
        pin(otro, "3333"); // Tercer fallo: bloqueada
        pin(otro, "4321"); // Ni con el bueno

        // Probamos que bloquear la tarjeta con la sesión abierta impide seguir sacando dinero
        System.out.println("\n--- Bloqueo con la sesión abierta ---");
        Cajero abierto = new Cajero("2468", 500, 5, 5, 5);
        pin(abierto, "2468");
        pin(abierto, "1111");
        pin(abierto, "2222");
        pin(abierto, "3333"); // Tercer fallo: bloqueada
        try {
            abierto.retirar(50);
            System.out.println("FALLO: ha dejado sacar dinero con la tarjeta bloqueada");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (CajeroException e) {
            System.out.println("FALLO: excepción inesperada " + e.getMessage());
        }

        // Probamos que el constructor rechaza datos negativos
        System.out.println("\n--- Datos negativos ---");
        try {
            new Cajero("1234", 1000, -1, 5, 10);
            System.out.println("FALLO: ha aceptado billetes negativos");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
