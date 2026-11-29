//Autor: JAPR
//Fecha: 29/Nov/2026
//Interfaz Electrico.java

package flota_ampliada;

public interface Electrico {
    // Los atributos de una interfaz son siempre public static final (constantes)
    double PRECIO_KWH = 0.18;

    int autonomiaKm(); // Kilómetros que puede recorrer con la batería actual

    void cargar();     // Deja la batería al 100 %
}
