//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase PruebaTarjeta.java
//Prueba la TarjetaTransporte: recargas, tarifa joven, transbordo gratis, falta de saldo y numeración.

//Carpeta a la que pertenece
package tarjeta_transporte;

//Nombre de la clase
public class PruebaTarjeta {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;
        final double EPS = 1e-9;

        // Tarjeta normal
        System.out.println("---TARJETA NORMAL---");
        TarjetaTransporte normal = new TarjetaTransporte(false);
        normal.recargar(3.0);
        if (Math.abs(normal.validar(0) - 1.5) > EPS) fallos++;  // Paga
        if (normal.validar(40) != 0) fallos++;                   // Transbordo gratis
        if (Math.abs(normal.validar(60) - 1.5) > EPS) fallos++; // Justo 60 min: ya paga
        if (normal.validar(200) != -1) fallos++;                  // Sin saldo
        System.out.println(normal);
        if (Math.abs(normal.getSaldo()) > EPS || normal.getViajes() != 3) fallos++;

        // Tarjeta joven
        System.out.println("\n---TARJETA JOVEN---");
        TarjetaTransporte joven = new TarjetaTransporte(true);
        joven.recargar(1.0);
        if (Math.abs(joven.validar(0) - 0.75) > EPS) fallos++;
        System.out.println(joven);
        if (Math.abs(joven.getSaldo() - 0.25) > EPS) fallos++;

        // Un minuto anterior al último pago no cuenta como transbordo
        TarjetaTransporte atras = new TarjetaTransporte(false);
        atras.recargar(3.0);
        atras.validar(100);
        if (Math.abs(atras.validar(0) - 1.5) > EPS) fallos++;

        // Números consecutivos (atras se creó después, así que comparamos solo normal y joven)
        if (joven.getNumero() != normal.getNumero() + 1) fallos++;

        // Recargas no válidas, NaN incluido
        double[] malas = {-5, 0, Double.NaN};
        for (double m : malas) {
            try {
                joven.recargar(m);
                fallos++;
            } catch (IllegalArgumentException e) {
                System.out.println("Rechazado " + m + ": " + e.getMessage());
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
