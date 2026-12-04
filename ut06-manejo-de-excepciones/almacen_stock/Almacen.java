//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Almacen.java
//Almacén de cinco productos que no deja retirar más unidades de las que hay.

//Carpeta a la que pertenece
package almacen_stock;

//Nombre de la clase
public class Almacen {

    // 1.Atributos
    private final String[] nombres = {"Tornillos", "Tuercas", "Arandelas", "Clavos", "Tacos"};
    private final int[] unidades = {100, 50, 20, 0, 75};

    // 4.Métodos
    // MÉTODO DE RETIRAR
    public void retirar(int producto, int cantidad) {
        if (producto < 0 || producto >= nombres.length) {
            throw new IndexOutOfBoundsException("No existe el producto " + producto);
        }
        if (cantidad <= 0) {
            // Sin esto, retirar(p, -50) sumaría 50 unidades
            throw new IllegalArgumentException("La cantidad debe ser positiva: " + cantidad);
        }
        if (cantidad > unidades[producto]) {
            throw new StockInsuficienteException(nombres[producto], cantidad, unidades[producto]);
        }
        unidades[producto] -= cantidad;
    }

    public int getUnidades(int producto) {
        return unidades[producto];
    }

    public String getNombre(int producto) {
        return nombres[producto];
    }
}
