//Autor: JAPR
//Fecha: 30/Nov/2026
//Interfaz Nadador.java
//Lo que tiene que saber hacer un animal que nada: decir su profundidad máxima y nadar.

//Carpeta a la que pertenece
package zoo;

//Nombre de la interfaz
public interface Nadador {

    // Método abstracto
    int profundidadMaxima(); // Metros

    // Método default: implementación común que pueden redefinir las clases si quieren
    default String nadar() {
        return "bucea hasta " + profundidadMaxima() + " m";
    }
}
