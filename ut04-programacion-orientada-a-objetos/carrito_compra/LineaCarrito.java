//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase LineaCarrito.java
//Línea del carrito: un producto con sus unidades y su subtotal.

//Carpeta a la que pertenece
package carrito_compra;

//Importamos BigDecimal
import java.math.BigDecimal;

//Nombre de la clase
public class LineaCarrito {

    // 1.Atributos
    private final Producto producto;
    private int unidades;

    // 2.Constructor (sin public: solo lo usa el Carrito, que está en el mismo paquete)
    LineaCarrito(Producto producto, int unidades) {
        this.producto = producto;
        this.unidades = unidades;
    }

    // 3.Getters
    public Producto getProducto() { return producto; }
    public int getUnidades() { return unidades; }

    // 4.Métodos
    // Sumamos o restamos unidades (delta puede ser negativo)
    void cambiarUnidades(int delta) {
        unidades += delta;
    }

    // Calculamos el subtotal. BigDecimal no tiene operadores: usamos métodos (multiply, add…) que devuelven un objeto nuevo
    public BigDecimal subtotal() {
        return producto.getPrecio().multiply(BigDecimal.valueOf(unidades));
    }
}
