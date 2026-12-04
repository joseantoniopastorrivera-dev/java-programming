//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase abstracta Cuenta.java
//Padre de todas las cuentas: ingresar, retirar con excepción comprobada, intereses y historial de movimientos.

//Carpeta a la que pertenece
package banco_ampliado; // Todas las clases del ejercicio comparten paquete

//Importamos ArrayList para el historial de movimientos
import java.util.ArrayList;

//Nombre de la clase
// abstract: no se pueden crear "Cuenta" a secas, solo sus hijas
public abstract class Cuenta {

    // 1.Atributos
    protected String numero;    // protected: lo ven las clases hijas
    protected String titular;   // Nombre del cliente
    protected double saldo;     // Dinero actual de la cuenta
    // final: la referencia a la lista no cambia, aunque sí su contenido
    protected final ArrayList<String> movimientos = new ArrayList<>();

    // 2.Constructor
    // Constructor común: lo llaman las hijas con super(...)
    public Cuenta(String numero, String titular, double saldoInicial) {
        if (!Double.isFinite(saldoInicial) || saldoInicial < 0) { // isFinite descarta NaN e infinito
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo: " + saldoInicial);
        }
        this.numero = numero;           // this distingue el atributo del parámetro
        this.titular = titular;
        this.saldo = saldoInicial;
        movimientos.add("Apertura: " + String.format("%.2f €", saldoInicial)); // Apuntamos el primer movimiento
    }

    // 3.Métodos
    // MÉTODO PARA INGRESAR: solo cantidades positivas
    public void ingresar(double cantidad) {
        // Ingresar 0 o un negativo no tiene sentido. Con NaN, "cantidad <= 0" es false y
        // el saldo quedaría en NaN para siempre: por eso comprobamos antes isFinite
        if (!Double.isFinite(cantidad) || cantidad <= 0) {
            // IllegalArgumentException es no comprobada: indica un error de quien llama
            throw new IllegalArgumentException("La cantidad a ingresar debe ser positiva");
        }
        saldo += cantidad; // Sumamos al saldo
        movimientos.add("Ingreso: +" + String.format("%.2f €", cantidad)); // Lo apuntamos
    }

    // MÉTODO PARA RETIRAR: "throws" avisa de que puede lanzar la excepción comprobada
    public void retirar(double cantidad) throws SaldoInsuficienteException {
        if (!Double.isFinite(cantidad) || cantidad <= 0) { // Misma validación que en ingresar
            throw new IllegalArgumentException("La cantidad a retirar debe ser positiva");
        }
        if (cantidad > getDisponible()) { // Comparamos con lo disponible, no con el saldo:
                                          // así CuentaCorriente puede sumar su descubierto
            throw new SaldoInsuficienteException(cantidad, getDisponible()); // Cortamos el método aquí
        }
        saldo -= cantidad; // Solo llegamos aquí si había dinero suficiente
        movimientos.add("Retirada: -" + String.format("%.2f €", cantidad)); // Lo apuntamos
    }

    // Lo que se puede sacar. Por defecto, el saldo; las hijas lo pueden redefinir
    public double getDisponible() {
        return saldo;
    }

    // Método abstracto: cada tipo de cuenta calcula sus intereses a su manera (polimorfismo)
    public abstract double calcularInteres();

    // 4.Getters: el resto de clases leen los datos sin poder cambiarlos
    public String getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    // Mostramos el historial, un movimiento por línea
    public void mostrarMovimientos() {
        System.out.println("Movimientos de " + numero + ":");
        for (String m : movimientos) { // for-each: recorremos la lista sin índices
            System.out.println("  - " + m);
        }
    }

    // 5.toString
    // getClass().getSimpleName() escribe el tipo real (CuentaCorriente…)
    @Override
    public String toString() {
        return String.format("%s %s | Titular: %s | Saldo: %.2f €",
                getClass().getSimpleName(), numero, titular, saldo);
    }
}
