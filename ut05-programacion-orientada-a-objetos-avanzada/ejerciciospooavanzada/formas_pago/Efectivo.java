//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Efectivo.java
//Pago en efectivo con lo que lleva la cartera; guarda la última vuelta.

//Carpeta a la que pertenece
package formas_pago;

//Nombre de la clase
public class Efectivo implements FormaPago {

    // 1.Atributos
    private double cartera;
    private double ultimaVuelta;

    // 2.Constructor
    public Efectivo(double cartera) {
        this.cartera = cartera;
    }

    // 3.Getters
    public double getUltimaVuelta() {
        return ultimaVuelta;
    }

    // 4.Métodos
    @Override
    public double comision(double importe) {
        return 0;
    }

    @Override
    public boolean pagar(double importe) {
        if (importe > cartera) {
            return false;
        }
        // Pagamos con billetes de 10 € redondeando hacia arriba y nos devuelven la vuelta
        double entregado = Math.min(cartera, Math.ceil(importe / 10) * 10);
        ultimaVuelta = FormaPago.redondear(entregado - importe);
        cartera = FormaPago.redondear(cartera - importe);
        return true;
    }

    @Override
    public String nombre() {
        return "Efectivo (vuelta " + ultimaVuelta + " €)";
    }
}
