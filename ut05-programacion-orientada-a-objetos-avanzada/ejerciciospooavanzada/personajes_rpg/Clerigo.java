//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Clerigo.java
//Personaje que ataca poco pero puede curar a sus compañeros.

//Carpeta a la que pertenece
package personajes_rpg;

//Nombre de la clase
public class Clerigo extends Personaje implements Sanador {

    // 2.Constructor
    public Clerigo(String nombre) {
        super(nombre);
    }

    // 4.Métodos
    @Override
    public int atacar() {
        return 8;
    }

    // MÉTODO DE CURAR (viene de la interfaz Sanador)
    @Override
    public void curar(Personaje p) {
        if (p.estaVivo()) {
            p.vida = Math.min(VIDA_MAXIMA, p.vida + 20); // Podemos tocar vida porque es protected
        }
    }
}
