//Autor: JAPR
//Fecha: 01/Dic/2026
//Entidad Socio.java

package gimnasio;

public class Socio {
    private static final int EDAD_JOVEN = 26;
    private static final double DESCUENTO_JOVEN = 0.20;
    private static int siguiente = 1; // Contador compartido para numerar a los socios

    private final int numero;
    private final String nombre;
    private final int edad;
    private final TipoCuota cuota;
    private boolean alCorriente = true;

    Socio(String nombre, int edad, TipoCuota cuota) {
        this.numero = siguiente++;
        this.nombre = nombre;
        this.edad = edad;
        this.cuota = cuota;
    }

    public int getNumero() { return numero; }
    public String getNombre() { return nombre; }
    public TipoCuota getCuota() { return cuota; }
    public boolean isAlCorriente() { return alCorriente; }

    public void setAlCorriente(boolean alCorriente) {
        this.alCorriente = alCorriente;
    }

    public double cuotaMensual() {
        double precio = cuota.getPrecio();
        return edad < EDAD_JOVEN ? precio * (1 - DESCUENTO_JOVEN) : precio;
    }

    @Override
    public String toString() {
        return "#" + numero + " " + nombre;
    }
}
