//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase abstracta Vehiculo.java
//Padre de todos los vehículos: valida la matrícula, suma kilómetros y calcula el coste del alquiler.

//Carpeta a la que pertenece
package flota_ampliada;

//Nombre de la clase
public abstract class Vehiculo {

    // 1.Atributos
    private static final int DIAS_DESCUENTO = 7;
    private static final double DESCUENTO = 0.10;

    private final String matricula;
    private final String marca;
    private final String modelo;
    protected double km; // protected: CocheElectrico lo necesita al redefinir recorrer

    // 2.Constructor
    public Vehiculo(String matricula, String marca, String modelo) {
        // Normalizamos y comprobamos la matrícula
        String m = matricula.toUpperCase().replace(" ", "");
        if (!m.matches("\\d{4}[A-Z]{3}")) { // 4 cifras y 3 letras, como 1234ABC
            throw new IllegalArgumentException("Matrícula no válida: " + matricula);
        }
        this.matricula = m;
        this.marca = marca;
        this.modelo = modelo;
    }

    // 3.Getters
    public String getMatricula() { return matricula; }
    public double getKm() { return km; }

    // 4.Métodos
    // Sumamos kilómetros
    public void recorrer(double kilometros) {
        if (kilometros < 0) {
            throw new IllegalArgumentException("Los kilómetros no pueden ser negativos");
        }
        km += kilometros;
    }

    // Método abstracto: cada tipo de vehículo pone su precio
    public abstract double precioDia();

    // MÉTODO DEL COSTE DE ALQUILER
    // Método "plantilla": usa precioDia() sin saber qué hija lo implementa
    public double costeAlquiler(int dias) {
        if (dias <= 0) {
            throw new IllegalArgumentException("El alquiler es de 1 día como mínimo");
        }
        double coste = precioDia() * dias;
        return dias >= DIAS_DESCUENTO ? coste * (1 - DESCUENTO) : coste; // A partir de 7 días aplicamos el descuento
    }

    // 5.toString
    @Override
    public String toString() {
        // Juntamos marca y modelo en una sola columna de 18 caracteres para que todo quede alineado
        return String.format("%-15s %s %-18s %6.0f km  %6.2f €/día",
                getClass().getSimpleName(), matricula, marca + " " + modelo, km, precioDia());
    }
}
