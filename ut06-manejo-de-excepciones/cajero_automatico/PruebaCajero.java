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

    // Contador de pruebas fallidas
    private static int fallos = 0;

    // Método que mete un PIN, muestra el resultado y cuenta un fallo si no sale lo esperado
    private static void pin(Cajero c, String p, boolean debeEntrar) {
        boolean entra = false;
        try {
            c.introducirPin(p);
            entra = true;
            System.out.println("PIN " + p + ": correcto");
        } catch (PinIncorrectoException e) {           // Capturamos la hija concreta para poder leer sus datos
            System.out.println("PIN " + p + ": " + e.getMessage() + (e.getIntentosRestantes() == 1 ? " ¡Último intento!" : ""));
        } catch (TarjetaBloqueadaException e) {
            System.out.println("PIN " + p + ": " + e.getMessage());
        }
        if (entra != debeEntrar) fallos++;
    }

    // Método que intenta retirar, muestra el resultado y cuenta un fallo si no sale lo esperado
    private static void retirar(Cajero c, int cantidad, boolean debeDar) {
        boolean da = false;
        try {
            System.out.println("Retirar " + cantidad + " € -> billetes " + c.retirar(cantidad) + " | saldo " + c.consultarSaldo() + " €");
            da = true;
        } catch (CajeroException e) { // Capturamos la madre: así cogemos cualquier fallo del cajero
            System.out.println("Retirar " + cantidad + " € -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        if (da != debeDar) fallos++;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Creamos el cajero con PIN y saldo inventados. Billetes: 10 de 50, 5 de 20 y 5 de 10
        Cajero c = new Cajero("1234", 1000, 10, 5, 5);

        // Probamos a operar sin meter el PIN
        System.out.println("--- Sin PIN ---");
        try {
            c.consultarSaldo();
            fallos++; // Si llegamos aquí, ha dejado operar sin PIN
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Probamos un PIN incorrecto y luego el correcto
        System.out.println("\n--- PIN ---");
        pin(c, "0000", false);
        pin(c, "1234", true); // Correcto: reinicia los fallos

        // Probamos varias retiradas
        System.out.println("\n--- Retiradas ---");
        retirar(c, 180, true);  // 3×50 + 1×20 + 1×10
        retirar(c, 75, false);   // No es múltiplo de 10
        retirar(c, 300, true);  // 6×50. Llevamos 480: dentro del límite
        retirar(c, 200, false);  // 480 + 200 > 600
        retirar(c, 100, true);  // Solo queda 1 de 50: 1×50 + 2×20 + 1×10
        if (c.consultarSaldo() != 420) fallos++; // 1000 - 180 - 300 - 100
        c.retirarTarjeta();

        // Probamos un cajero casi sin billetes
        System.out.println("\n--- Cajero casi vacío ---");
        Cajero vacio = new Cajero("5555", 500, 0, 0, 3); // Solo tiene 3 billetes de 10
        pin(vacio, "5555", true);
        retirar(vacio, 50, false);  // Hay saldo, pero no billetes
        retirar(vacio, 600, false); // 600 > 500 de saldo
        retirar(vacio, 30, true);  // Justo lo que queda

        // Probamos el bloqueo
        System.out.println("\n--- Bloqueo ---");
        Cajero otro = new Cajero("4321", 50, 1, 1, 1);
        pin(otro, "1111", false);
        pin(otro, "2222", false);
        pin(otro, "3333", false); // Tercer fallo: bloqueada
        pin(otro, "4321", false); // Ni con el bueno

        // Probamos que bloquear la tarjeta con la sesión abierta impide seguir sacando dinero
        System.out.println("\n--- Bloqueo con la sesión abierta ---");
        Cajero abierto = new Cajero("2468", 500, 5, 5, 5);
        pin(abierto, "2468", true);
        pin(abierto, "1111", false);
        pin(abierto, "2222", false);
        pin(abierto, "3333", false); // Tercer fallo: bloqueada
        try {
            abierto.retirar(50);
            System.out.println("FALLO: ha dejado sacar dinero con la tarjeta bloqueada");
            fallos++;
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (CajeroException e) {
            System.out.println("FALLO: excepción inesperada " + e.getMessage());
            fallos++;
        }

        // Probamos que el constructor rechaza datos negativos
        System.out.println("\n--- Datos negativos ---");
        try {
            new Cajero("1234", 1000, -1, 5, 10);
            System.out.println("FALLO: ha aceptado billetes negativos");
            fallos++;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
