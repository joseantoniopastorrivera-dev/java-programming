//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Producto.java
//Producto de la tienda con código, nombre, precio sin IVA exacto y tipo de IVA.

//Carpeta a la que pertenece
package carrito_compra;

//Importamos BigDecimal
import java.math.BigDecimal;

//Nombre de la clase
public class Producto {

    // 1.Atributos
    private final String codigo;
    private final String nombre;
    private final BigDecimal precio; // Precio sin IVA
    private final Iva iva;

    // 2.Constructor
    public Producto(String codigo, String nombre, String precio, Iva iva) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = new BigDecimal(precio);
        // Comprobamos que el precio es positivo
        if (this.precio.signum() <= 0) { // signum devuelve -1, 0 o 1 según el signo
            throw new IllegalArgumentException("El precio debe ser positivo: " + precio);
        }
        this.iva = iva;
    }

    // 3.Getters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public BigDecimal getPrecio() { return precio; }
    public Iva getIva() { return iva; }
}
