//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase CrucePeatonal.java
//Cruce con un semáforo de coches; el de peatones se deduce de él para que nunca estén los dos en verde.

//Carpeta a la que pertenece
package semaforo;

//Nombre de la clase
public class CrucePeatonal {

    // 1.Atributos
    private final Semaforo coches = new Semaforo("Coches"); // Composición: el cruce tiene un semáforo

    // 2.Métodos
    // El semáforo de peatones no lo guardamos: lo deducimos del de coches, así nunca pueden quedar
    // los dos en verde a la vez por un error de sincronización
    public boolean peatonesPuedenCruzar() {
        return coches.getEstado() == EstadoSemaforo.ROJO;
    }

    // Avanzamos el tiempo
    public void avanzar(int segundos) {
        coches.avanzar(segundos);
    }

    // Pulsamos el botón de los peatones
    public void pulsarBoton() {
        coches.pulsarBotonPeaton();
    }

    // 3.Getters
    public Semaforo getSemaforoCoches() {
        return coches;
    }

    // 4.toString
    @Override
    public String toString() {
        return coches + " | Peatones: " + (peatonesPuedenCruzar() ? "VERDE" : "ROJO");
    }
}
