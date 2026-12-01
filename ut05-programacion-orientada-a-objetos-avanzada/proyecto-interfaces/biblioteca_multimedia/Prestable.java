//Autor: JAPR
//Fecha: 01/Dic/2026
//Interfaz Prestable.java
//Lo que tiene que saber hacer un recurso que se presta: días de préstamo, si está prestado, prestar y devolver.

//Carpeta a la que pertenece
package biblioteca_multimedia;

//Nombre de la interfaz
// Es una capacidad que tienen algunos recursos y otros no: por eso es una interfaz y no parte de Recurso
public interface Prestable {

    // Métodos que tendrá que implementar cada clase
    int diasPrestamo();

    boolean isPrestado();

    void prestar();

    void devolver();
}
