//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Furgoneta.java

package flota_ampliada;

public final class Furgoneta extends Vehiculo {
    private final int cargaKg;

    public Furgoneta(String matricula, String marca, String modelo, int cargaKg) {
        super(matricula, marca, modelo);
        this.cargaKg = cargaKg;
    }

    // "Por cada 500 kg empezados": 1200 kg son 3 tramos. Redondeo hacia arriba con enteros
    @Override
    public double precioDia() {
        int tramos = (cargaKg + 499) / 500; // Truco de la división entera: equivale a ceil(carga / 500)
        return 60 + 10 * tramos;
    }
}
