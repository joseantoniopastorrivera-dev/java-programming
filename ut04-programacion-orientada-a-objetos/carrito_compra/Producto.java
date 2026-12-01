//Autor: JAPR
//Fecha: 01/Dic/2026
//Entidad Producto.java

package carrito_compra;

import java.math.BigDecimal;

public class Producto {
    private final String codigo;
    private final String nombre;
    private final BigDecimal precio; // Sin IVA
    private final Iva iva;

    public Producto(String codigo, String nombre, String precio, Iva iva) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = new BigDecimal(precio);
        if (this.precio.signum() <= 0) { // signum: -1, 0 o 1 según el signo
            throw new IllegalArgumentException("El precio debe ser positivo: " + precio);
        }
        this.iva = iva;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public BigDecimal getPrecio() { return precio; }
    public Iva getIva() { return iva; }
}
