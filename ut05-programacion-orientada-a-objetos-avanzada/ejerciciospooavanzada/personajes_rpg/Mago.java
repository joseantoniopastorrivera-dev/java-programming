//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Mago.java
//Personaje que lanza hechizos fuertes mientras le quede maná.

//Carpeta a la que pertenece
package personajes_rpg;

//Nombre de la clase
public class Mago extends Personaje {

    // 1.Atributos
    private int mana = 30;

    // 2.Constructor
    public Mago(String nombre) {
        super(nombre);
    }

    // 4.Métodos
    @Override
    public int atacar() {
        if (mana >= 10) {
            mana -= 10;
            return 25; // Hechizo
        }
        return 5;      // Sin maná, golpe con el bastón
    }

    public int getMana() {
        return mana;
    }
}
