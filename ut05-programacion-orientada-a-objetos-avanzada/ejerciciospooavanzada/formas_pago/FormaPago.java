//Autor: JAPR
//Fecha: 03/Dic/2026
//Interfaz FormaPago.java
//Lo que tiene que saber hacer cualquier forma de pago.

//Carpeta a la que pertenece
package formas_pago;

//Nombre de la interfaz
public interface FormaPago {

    // Intenta cobrar el importe (comisión incluida) y dice si lo ha conseguido
    boolean pagar(double importe);

    // Comisión que cobra esta forma de pago por un importe
    double comision(double importe);

    // Nombre para mostrar
    String nombre();

    // Método estático de la interfaz: se llama con FormaPago.redondear(...)
    static double redondear(double cantidad) {
        return Math.round(cantidad * 100) / 100.0;
    }
}
