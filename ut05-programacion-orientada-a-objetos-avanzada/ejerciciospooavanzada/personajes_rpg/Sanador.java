//Autor: JAPR
//Fecha: 03/Dic/2026
//Interfaz Sanador.java
//Capacidad de curar que solo tienen algunos personajes.

//Carpeta a la que pertenece
package personajes_rpg;

//Nombre de la interfaz
public interface Sanador {

    // Cura a un personaje sin pasar de la vida máxima
    void curar(Personaje p);
}
