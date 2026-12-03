//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaAlmacen.java
//Procesa un pedido línea a línea; los errores no paran el pedido y el registro se cierra siempre.

//Carpeta a la que pertenece
package almacen_stock;

//Nombre de la clase
public class PruebaAlmacen {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos el pedido: {producto, unidades}
        Almacen almacen = new Almacen();
        int[][] pedido = {{0, 30}, {2, 25}, {3, 1}, {7, 5}, {1, 50}};
        Registro registro = new Registro();
        int faltanTotal = 0;

        // Procesamos el pedido; el registro se declara en el try y se cierra solo
        System.out.println("---PROCESAMOS EL PEDIDO---");
        try (Registro r = registro) {
            for (int[] linea : pedido) {
                try {
                    almacen.retirar(linea[0], linea[1]);
                    r.ok(linea[1] + " de " + almacen.getNombre(linea[0]));
                } catch (StockInsuficienteException e) {
                    r.error(e.getMessage());
                    faltanTotal += e.getFaltan();
                } catch (IndexOutOfBoundsException e) {
                    r.error(e.getMessage());
                }
            }
        }

        // Veredicto final: 2 líneas correctas, faltan 5 arandelas y 1 clavo, y el registro está cerrado
        boolean ok = registro.estaCerrado() && faltanTotal == 6 && almacen.getUnidades(0) == 70
                && almacen.getUnidades(1) == 0;
        System.out.println(ok ? "\nTodas las pruebas correctas" : "\nHay fallos");
    }
}
