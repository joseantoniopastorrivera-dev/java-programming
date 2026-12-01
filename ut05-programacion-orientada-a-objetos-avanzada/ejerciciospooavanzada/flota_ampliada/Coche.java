//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Coche.java
//Coche de la flota: hereda de Vehiculo y su precio por día depende de las plazas.

//Carpeta a la que pertenece
package flota_ampliada;

//Nombre de la clase
public class Coche extends Vehiculo { // No es final porque CocheElectrico hereda de ella

    // 1.Atributos
    private final int plazas;

    // 2.Constructor
    public Coche(String matricula, String marca, String modelo, int plazas) {
        super(matricula, marca, modelo); // Llamamos al constructor del padre
        // Comprobamos las plazas
        if (plazas < 2 || plazas > 9) {
            throw new IllegalArgumentException("Un coche tiene entre 2 y 9 plazas");
        }
        this.plazas = plazas;
    }

    // 3.Getters
    public int getPlazas() { return plazas; }

    // 4.Métodos
    // 40 € y 5 € más por cada plaza por encima de 5. Math.max evita restar si tiene menos de 5
    @Override
    public double precioDia() {
        return 40 + 5 * Math.max(0, plazas - 5);
    }
}
