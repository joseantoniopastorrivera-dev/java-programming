//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Combate.java
//Enfrenta a dos equipos por turnos hasta que uno se queda sin personajes vivos.

//Carpeta a la que pertenece
package personajes_rpg;

//Nombre de la clase
public class Combate {

    // MÉTODO QUE BUSCA EL PRIMER PERSONAJE VIVO DE UN EQUIPO
    static Personaje primeroVivo(Personaje[] equipo) {
        for (Personaje p : equipo) {
            if (p.estaVivo()) {
                return p;
            }
        }
        return null; // null: no queda nadie
    }

    // MÉTODO QUE BUSCA AL COMPAÑERO VIVO CON MENOS VIDA
    static Personaje masHerido(Personaje[] equipo) {
        Personaje peor = null;
        for (Personaje p : equipo) {
            if (p.estaVivo() && (peor == null || p.getVida() < peor.getVida())) {
                peor = p;
            }
        }
        return peor;
    }

    // MÉTODO DE UN TURNO DE UN EQUIPO
    static void turno(Personaje[] atacantes, Personaje[] defensores) {
        for (Personaje a : atacantes) {
            Personaje objetivo = primeroVivo(defensores);
            if (!a.estaVivo() || objetivo == null) {
                continue;
            }
            Personaje herido = masHerido(atacantes);
            // instanceof comprueba si el objeto es también un Sanador
            if (a instanceof Sanador && herido != null && herido.getVida() < 50) {
                ((Sanador) a).curar(herido); // Convertimos (casting) para poder llamar a curar
                System.out.println("  " + a.getNombre() + " cura a " + herido);
            } else {
                int danio = a.atacar();
                objetivo.recibirDanio(danio);
                System.out.println("  " + a.getNombre() + " golpea a " + objetivo.getNombre() + " por " + danio
                        + " -> " + objetivo);
            }
        }
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Creamos los dos equipos
        Personaje[] heroes = {new Guerrero("Aria"), new Mago("Merlín"), new Clerigo("Fray Tuck")};
        Personaje[] orcos = {new Guerrero("Grom"), new Guerrero("Thrall"), new Guerrero("Durotan")};

        // Combatimos por rondas
        System.out.println("---COMIENZA EL COMBATE---");
        int ronda = 0;
        while (primeroVivo(heroes) != null && primeroVivo(orcos) != null && ronda < 50) {
            ronda++;
            System.out.println("Ronda " + ronda + ":");
            turno(heroes, orcos);
            turno(orcos, heroes);
        }
        String ganador = primeroVivo(heroes) != null ? "los héroes" : "los orcos";
        System.out.println("\nGanan " + ganador + " en " + ronda + " rondas");

        // Veredicto final: el combate termina y la vida nunca es negativa
        boolean ok = ronda < 50;
        for (Personaje p : heroes) ok &= p.getVida() >= 0 && p.getVida() <= Personaje.VIDA_MAXIMA;
        for (Personaje p : orcos) ok &= p.getVida() >= 0;
        System.out.println(ok ? "Todas las pruebas correctas" : "Hay fallos");
    }
}
