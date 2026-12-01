//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Socio.java
//Socio del gimnasio con número automático, cuota y descuento para menores de 26 años.

//Carpeta a la que pertenece
package gimnasio;

//Nombre de la clase
public class Socio {

    // 1.Atributos
    private static final int EDAD_JOVEN = 26;
    private static final double DESCUENTO_JOVEN = 0.20;
    private static int siguiente = 1; // Contador compartido para numerar a los socios

    private final int numero;
    private final String nombre;
    private final int edad;
    private final TipoCuota cuota;
    private boolean alCorriente = true;

    // 2.Constructor (sin public: solo lo crea el Gimnasio al dar de alta)
    Socio(String nombre, int edad, TipoCuota cuota) {
        this.numero = siguiente++; // Le damos el número y sumamos 1 para el siguiente
        this.nombre = nombre;
        this.edad = edad;
        this.cuota = cuota;
    }

    // 3.Getters y Setters
    public int getNumero() { return numero; }
    public String getNombre() { return nombre; }
    public TipoCuota getCuota() { return cuota; }
    public boolean isAlCorriente() { return alCorriente; }

    public void setAlCorriente(boolean alCorriente) {
        this.alCorriente = alCorriente;
    }

    // 4.Métodos
    // Calculamos lo que paga al mes, con descuento si es joven
    public double cuotaMensual() {
        double precio = cuota.getPrecio();
        return edad < EDAD_JOVEN ? precio * (1 - DESCUENTO_JOVEN) : precio;
    }

    // 5.toString
    @Override
    public String toString() {
        return "#" + numero + " " + nombre;
    }
}
