//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase Envio.java
//Clase abstracta de un envío de paquetería: valida el peso, numera los envíos y obliga a las hijas a calcular el coste.

//Carpeta a la que pertenece
package envios;

//Nombre de la clase
public abstract class Envio implements Comparable<Envio> {

    // 1.Atributos
    public static final double PESO_MAXIMO = 30; // kg
    private static int contador = 0;
    protected final String codigo; // protected: las hijas lo pueden leer directamente
    protected final double peso;
    protected final String destino;

    // 2.Constructor (una clase abstracta no se instancia, pero su constructor lo llaman las hijas con super)
    public Envio(double peso, String destino) {
        // Escrito en positivo y negado: así un peso NaN (que no es mayor ni menor que nada) también se rechaza
        if (!(peso > 0 && peso <= PESO_MAXIMO)) {
            throw new IllegalArgumentException("Peso no válido: " + peso + " kg");
        }
        if (destino == null || destino.trim().isEmpty()) {
            throw new IllegalArgumentException("Falta el destino");
        }
        contador++;
        this.codigo = String.format("ENV-%04d", contador); // ENV-0001, ENV-0002...
        this.peso = peso;
        this.destino = destino;
    }

    // 3.Métodos
    // Cada tipo de envío cobra a su manera: el método no tiene cuerpo aquí
    public abstract double coste();

    // Tipo de envío para la etiqueta (lo da cada hija)
    public abstract String tipo();

    // final: ninguna hija puede cambiar el formato de la etiqueta
    public final String etiqueta() {
        return String.format("%s [%s] %.1f kg -> %s: %.2f €", codigo, tipo(), peso, destino, coste());
    }

    // Comparable: los envíos se ordenan por coste, de más barato a más caro
    @Override
    public int compareTo(Envio otro) {
        return Double.compare(coste(), otro.coste());
    }

    // 4.Getters
    public String getCodigo() {
        return codigo;
    }

    // 5.toString
    @Override
    public String toString() {
        return etiqueta();
    }
}
