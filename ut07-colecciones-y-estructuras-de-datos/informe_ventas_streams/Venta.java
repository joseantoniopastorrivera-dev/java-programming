//Autor: JAPR
//Fecha: 29/Nov/2026
//Entidad Venta.java

package informe_ventas_streams;

public class Venta {
    private final String producto;
    private final String categoria;
    private final int unidades;
    private final double precio;
    private final int mes;

    public Venta(String producto, String categoria, int unidades, double precio, int mes) {
        if (mes < 1 || mes > 12) {
            throw new IllegalArgumentException("Mes no válido: " + mes);
        }
        this.producto = producto;
        this.categoria = categoria;
        this.unidades = unidades;
        this.precio = precio;
        this.mes = mes;
    }

    public String getProducto() { return producto; }
    public String getCategoria() { return categoria; }
    public int getMes() { return mes; }

    public double importe() {
        return unidades * precio;
    }
}
