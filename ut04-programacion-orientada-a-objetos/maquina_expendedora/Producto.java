//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase apoyo Producto.java
//Producto de la máquina expendedora con su precio en céntimos y las unidades que quedan.

//Carpeta a la que pertenece
package maquina_expendedora;

//Nombre de la clase
public class Producto {

    // 1.Atributos
    private final String nombre;
    private final int precio; // En céntimos, para no tener errores de redondeo con los double
    private int unidades;

    // 2.Constructor
    public Producto(String nombre, int precio, int unidades) {
        // La moneda más pequeña es de 5 céntimos: con otro precio no se podría dar el cambio exacto
        if (precio <= 0 || precio % 5 != 0) {
            throw new IllegalArgumentException("El precio debe ser positivo y múltiplo de 5 céntimos: " + precio);
        }
        this.nombre = nombre;
        this.precio = precio;
        this.unidades = unidades;
    }

    // 3.Getters
    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public int getUnidades() {
        return unidades;
    }

    // 4.Métodos
    public boolean hayStock() {
        return unidades > 0;
    }

    public void retirarUnidad() {
        if (unidades == 0) {
            throw new IllegalStateException("No quedan unidades de " + nombre);
        }
        unidades--;
    }

    // 5.toString
    @Override
    public String toString() {
        return String.format("%s (%.2f €, %d uds)", nombre, precio / 100.0, unidades);
    }
}
