//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Tienda.java
//Cobra cada carrito probando las formas de pago en orden hasta que una acepta.

//Carpeta a la que pertenece
package formas_pago;

//Nombre de la clase
public class Tienda {

    // 1.Atributos
    private double cobrado;
    private double comisiones;

    // 3.Getters
    public double getCobrado() {
        return cobrado;
    }

    public double getComisiones() {
        return comisiones;
    }

    // 4.Métodos
    // MÉTODO DE COBRAR: no sabe qué forma de pago es cada una, solo usa la interfaz
    public String cobrar(double importe, FormaPago[] formas) {
        for (FormaPago f : formas) {
            double c = f.comision(importe); // La calculamos antes de pagar
            if (f.pagar(importe)) {
                cobrado = FormaPago.redondear(cobrado + importe);
                comisiones = FormaPago.redondear(comisiones + c);
                return importe + " € cobrados con " + f.nombre();
            }
        }
        return importe + " € RECHAZADO: ninguna forma de pago lo acepta";
    }
}
