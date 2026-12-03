//Autor: JAPR
//Fecha: 03/Dic/2026
//Interfaz Notificador.java
//Contrato común para enviar avisos por cualquier canal, con un método default para envíos masivos.

//Carpeta a la que pertenece
package notificaciones;

//Nombre de la interfaz
public interface Notificador {

    // Cada canal comprueba el destino a su manera y devuelve si se ha enviado
    boolean enviar(String destino, String mensaje);

    // Cada canal dice cómo se llama
    String canal();

    // Método default: tiene código y lo heredan todas las clases que implementan la interfaz
    default int enviarATodos(String[] destinos, String mensaje) {
        int correctos = 0;
        for (String d : destinos) {
            if (enviar(d, mensaje)) {
                correctos++;
            }
        }
        return correctos;
    }
}
