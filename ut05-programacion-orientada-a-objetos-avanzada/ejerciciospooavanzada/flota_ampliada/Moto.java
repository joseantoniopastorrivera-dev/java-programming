//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Moto.java
//Moto de la flota: su precio por día depende de la cilindrada.

//Carpeta a la que pertenece
package flota_ampliada;

//Nombre de la clase
public final class Moto extends Vehiculo { // final: no tiene sentido heredar de Moto

    // 1.Atributos
    private final int cilindrada;

    // 2.Constructor
    public Moto(String matricula, String marca, String modelo, int cilindrada) {
        super(matricula, marca, modelo);
        if (cilindrada <= 0) {
            throw new IllegalArgumentException("La cilindrada tiene que ser mayor que 0");
        }
        this.cilindrada = cilindrada;
    }

    // 3.Métodos
    // Las de más de 500 cc cuestan 35 € y el resto 25 €
    @Override
    public double precioDia() {
        return cilindrada > 500 ? 35 : 25;
    }
}
