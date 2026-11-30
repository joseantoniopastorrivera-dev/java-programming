//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase CrucePeatonal.java

package semaforo;

public class CrucePeatonal {
    private final Semaforo coches = new Semaforo("Coches"); // Composición: el cruce tiene un semáforo

    // El semáforo de peatones no se guarda: se deduce del de coches, así nunca pueden quedar
    // los dos en verde a la vez por un error de sincronización
    public boolean peatonesPuedenCruzar() {
        return coches.getEstado() == EstadoSemaforo.ROJO;
    }

    public void avanzar(int segundos) {
        coches.avanzar(segundos);
    }

    public void pulsarBoton() {
        coches.pulsarBotonPeaton();
    }

    public Semaforo getSemaforoCoches() {
        return coches;
    }

    @Override
    public String toString() {
        return coches + " | Peatones: " + (peatonesPuedenCruzar() ? "VERDE" : "ROJO");
    }
}
