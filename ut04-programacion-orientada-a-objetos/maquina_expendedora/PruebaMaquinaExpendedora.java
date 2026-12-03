//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaMaquinaExpendedora.java
//Prueba la máquina: compra con cambio, saldo insuficiente, agotado, moneda falsa y cancelar.

//Carpeta a la que pertenece
package maquina_expendedora;

//Nombre de la clase
public class PruebaMaquinaExpendedora {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Creamos la máquina con tres productos
        System.out.println("---CREAMOS LA MÁQUINA---");
        Producto[] productos = {
            new Producto("Agua", 85, 3),
            new Producto("Refresco", 135, 1),
            new Producto("Zumo", 160, 2)
        };
        MaquinaExpendedora m = new MaquinaExpendedora(productos);
        System.out.println(m);

        // Probamos una compra con cambio
        System.out.println("\n--COMPRA CON CAMBIO--");
        m.introducirMoneda(200);
        String r = m.comprar(1);
        System.out.println(r);
        if (!r.endsWith("1x50c 1x10c 1x5c")) fallos++; // 200 - 135 = 65 = 50 + 10 + 5

        // Probamos un producto agotado
        System.out.println("\n--PRODUCTO AGOTADO--");
        m.introducirMoneda(200);
        r = m.comprar(1);
        System.out.println(r);
        if (!r.contains("agotado")) fallos++;

        // Recuperamos el saldo que no se ha gastado
        int devuelto = m.cancelar();
        System.out.println("Cancelamos y devuelve " + devuelto + "c");
        if (devuelto != 200) fallos++;

        // Probamos saldo insuficiente y moneda falsa
        System.out.println("\n--SALDO INSUFICIENTE Y MONEDA FALSA--");
        boolean aceptada = m.introducirMoneda(3);
        System.out.println("Moneda de 3 céntimos aceptada: " + aceptada);
        m.introducirMoneda(100);
        r = m.comprar(2);
        System.out.println(r + " (saldo " + m.getSaldo() + "c)");
        if (aceptada || !r.startsWith("Saldo insuficiente")) fallos++;

        // Completamos el saldo y compramos el zumo
        m.introducirMoneda(50);
        m.introducirMoneda(20);
        r = m.comprar(2);
        System.out.println(r); // 170c - 160c = 10c de cambio
        if (!r.endsWith("1x10c")) fallos++;
        System.out.println("Recaudado: " + m.getRecaudado() + "c");
        if (m.getRecaudado() != 135 + 160) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "\nTodas las pruebas correctas" : "\nFallos: " + fallos);
    }
}
