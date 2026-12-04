//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase CocheElectrico.java
//Coche eléctrico: hereda de Coche, implementa Electrico, tiene un 20 % de descuento y gasta batería al recorrer.

//Carpeta a la que pertenece
package flota_ampliada;

//Nombre de la clase
public final class CocheElectrico extends Coche implements Electrico {

    // 1.Atributos
    private final int autonomiaMaxima; // Km con la batería llena
    private double bateria = 1.0;      // De 0 a 1 (1 = 100 %)

    // 2.Constructor
    public CocheElectrico(String matricula, String marca, String modelo, int plazas, int autonomiaMaxima) {
        super(matricula, marca, modelo, plazas);
        if (autonomiaMaxima <= 0) { // Con 0, recorrer dividiría entre 0 y la batería quedaría en NaN
            throw new IllegalArgumentException("La autonomía tiene que ser mayor que 0 km");
        }
        this.autonomiaMaxima = autonomiaMaxima;
    }

    // 3.Métodos
    // Reutilizamos el precio de Coche y le aplicamos el 20 % de descuento
    @Override
    public double precioDia() {
        return super.precioDia() * 0.8;
    }

    // Calculamos los kilómetros que le quedan
    @Override
    public int autonomiaKm() {
        return (int) (autonomiaMaxima * bateria); // Hacemos el cast a int para descartar los decimales
    }

    // Cargamos la batería al 100 %
    @Override
    public void cargar() {
        bateria = 1.0;
    }

    // MÉTODO PARA RECORRER
    // Además de sumar kilómetros, gasta batería
    @Override
    public void recorrer(double kilometros) {
        // Comprobamos que le llega la batería
        if (kilometros > autonomiaKm()) {
            throw new IllegalStateException(String.format(
                    "%s no llega: pide %.0f km y le quedan %d", getMatricula(), kilometros, autonomiaKm()));
        }
        super.recorrer(kilometros);              // Usamos la validación y la suma de km del padre
        bateria -= kilometros / autonomiaMaxima; // Restamos la proporción de batería gastada
    }

    // 4.toString
    @Override
    public String toString() {
        return super.toString() + String.format("  batería %3.0f %%", bateria * 100);
    }
}
