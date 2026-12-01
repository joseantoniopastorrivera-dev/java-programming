//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase PruebaCronometro.java
//Prueba la lógica del cronómetro con un reloj falso que adelantamos a mano, sin esperar de verdad.

//Carpeta a la que pertenece
package cronometro;

//Nombre de la clase
public class PruebaCronometro {

    // Reloj falso (lo adelantamos a mano) y contador de fallos
    private static long ahora = 0;
    private static int fallos = 0;

    // Método que compara lo obtenido con lo esperado y lo muestra por pantalla
    private static void comprobar(String caso, Object obtenido, Object esperado) {
        boolean ok = obtenido.equals(esperado);
        if (!ok) fallos++;
        System.out.printf("%-34s %-10s %s%n", caso, obtenido, ok ? "OK" : "FALLO (esperado " + esperado + ")");
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Lambda como LongSupplier: cada vez que el cronómetro pregunta la hora, devuelve "ahora"
        Cronometro c = new Cronometro(() -> ahora);

        // Probamos iniciar, vuelta, pausa y el paso del minuto
        comprobar("parado al principio", c.tiempoMs(), 0L);
        c.iniciar();
        ahora += 1500;
        comprobar("1,5 s en marcha", Cronometro.formatear(c.tiempoMs()), "00:01.50");
        comprobar("vuelta 1", Cronometro.formatear(c.vuelta()), "00:01.50");
        ahora += 2000;
        c.pausar();
        ahora += 10000;                                   // En pausa no cuenta
        comprobar("pausado (no cuentan los 10 s)", Cronometro.formatear(c.tiempoMs()), "00:03.50");
        c.iniciar();
        ahora += 61234 - 3500;                            // Hasta 61,234 s en total
        comprobar("pasa del minuto", Cronometro.formatear(c.tiempoMs()), "01:01.23");
        c.vuelta();
        comprobar("número de vueltas", c.getVueltas().size(), 2);
        c.iniciar();                                      // Iniciar dos veces no reinicia el tramo
        comprobar("iniciar dos veces no cambia", c.tiempoMs(), 61234L);

        // Probamos reiniciar y el formato
        c.pausar();
        c.reiniciar();
        comprobar("reiniciado", c.tiempoMs(), 0L);
        comprobar("sin vueltas", c.getVueltas().size(), 0);
        comprobar("formatear 59 min 59,99 s", Cronometro.formatear(3_599_990), "59:59.99");

        // Probamos el error de marcar vuelta parado
        try {
            c.vuelta();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas OK" : fallos + " pruebas fallidas");
    }
}
