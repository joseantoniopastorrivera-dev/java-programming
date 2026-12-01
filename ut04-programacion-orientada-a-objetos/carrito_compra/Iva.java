//Autor: JAPR
//Fecha: 01/Dic/2026
//Enumerado Iva.java

package carrito_compra;

import java.math.BigDecimal;

public enum Iva {
    GENERAL("0.21"),
    REDUCIDO("0.10"),
    SUPERREDUCIDO("0.04");

    private final BigDecimal tipo;

    // BigDecimal se crea desde un String: new BigDecimal(0.21) arrastraría el error del double
    Iva(String tipo) {
        this.tipo = new BigDecimal(tipo);
    }

    public BigDecimal getTipo() {
        return tipo;
    }
}
