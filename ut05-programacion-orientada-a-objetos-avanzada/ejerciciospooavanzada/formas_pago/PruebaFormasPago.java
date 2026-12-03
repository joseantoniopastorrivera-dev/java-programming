//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaFormasPago.java
//Prueba la tienda con varios carritos y las tres formas de pago.

//Carpeta a la que pertenece
package formas_pago;

//Nombre de la clase
public class PruebaFormasPago {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Preparamos la tienda y las formas de pago en orden de preferencia
        Tienda tienda = new Tienda();
        Efectivo efectivo = new Efectivo(60);
        FormaPago[] formas = {efectivo, new Bizum(), new Tarjeta(1000)};

        // Cobramos varios carritos
        System.out.println("---COBRAMOS LOS CARRITOS---");
        double[] carritos = {23.45, 120.00, 750.00, 400.00};
        for (double c : carritos) {
            System.out.println(tienda.cobrar(c, formas));
        }
        System.out.println("Total cobrado: " + tienda.getCobrado() + " €, comisiones: " + tienda.getComisiones() + " €");

        // Veredicto final:
        // 23,45 en efectivo (vuelta 6,55), 120 por Bizum, 750 con tarjeta (+7,50) y 400 por Bizum
        boolean ok = tienda.getCobrado() == 1293.45 && tienda.getComisiones() == 7.5;
        System.out.println(ok ? "\nTodas las pruebas correctas" : "\nHay fallos");
    }
}
