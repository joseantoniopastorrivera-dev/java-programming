//Autor: JAPR
//Fecha: 03/Dic/2026
//Excepción StockInsuficienteException.java
//No quedan unidades suficientes de un producto; no es comprobada (hereda de RuntimeException).

//Carpeta a la que pertenece
package almacen_stock;

//Nombre de la clase
public class StockInsuficienteException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    // 1.Atributos
    private final int pedido;
    private final int disponible;

    // Constructor con el mensaje
    public StockInsuficienteException(String producto, int pedido, int disponible) {
        super("Stock insuficiente de " + producto + ": pedidas " + pedido + ", hay " + disponible);
        this.pedido = pedido;
        this.disponible = disponible;
    }

    // 3.Getters
    public int getFaltan() {
        return pedido - disponible;
    }
}
