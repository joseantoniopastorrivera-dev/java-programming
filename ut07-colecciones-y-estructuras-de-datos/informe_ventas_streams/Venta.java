//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Venta.java
//Una venta: producto, categoría, unidades, precio y mes, y su importe.

//Carpeta a la que pertenece
package informe_ventas_streams;

//Nombre de la clase
public class Venta {

    // 1.Atributos
    private final String producto;
    private final String categoria;
    private final int unidades;
    private final double precio;
    private final int mes;

    // 2.Constructor
    public Venta(String producto, String categoria, int unidades, double precio, int mes) {
        // Comprobamos el mes
        if (mes < 1 || mes > 12) {
            throw new IllegalArgumentException("Mes no válido: " + mes);
        }
        this.producto = producto;
        this.categoria = categoria;
        this.unidades = unidades;
        this.precio = precio;
        this.mes = mes;
    }

    // 3.Getters
    public String getProducto() { return producto; }
    public String getCategoria() { return categoria; }
    public int getMes() { return mes; }

    // 4.Métodos
    // Calculamos el importe: unidades por precio
    public double importe() {
        return unidades * precio;
    }
}
