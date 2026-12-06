//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase PruebaTemporizador.java
//Prueba el Temporizador: cuenta atrás, pausa, alarma, botón de +1 minuto y tiempos no válidos.

//Carpeta a la que pertenece
package temporizador;

//Nombre de la clase
public class PruebaTemporizador {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Cuenta atrás normal
        System.out.println("---CUENTA ATRÁS---");
        Temporizador t = new Temporizador(0, 5);
        System.out.println(t);
        t.tic(); // Aún no está en marcha: no baja
        if (t.getSegundosRestantes() != 5) fallos++;
        t.arrancar();
        t.tic();
        t.tic();
        System.out.println(t);
        if (!t.toString().equals("00:03 (en marcha)")) fallos++;

        // Pausa: los tics no cuentan
        t.pausar();
        t.tic();
        if (t.getSegundosRestantes() != 3) fallos++;

        // Llega a cero y suena
        t.arrancar();
        for (int i = 0; i < 10; i++) {
            t.tic(); // Damos tics de más: al llegar a 0 se para solo
        }
        System.out.println(t);
        if (t.getSegundosRestantes() != 0 || !t.isSonando() || t.isEnMarcha()) fallos++;
        t.apagarAlarma();
        if (t.isSonando()) fallos++;

        // Botón +1 minuto y tope de 99:59
        System.out.println("\n---BOTÓN +1 MINUTO---");
        Temporizador largo = new Temporizador(99, 30);
        largo.sumarMinuto();
        System.out.println(largo);
        if (largo.getSegundosRestantes() != Temporizador.MAXIMO) fallos++;

        // Tiempos que no valen
        System.out.println("\n---TIEMPOS NO VÁLIDOS---");
        int[][] malos = {{-1, 0}, {5, 60}, {100, 0}};
        for (int[] m : malos) {
            try {
                new Temporizador(m[0], m[1]);
                fallos++; // Si llega aquí, no ha saltado la excepción
            } catch (IllegalArgumentException e) {
                System.out.println("Rechazado: " + e.getMessage());
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
