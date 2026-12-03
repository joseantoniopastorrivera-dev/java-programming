//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Personaje.java
//Clase abstracta: tiene nombre y vida, pero cada tipo de personaje decide cómo ataca.

//Carpeta a la que pertenece
package personajes_rpg;

//Nombre de la clase
public abstract class Personaje {

    // 1.Atributos
    public static final int VIDA_MAXIMA = 100;
    private final String nombre;
    protected int vida; // protected: las subclases (el clérigo al curar) pueden tocarla

    // 2.Constructor
    protected Personaje(String nombre) {
        this.nombre = nombre;
        this.vida = VIDA_MAXIMA;
    }

    // 3.Getters
    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    // 4.Métodos
    // Método abstracto: no tiene cuerpo, cada subclase está obligada a escribirlo
    public abstract int atacar();

    public void recibirDanio(int danio) {
        vida = Math.max(0, vida - danio);
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    // 5.toString
    @Override
    public String toString() {
        // getClass().getSimpleName() da el nombre de la clase real (Guerrero, Mago...)
        return nombre + " (" + getClass().getSimpleName() + ", " + vida + " PV)";
    }
}
