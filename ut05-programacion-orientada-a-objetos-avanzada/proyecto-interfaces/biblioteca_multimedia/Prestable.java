//Autor: JAPR
//Fecha: 01/Dic/2026
//Interfaz Prestable.java

package biblioteca_multimedia;

// Capacidad que tienen algunos recursos y otros no: por eso es una interfaz y no parte de Recurso
public interface Prestable {
    int diasPrestamo();

    boolean isPrestado();

    void prestar();

    void devolver();
}
