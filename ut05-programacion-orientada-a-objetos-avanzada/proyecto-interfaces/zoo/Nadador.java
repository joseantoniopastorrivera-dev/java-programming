//Autor: JAPR
//Fecha: 30/Nov/2026
//Interfaz Nadador.java

package zoo;

public interface Nadador {
    int profundidadMaxima(); // Metros

    default String nadar() {
        return "bucea hasta " + profundidadMaxima() + " m";
    }
}
