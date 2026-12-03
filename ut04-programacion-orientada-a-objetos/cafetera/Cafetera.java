//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Cafetera.java
//Cafetera con capacidad máxima que se llena, se vacía y sirve tazas sin pasarse de sus límites.

//Carpeta a la que pertenece
package cafetera;

//Nombre de la clase
public class Cafetera {

    // 1.Atributos
    private final int capacidadMaxima; // final: una vez fabricada, la capacidad no cambia
    private int cantidadActual;

    // 2.Constructores
    public Cafetera() {
        this(1000, 0); // Llamamos al constructor completo para no repetir código
    }

    public Cafetera(int capacidadMaxima) {
        this(capacidadMaxima, capacidadMaxima);
    }

    public Cafetera(int capacidadMaxima, int cantidadActual) {
        if (capacidadMaxima <= 0 || cantidadActual < 0) {
            throw new IllegalArgumentException("Capacidad o cantidad no válidas");
        }
        this.capacidadMaxima = capacidadMaxima;
        this.cantidadActual = Math.min(cantidadActual, capacidadMaxima); // Si no cabe, se queda llena
    }

    // 3.Getters
    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public int getCantidadActual() {
        return cantidadActual;
    }

    // 4.Métodos
    public void llenar() {
        cantidadActual = capacidadMaxima;
    }

    public void vaciar() {
        cantidadActual = 0;
    }

    // MÉTODO PARA AÑADIR CAFÉ: devuelve los ml que se derraman
    public int agregarCafe(int ml) {
        comprobarPositivo(ml);
        int cabe = capacidadMaxima - cantidadActual;
        int entra = Math.min(ml, cabe);
        cantidadActual += entra;
        return ml - entra; // Lo que no ha entrado se derrama
    }

    // MÉTODO PARA SERVIR: devuelve los ml servidos de verdad
    public int servirTaza(int ml) {
        comprobarPositivo(ml);
        int servido = Math.min(ml, cantidadActual); // No podemos servir más de lo que hay
        cantidadActual -= servido;
        return servido;
    }

    // Método privado de apoyo: solo lo usa la propia clase
    private void comprobarPositivo(int ml) {
        if (ml < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa: " + ml);
        }
    }

    // 5.toString
    @Override
    public String toString() {
        return "Cafetera [" + cantidadActual + "/" + capacidadMaxima + " ml]";
    }
}
