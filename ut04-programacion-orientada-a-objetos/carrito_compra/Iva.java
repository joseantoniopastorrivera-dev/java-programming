//Autor: JAPR
//Fecha: 01/Dic/2026
//Enum Iva.java
//Tipos de IVA (general, reducido y superreducido) con su porcentaje exacto en BigDecimal.

//Carpeta a la que pertenece
package carrito_compra;

//Importamos BigDecimal
import java.math.BigDecimal;

//Nombre del enum
public enum Iva {

    // 1.Valores
    GENERAL("0.21"),
    REDUCIDO("0.10"),
    SUPERREDUCIDO("0.04");

    // 2.Atributos
    private final BigDecimal tipo;

    // 3.Constructor
    // Creamos el BigDecimal desde un String: new BigDecimal(0.21) arrastraría el error del double
    Iva(String tipo) {
        this.tipo = new BigDecimal(tipo);
    }

    // 4.Getters
    public BigDecimal getTipo() {
        return tipo;
    }
}
