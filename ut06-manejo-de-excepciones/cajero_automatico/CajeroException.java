//Autor: JAPR
//Fecha: 30/Nov/2026
//Jerarquía de excepciones del cajero: CajeroException.java

package cajero_automatico;

// Madre de todas las excepciones del cajero. Las hijas son clases anidadas static, públicas,
// para tener la jerarquía entera en un solo fichero
public class CajeroException extends Exception {
    private static final long serialVersionUID = 1L;

    public CajeroException(String mensaje) {
        super(mensaje);
    }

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

    public static class TarjetaBloqueadaException extends CajeroException {
        private static final long serialVersionUID = 1L;

        public TarjetaBloqueadaException() {
            super("Tarjeta bloqueada: contacte con su banco");
        }
    }

    public static class OperacionNoValidaException extends CajeroException {
        private static final long serialVersionUID = 1L;

        public OperacionNoValidaException(String mensaje) {
            super(mensaje);
        }
    }
}
