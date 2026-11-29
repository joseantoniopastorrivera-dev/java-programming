//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Circulo.java

package figuras_geometricas;

public class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = positivo(radio, "El radio");
    }

    @Override
    public double area() {
        return Math.PI * radio * radio; // Math.PI: la constante π con precisión de double
    }

    @Override
    public double perimetro() {
        return 2 * Math.PI * radio;
    }

    @Override
    public void escalar(double factor) {
        radio *= positivo(factor, "El factor");
    }
}
