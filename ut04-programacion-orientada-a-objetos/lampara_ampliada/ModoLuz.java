//Autor: JAPR
//Fecha: 28/Nov/2026
//Enum ModoLuz.java
//Modos de luz de la lámpara (normal, lectura y noche), cada uno con su intensidad.

//Carpeta a la que pertenece
package lampara_ampliada;

//Nombre del enum
// Un enum es una clase con un número fijo de objetos: no se pueden crear más con new
public enum ModoLuz {

    // 1.Valores
    NORMAL(100),  // Cada constante llama al constructor con su intensidad
    LECTURA(70),
    NOCHE(15);    // El punto y coma separa las constantes del resto del enum

    // 2.Atributos
    private final int intensidad; // Cada modo guarda su propio valor

    // 3.Constructor
    // El constructor de un enum es siempre privado
    ModoLuz(int intensidad) {
        this.intensidad = intensidad;
    }

    // 4.Getters
    public int getIntensidad() {
        return intensidad;
    }
}
