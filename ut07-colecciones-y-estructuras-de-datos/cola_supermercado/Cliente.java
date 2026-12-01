//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase Cliente.java
//Cliente del supermercado: cuándo llegó y cuántos artículos le quedan por pasar.

//Carpeta a la que pertenece
package cola_supermercado;

//Nombre de la clase
public class Cliente {

    // 1.Atributos
    private final int numero;
    private final int minutoLlegada;
    private int articulosPendientes; // Baja mientras se le atiende

    // 2.Constructor
    public Cliente(int numero, int minutoLlegada, int articulos) {
        this.numero = numero;
        this.minutoLlegada = minutoLlegada;
        this.articulosPendientes = articulos;
    }

    // 3.Getters
    public int getNumero() { return numero; }
    public int getMinutoLlegada() { return minutoLlegada; }

    // 4.Métodos
    // Pasamos un artículo por la caja. Devolvemos true si ya no le quedan
    public boolean pasarArticulo() {
        articulosPendientes--;
        return articulosPendientes <= 0;
    }

    // 5.toString
    @Override
    public String toString() {
        return "Cliente " + numero + " (llegó en el min " + minutoLlegada + ", quedan " + articulosPendientes + ")";
    }
}
