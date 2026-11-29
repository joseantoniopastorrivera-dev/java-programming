//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Coche.java

package flota_ampliada;

public class Coche extends Vehiculo { // No es final: CocheElectrico hereda de ella
    private final int plazas;

    public Coche(String matricula, String marca, String modelo, int plazas) {
        super(matricula, marca, modelo);
        if (plazas < 2 || plazas > 9) {
            throw new IllegalArgumentException("Un coche tiene entre 2 y 9 plazas");
        }
        this.plazas = plazas;
    }

    public int getPlazas() { return plazas; }

    // 40 € y 5 € más por cada plaza por encima de 5. Math.max evita restar si tiene menos de 5
    @Override
    public double precioDia() {
        return 40 + 5 * Math.max(0, plazas - 5);
    }
}
