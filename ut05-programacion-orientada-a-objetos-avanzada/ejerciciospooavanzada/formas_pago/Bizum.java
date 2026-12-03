//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Bizum.java
//Pago por Bizum: gratis, pero con un máximo de 500 € por operación.

//Carpeta a la que pertenece
package formas_pago;

//Nombre de la clase
public class Bizum implements FormaPago {

    // 1.Atributos
    public static final double MAXIMO = 500;

    // 4.Métodos
    @Override
    public double comision(double importe) {
        return 0;
    }

    @Override
    public boolean pagar(double importe) {
        return importe <= MAXIMO; // Suponemos que la cuenta tiene saldo; el límite es por operación
    }

    @Override
    public String nombre() {
        return "Bizum";
    }
}
