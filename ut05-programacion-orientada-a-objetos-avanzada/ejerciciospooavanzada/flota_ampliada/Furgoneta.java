//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Furgoneta.java
//Furgoneta de la flota: su precio por día depende de la carga, por tramos de 500 kg.

//Carpeta a la que pertenece
package flota_ampliada;

//Nombre de la clase
public final class Furgoneta extends Vehiculo {

    // 1.Atributos
    private final int cargaKg;

    // 2.Constructor
    public Furgoneta(String matricula, String marca, String modelo, int cargaKg) {
        super(matricula, marca, modelo);
        if (cargaKg < 0) {
            throw new IllegalArgumentException("La carga no puede ser negativa");
        }
        this.cargaKg = cargaKg;
    }

    // 3.Métodos
    // "Por cada 500 kg empezados": 1200 kg son 3 tramos. Redondeamos hacia arriba con enteros
    @Override
    public double precioDia() {
        int tramos = (cargaKg + 499) / 500; // Truco de la división entera: equivale a ceil(carga / 500)
        return 60 + 10 * tramos;
    }
}
