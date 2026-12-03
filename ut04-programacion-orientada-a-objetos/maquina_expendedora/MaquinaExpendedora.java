//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase MaquinaExpendedora.java
//Máquina que acepta monedas, vende productos por hueco y devuelve el cambio con el menor número de monedas.

//Carpeta a la que pertenece
package maquina_expendedora;

//Nombre de la clase
public class MaquinaExpendedora {

    // 1.Atributos
    private static final int[] MONEDAS = {200, 100, 50, 20, 10, 5}; // De mayor a menor para el cambio
    private final Producto[] huecos;
    private int saldo;
    private int recaudado;

    // 2.Constructor
    public MaquinaExpendedora(Producto[] huecos) {
        this.huecos = huecos;
    }

    // 3.Getters
    public int getSaldo() {
        return saldo;
    }

    public int getRecaudado() {
        return recaudado;
    }

    // 4.Métodos
    // MÉTODO PARA METER MONEDAS
    public boolean introducirMoneda(int centimos) {
        for (int m : MONEDAS) {
            if (m == centimos) {
                saldo += centimos;
                return true;
            }
        }
        return false; // No es una moneda válida: la máquina la rechaza
    }

    // MÉTODO DE COMPRA
    public String comprar(int hueco) {
        if (hueco < 0 || hueco >= huecos.length) {
            return "El hueco " + hueco + " no existe";
        }
        Producto p = huecos[hueco];
        if (!p.hayStock()) {
            return p.getNombre() + " agotado";
        }
        if (saldo < p.getPrecio()) {
            return String.format("Saldo insuficiente: faltan %.2f €", (p.getPrecio() - saldo) / 100.0);
        }
        // Vendemos: quitamos la unidad, cobramos y devolvemos el resto
        p.retirarUnidad();
        recaudado += p.getPrecio();
        int vuelta = saldo - p.getPrecio();
        saldo = 0;
        return "Entregado " + p.getNombre() + ". Cambio: " + cambio(vuelta);
    }

    // MÉTODO DEL CAMBIO (algoritmo voraz: siempre la moneda más grande que quepa)
    public static String cambio(int centimos) {
        if (centimos == 0) {
            return "nada";
        }
        StringBuilder sb = new StringBuilder();
        for (int m : MONEDAS) {
            int cuantas = centimos / m;
            if (cuantas > 0) {
                sb.append(cuantas).append("x").append(m).append("c ");
                centimos %= m; // Lo que queda por devolver
            }
        }
        return sb.toString().trim();
    }

    // MÉTODO PARA CANCELAR
    public int cancelar() {
        int devuelto = saldo;
        saldo = 0;
        return devuelto;
    }

    // 5.toString
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("MÁQUINA\n");
        for (int i = 0; i < huecos.length; i++) {
            sb.append("  [").append(i).append("] ").append(huecos[i]).append('\n');
        }
        return sb.append(String.format("  Saldo: %.2f €", saldo / 100.0)).toString();
    }
}
