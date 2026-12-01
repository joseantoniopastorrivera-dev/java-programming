//Autor: JAPR
//Fecha: 30/Nov/2026
//Excepción CajeroException.java
//Jerarquía de excepciones del cajero: la madre y sus tres hijas (PIN incorrecto, tarjeta bloqueada y operación no válida).

//Carpeta a la que pertenece
package cajero_automatico;

//Nombre de la clase
// Madre de todas las excepciones del cajero. Las hijas son clases anidadas static, públicas,
// para tener la jerarquía entera en un solo fichero
public class CajeroException extends Exception {
    private static final long serialVersionUID = 1L; // Número de versión que pide Serializable (las excepciones lo son)

    // Constructor con el mensaje
    public CajeroException(String mensaje) {
        super(mensaje);
    }

    // HIJA 1: PIN INCORRECTO (guarda los intentos que quedan)
    public static class PinIncorrectoException extends CajeroException {
        private static final long serialVersionUID = 1L;
        private final int intentosRestantes;

        public PinIncorrectoException(int intentosRestantes) {
            super("PIN incorrecto. Intentos restantes: " + intentosRestantes);
            this.intentosRestantes = intentosRestantes;
        }

        public int getIntentosRestantes() {
            return intentosRestantes;
        }
    }

    // HIJA 2: TARJETA BLOQUEADA
    public static class TarjetaBloqueadaException extends CajeroException {
        private static final long serialVersionUID = 1L;

        public TarjetaBloqueadaException() {
            super("Tarjeta bloqueada: contacte con su banco");
        }
    }

    // HIJA 3: OPERACIÓN NO VÁLIDA
    public static class OperacionNoValidaException extends CajeroException {
        private static final long serialVersionUID = 1L;

        public OperacionNoValidaException(String mensaje) {
            super(mensaje);
        }
    }
}
