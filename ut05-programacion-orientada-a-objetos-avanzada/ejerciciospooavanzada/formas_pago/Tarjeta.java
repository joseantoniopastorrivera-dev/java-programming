//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Tarjeta.java
//Tarjeta de crédito con límite y una comisión del 1 %.

//Carpeta a la que pertenece
package formas_pago;

//Nombre de la clase
public class Tarjeta implements FormaPago {

    // 1.Atributos
    private double disponible;

    // 2.Constructor
    public Tarjeta(double limite) {
        this.disponible = limite;
    }

    // 4.Métodos
    @Override
    public double comision(double importe) {
        return FormaPago.redondear(importe * 0.01);
    }

    @Override
    public boolean pagar(double importe) {
        double total = importe + comision(importe);
        if (total > disponible) {
            return false;
        }
        disponible = FormaPago.redondear(disponible - total);
        return true;
    }

    @Override
    public String nombre() {
        return "Tarjeta (quedan " + disponible + " €)";
    }
}
