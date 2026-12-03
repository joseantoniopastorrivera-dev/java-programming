//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Guerrero.java
//Personaje que siempre golpea con la misma fuerza.

//Carpeta a la que pertenece
package personajes_rpg;

//Nombre de la clase
public class Guerrero extends Personaje {

    // 2.Constructor
    public Guerrero(String nombre) {
        super(nombre); // Llamamos al constructor de Personaje
    }

    // 4.Métodos
    @Override
    public int atacar() {
        return 15;
    }
}
