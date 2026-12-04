//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase CuentaCorriente.java
//Cuenta corriente: permite quedarse en descubierto hasta un límite y da un 1,5 % de interés.

//Carpeta a la que pertenece
package banco_ampliado;

//Nombre de la clase
// extends: hereda atributos y métodos de Cuenta
public class CuentaCorriente extends Cuenta {

    // 1.Atributos
    private static final double INTERES = 0.015; // 1,5 %. static final: una constante común a todas
    private final double limiteDescubierto;      // Cuánto puede quedar en negativo

    // 2.Constructor
    public CuentaCorriente(String numero, String titular, double saldoInicial, double limiteDescubierto) {
        super(numero, titular, saldoInicial);       // Primero construimos la parte de Cuenta
        if (!Double.isFinite(limiteDescubierto) || limiteDescubierto < 0) { // Negativo restaría al disponible
            throw new IllegalArgumentException("El descubierto no puede ser negativo: " + limiteDescubierto);
        }
        this.limiteDescubierto = limiteDescubierto; // Después, lo propio de la hija
    }

    // 3.Métodos
    // Redefinimos lo disponible: saldo más descubierto. retirar() de Cuenta llama a este
    // método sin saber qué hija es: eso es polimorfismo (enlace dinámico)
    @Override
    public double getDisponible() {
        return saldo + limiteDescubierto;
    }

    // Devolvemos solo los intereses. El ejercicio original devolvía saldo + intereses
    @Override
    public double calcularInteres() {
        if (saldo <= 0) { // En descubierto no se pagan intereses
            return 0;
        }
        return saldo * INTERES;
    }

    // 4.toString
    // Reutilizamos el toString del padre (super.toString()) y le añadimos el descubierto
    @Override
    public String toString() {
        return super.toString() + String.format(" | Descubierto: %.2f €", limiteDescubierto);
    }
}
