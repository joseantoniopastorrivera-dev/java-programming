//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase NotificadorSms.java
//Envía SMS a móviles españoles (9 dígitos que empiezan por 6 o 7) cortando el texto a 160 caracteres.

//Carpeta a la que pertenece
package notificaciones;

//Nombre de la clase
public class NotificadorSms implements Notificador {

    // 1.Atributos
    public static final int LIMITE = 160;

    // MÉTODO ENVIAR
    @Override
    public boolean enviar(String destino, String mensaje) {
        // matches comprueba el texto completo con una expresión regular: [67] y luego 8 dígitos
        if (!destino.matches("[67][0-9]{8}")) {
            return false;
        }
        String texto = mensaje.length() > LIMITE ? mensaje.substring(0, LIMITE) : mensaje;
        System.out.println("  [SMS a " + destino + "] " + texto);
        return true;
    }

    @Override
    public String canal() {
        return "SMS";
    }
}
