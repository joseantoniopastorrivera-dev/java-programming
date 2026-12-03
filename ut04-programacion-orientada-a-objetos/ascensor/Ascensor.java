//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Ascensor.java
//Ascensor que guarda las llamadas en una cola hecha con un array y las atiende en orden de llegada.

//Carpeta a la que pertenece
package ascensor;

//Nombre de la clase
public class Ascensor {

    // 1.Atributos
    private static final int MAX_LLAMADAS = 10;
    private final int plantaMinima;
    private final int plantaMaxima;
    private int plantaActual;
    private final int[] cola = new int[MAX_LLAMADAS];
    private int pendientes;          // Cuántas llamadas hay guardadas en la cola
    private int plantasRecorridas;

    // 2.Constructor
    public Ascensor(int plantaMinima, int plantaMaxima) {
        if (plantaMinima > 0 || plantaMaxima < 0) {
            throw new IllegalArgumentException("La planta 0 tiene que existir");
        }
        this.plantaMinima = plantaMinima;
        this.plantaMaxima = plantaMaxima;
        this.plantaActual = 0;
    }

    // 3.Getters
    public int getPlantaActual() {
        return plantaActual;
    }

    public int getPlantasRecorridas() {
        return plantasRecorridas;
    }

    public int getPendientes() {
        return pendientes;
    }

    // 4.Métodos
    // MÉTODO PARA LLAMAR AL ASCENSOR
    public boolean llamar(int planta) {
        if (planta < plantaMinima || planta > plantaMaxima || pendientes == MAX_LLAMADAS) {
            return false; // Planta inexistente o cola llena
        }
        cola[pendientes] = planta; // La nueva llamada va al final de la cola
        pendientes++;
        return true;
    }

    // MÉTODO PARA ATENDER LA PRIMERA LLAMADA
    public int atenderSiguiente() {
        if (pendientes == 0) {
            return plantaActual;
        }
        int destino = cola[0];
        // Desplazamos el resto de llamadas una posición hacia delante
        for (int i = 1; i < pendientes; i++) {
            cola[i - 1] = cola[i];
        }
        pendientes--;
        plantasRecorridas += Math.abs(destino - plantaActual); // Distancia sin signo
        plantaActual = destino;
        return destino;
    }

    // MÉTODO PARA ATENDER TODAS LAS LLAMADAS
    public String atenderTodas() {
        StringBuilder recorrido = new StringBuilder(String.valueOf(plantaActual));
        while (pendientes > 0) {
            recorrido.append(" -> ").append(atenderSiguiente());
        }
        return recorrido.toString();
    }

    // 5.toString
    @Override
    public String toString() {
        return "Ascensor [planta " + plantaActual + " de " + plantaMinima + " a " + plantaMaxima
                + ", " + pendientes + " llamadas pendientes]";
    }
}
