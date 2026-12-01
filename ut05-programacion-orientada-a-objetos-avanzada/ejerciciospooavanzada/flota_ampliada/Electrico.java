//Autor: JAPR
//Fecha: 29/Nov/2026
//Interfaz Electrico.java
//Lo que tiene que saber hacer cualquier vehículo eléctrico: decir su autonomía y cargarse.

//Carpeta a la que pertenece
package flota_ampliada;

//Nombre de la interfaz
public interface Electrico {

    // 1.Constantes
    // Los atributos de una interfaz son siempre public static final (constantes)
    double PRECIO_KWH = 0.18;

    // 2.Métodos
    int autonomiaKm(); // Kilómetros que puede recorrer con la batería actual

    void cargar();     // Deja la batería al 100 %
}
