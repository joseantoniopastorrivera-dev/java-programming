//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase CuentaPlazoFijo.java
//Cuenta a plazo fijo: da un 3,5 % anual y no deja retirar dinero antes de vencer.

//Carpeta a la que pertenece
package banco_ampliado;

//Nombre de la clase
public class CuentaPlazoFijo extends Cuenta {

    // 1.Atributos
    private static final double INTERES_ANUAL = 0.035; // 3,5 % al año
    private final int anios; // "anios" en vez de "años": la ñ compila, pero da problemas de codificación

    // 2.Constructor
    public CuentaPlazoFijo(String numero, String titular, double saldoInicial, int anios) {
        super(numero, titular, saldoInicial); // Parte común
        this.anios = anios;                   // Duración del depósito
    }

    // 3.Métodos
    // Interés simple: saldo × interés × años. Devolvemos solo los intereses
    @Override
    public double calcularInteres() {
        return saldo * INTERES_ANUAL * anios;
    }

    // Un plazo fijo no deja sacar dinero antes de vencer: anulamos la retirada del padre.
    // UnsupportedOperationException es la excepción estándar de Java para "operación no permitida"
    @Override
    public void retirar(double cantidad) {
        // No hace falta "throws SaldoInsuficienteException": una redefinición puede lanzar
        // menos excepciones comprobadas que el método original, nunca más
        throw new UnsupportedOperationException("Un plazo fijo no admite retiradas hasta su vencimiento");
    }

    // 4.toString
    @Override
    public String toString() {
        return super.toString() + " | Plazo: " + anios + " años";
    }
}
