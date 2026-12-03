//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaNotificaciones.java
//Prueba los tres canales a través de la interfaz y el método default.

//Carpeta a la que pertenece
package notificaciones;

//Nombre de la clase
public class PruebaNotificaciones {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Guardamos los tres canales en un array del tipo de la interfaz (polimorfismo)
        Notificador[] canales = {new NotificadorEmail(), new NotificadorSms(), new NotificadorPush()};
        String[][] destinos = {
            {"ana@iesisidra.es", "mal-correo", "@sinusuario.es"},
            {"612345678", "512345678", "71234567"},
            {"tok-123", "  "}
        };
        int[] esperado = {1, 1, 1};
        int fallos = 0;

        // Enviamos el mismo aviso por todos los canales
        System.out.println("---ENVIAMOS EL AVISO---");
        for (int i = 0; i < canales.length; i++) {
            System.out.println(canales[i].canal() + ":");
            int ok = canales[i].enviarATodos(destinos[i], "Mañana no hay clase de PROG");
            System.out.println("  Enviados " + ok + " de " + destinos[i].length);
            if (ok != esperado[i]) fallos++;
        }

        // Probamos el corte de los SMS largos
        System.out.println("\n--SMS LARGO--");
        StringBuilder largo = new StringBuilder();
        for (int i = 0; i < 200; i++) {
            largo.append('x');
        }
        new NotificadorSms().enviar("700000000", largo.toString());

        // Veredicto final
        System.out.println(fallos == 0 ? "\nTodas las pruebas correctas" : "\nFallos: " + fallos);
    }
}
