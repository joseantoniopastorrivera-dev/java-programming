//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase abstracta Vehiculo.java

package flota_ampliada;

public abstract class Vehiculo {
    private static final int DIAS_DESCUENTO = 7;
    private static final double DESCUENTO = 0.10;

    private final String matricula;
    private final String marca;
    private final String modelo;
    protected double km; // protected: CocheElectrico lo necesita al redefinir recorrer

    public Vehiculo(String matricula, String marca, String modelo) {
        String m = matricula.toUpperCase().replace(" ", "");
        if (!m.matches("\\d{4}[A-Z]{3}")) { // 4 cifras y 3 letras, como 1234ABC
            throw new IllegalArgumentException("Matrícula no válida: " + matricula);
        }
        this.matricula = m;
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getMatricula() { return matricula; }
    public double getKm() { return km; }

    public void recorrer(double kilometros) {
        if (kilometros < 0) {
            throw new IllegalArgumentException("Los kilómetros no pueden ser negativos");
        }
        km += kilometros;
    }

    // Cada tipo de vehículo pone su precio
    public abstract double precioDia();

    // Método "plantilla": usa precioDia() sin saber qué hija lo implementa
    public double costeAlquiler(int dias) {
        if (dias <= 0) {
            throw new IllegalArgumentException("El alquiler es de 1 día como mínimo");
        }
        double coste = precioDia() * dias;
        return dias >= DIAS_DESCUENTO ? coste * (1 - DESCUENTO) : coste;
    }

    @Override
    public String toString() {
        // Marca y modelo juntos en una sola columna de 18 caracteres para que todo quede alineado
        return String.format("%-15s %s %-18s %6.0f km  %6.2f €/día",
                getClass().getSimpleName(), matricula, marca + " " + modelo, km, precioDia());
    }
}
