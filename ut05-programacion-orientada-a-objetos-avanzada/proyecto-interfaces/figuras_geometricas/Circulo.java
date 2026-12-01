//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Circulo.java
//Círculo: calcula su área y su perímetro a partir del radio y se puede escalar.

//Carpeta a la que pertenece
package figuras_geometricas;

//Nombre de la clase
public class Circulo extends Figura {

    // 1.Atributos
    private double radio;

    // 2.Constructor
    public Circulo(double radio) {
        this.radio = positivo(radio, "El radio"); // Comprobamos que es positivo con el método del padre
    }

    // 3.Métodos
    // Calculamos el área
    @Override
    public double area() {
        return Math.PI * radio * radio; // Math.PI es la constante π con precisión de double
    }

    // Calculamos el perímetro
    @Override
    public double perimetro() {
        return 2 * Math.PI * radio;
    }

    // Escalamos multiplicando el radio
    @Override
    public void escalar(double factor) {
        radio *= positivo(factor, "El factor");
    }
}
