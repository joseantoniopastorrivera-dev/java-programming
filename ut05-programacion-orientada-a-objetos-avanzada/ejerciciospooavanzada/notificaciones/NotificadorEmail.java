//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase NotificadorEmail.java
//Envía avisos por correo si la dirección tiene una arroba y un punto detrás.

//Carpeta a la que pertenece
package notificaciones;

//Nombre de la clase
public class NotificadorEmail implements Notificador {

    // MÉTODO ENVIAR
    @Override
    public boolean enviar(String destino, String mensaje) {
        if (destino == null) {
            return false; // Igual que NotificadorPush: sin destino no se envía
        }
        int arroba = destino.indexOf('@');
        // Tiene que haber algo antes de la @ y un punto después de ella
        boolean valido = arroba > 0 && destino.indexOf('.', arroba) > arroba + 1;
        if (valido) {
            System.out.println("  [EMAIL a " + destino + "] " + mensaje);
        }
        return valido;
    }

    @Override
    public String canal() {
        return "Email";
    }
}
