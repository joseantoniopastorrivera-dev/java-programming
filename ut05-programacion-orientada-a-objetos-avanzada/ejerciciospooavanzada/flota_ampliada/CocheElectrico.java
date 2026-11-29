//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase CocheElectrico.java: hereda de Coche e implementa Electrico

package flota_ampliada;

public final class CocheElectrico extends Coche implements Electrico {
    private final int autonomiaMaxima; // Km con la batería llena
    private double bateria = 1.0;      // De 0 a 1 (1 = 100 %)

    public CocheElectrico(String matricula, String marca, String modelo, int plazas, int autonomiaMaxima) {
        super(matricula, marca, modelo, plazas);
        this.autonomiaMaxima = autonomiaMaxima;
    }

    // Reutiliza el precio de Coche y le aplica el 20 % de descuento
    @Override
    public double precioDia() {
        return super.precioDia() * 0.8;
    }

    @Override
    public int autonomiaKm() {
        return (int) (autonomiaMaxima * bateria); // Cast a int: se descartan los decimales
    }

    @Override
    public void cargar() {
        bateria = 1.0;
    }

    // Además de sumar kilómetros, gasta batería
    @Override
    public void recorrer(double kilometros) {
        if (kilometros > autonomiaKm()) {
            throw new IllegalStateException(String.format(
                    "%s no llega: pide %.0f km y le quedan %d", getMatricula(), kilometros, autonomiaKm()));
        }
        super.recorrer(kilometros);              // Validación y suma de km del padre
        bateria -= kilometros / autonomiaMaxima; // Proporción de batería gastada
    }

    @Override
    public String toString() {
        return super.toString() + String.format("  batería %3.0f %%", bateria * 100);
    }
}
