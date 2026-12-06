//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase TarjetaTransporte.java
//Tarjeta de transporte con saldo: recarga, pago de viajes con tarifa joven y transbordo gratis en 60 minutos.

//Carpeta a la que pertenece
package tarjeta_transporte;

//Nombre de la clase
public class TarjetaTransporte {

    // 1.Atributos
    public static final double PRECIO_VIAJE = 1.50;
    public static final double DESCUENTO_JOVEN = 0.5;  // Paga la mitad
    public static final int MINUTOS_TRANSBORDO = 60;
    private static int siguienteNumero = 1; // static: compartido por todas las tarjetas
    private final int numero;
    private final boolean joven;
    private double saldo;
    private int viajes;
    private int minutoUltimoPago = -1; // -1: todavía no ha pagado ningún viaje

    // 2.Constructor
    public TarjetaTransporte(boolean joven) {
        this.numero = siguienteNumero++; // Cada tarjeta nueva recibe el número siguiente
        this.joven = joven;
        this.saldo = 0;
    }

    // 3.Métodos
    public void recargar(double importe) {
        // !(importe > 0) rechaza también NaN, que con "importe <= 0" se colaría y dejaría el saldo en NaN
        if (!(importe > 0)) {
            throw new IllegalArgumentException("La recarga tiene que ser positiva");
        }
        saldo += importe;
    }

    // Precio de un viaje para esta tarjeta
    public double precio() {
        return joven ? PRECIO_VIAJE * DESCUENTO_JOVEN : PRECIO_VIAJE;
    }

    // Intenta validar un viaje en el minuto indicado. Devuelve lo cobrado o -1 si no hay saldo
    public double validar(int minuto) {
        // Transbordo: si pagó hace menos de 60 minutos, el viaje es gratis
        // minuto >= minutoUltimoPago: un minuto anterior al último pago no es un transbordo
        if (minutoUltimoPago >= 0 && minuto >= minutoUltimoPago && minuto - minutoUltimoPago < MINUTOS_TRANSBORDO) {
            viajes++;
            return 0;
        }
        double p = precio();
        if (saldo < p) {
            return -1; // No dejamos saldo negativo
        }
        saldo -= p;
        viajes++;
        minutoUltimoPago = minuto;
        return p;
    }

    // 4.Getters
    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getViajes() {
        return viajes;
    }

    // 5.toString
    @Override
    public String toString() {
        return String.format("Tarjeta %d%s: saldo %.2f €, %d viajes", numero, joven ? " (joven)" : "", saldo, viajes);
    }
}
