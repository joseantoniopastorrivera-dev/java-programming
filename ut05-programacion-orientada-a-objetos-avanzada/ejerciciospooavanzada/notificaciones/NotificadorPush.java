//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase NotificadorPush.java
//Envía notificaciones push a cualquier token de dispositivo que no esté vacío.

//Carpeta a la que pertenece
package notificaciones;

//Nombre de la clase
public class NotificadorPush implements Notificador {

    // MÉTODO ENVIAR
    @Override
    public boolean enviar(String destino, String mensaje) {
        if (destino == null || destino.trim().isEmpty()) {
            return false;
        }
        System.out.println("  [PUSH a " + destino + "] " + mensaje);
        return true;
    }

    @Override
    public String canal() {
        return "Push";
    }
}
