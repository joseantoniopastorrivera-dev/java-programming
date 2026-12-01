//Autor: JAPR
//Fecha: 30/Nov/2026
//Interfaz Volador.java
//Lo que tiene que saber hacer un animal que vuela: decir su altitud máxima y volar.

//Carpeta a la que pertenece
package zoo;

//Nombre de la interfaz
public interface Volador {

    // Método abstracto
    int altitudMaxima(); // Metros

    // Método default: implementación común que pueden redefinir las clases si quieren
    default String volar() {
        return "vuela hasta " + altitudMaxima() + " m";
    }
}
