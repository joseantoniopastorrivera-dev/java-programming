//Autor: JAPR
//Fecha: 30/Nov/2026
//Interfaz Volador.java

package zoo;

public interface Volador {
    int altitudMaxima(); // Metros

    // default: implementación común que pueden redefinir las clases si quieren
    default String volar() {
        return "vuela hasta " + altitudMaxima() + " m";
    }
}
