//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase LineaCarrito.java

package carrito_compra;

import java.math.BigDecimal;

public class LineaCarrito {
    private final Producto producto;
    private int unidades;

    LineaCarrito(Producto producto, int unidades) {
        this.producto = producto;
        this.unidades = unidades;
    }

    public Producto getProducto() { return producto; }
    public int getUnidades() { return unidades; }

    void cambiarUnidades(int delta) {
        unidades += delta;
    }

    // BigDecimal no tiene operadores: se usan métodos (multiply, add…) que devuelven un objeto nuevo
    public BigDecimal subtotal() {
        return producto.getPrecio().multiply(BigDecimal.valueOf(unidades));
    }
}
