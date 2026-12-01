//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Carrito.java

package carrito_compra;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Carrito {
    private static final BigDecimal DESCUENTO_CUPON = new BigDecimal("0.10");

    private final List<LineaCarrito> lineas = new ArrayList<>();
    private boolean cuponAplicado = false;

    private LineaCarrito buscar(String codigo) {
        for (LineaCarrito l : lineas) {
            if (l.getProducto().getCodigo().equals(codigo)) {
                return l;
            }
        }
        return null;
    }

    public void anadir(Producto p, int unidades) {
        if (unidades <= 0) {
            throw new IllegalArgumentException("Hay que añadir al menos una unidad");
        }
        LineaCarrito l = buscar(p.getCodigo());
        if (l == null) {
            lineas.add(new LineaCarrito(p, unidades));
        } else {
            l.cambiarUnidades(unidades); // Mismo producto: se suman unidades a su línea
        }
    }

    public void quitar(String codigo, int unidades) {
        LineaCarrito l = buscar(codigo);
        if (l == null || unidades <= 0 || unidades > l.getUnidades()) {
            throw new IllegalArgumentException("No se pueden quitar " + unidades + " unidades de " + codigo);
        }
        l.cambiarUnidades(-unidades);
        if (l.getUnidades() == 0) {
            lineas.remove(l);
        }
    }

    public void aplicarCupon(String cupon) {
        if (cuponAplicado) {
            throw new IllegalStateException("Solo se admite un cupón por carrito");
        }
        if (!"DAM10".equalsIgnoreCase(cupon)) { // Literal delante: no falla aunque cupon sea null
            throw new IllegalArgumentException("Cupón no válido: " + cupon);
        }
        cuponAplicado = true;
    }

    // Factor que se aplica a cada base: 0,90 con cupón, 1 sin él
    private BigDecimal factor() {
        return cuponAplicado ? BigDecimal.ONE.subtract(DESCUENTO_CUPON) : BigDecimal.ONE;
    }

    // setScale(2, HALF_UP): dos decimales, redondeando 0,005 hacia arriba (como en una tienda)
    public BigDecimal base() {
        BigDecimal suma = BigDecimal.ZERO;
        for (LineaCarrito l : lineas) {
            suma = suma.add(l.subtotal().multiply(factor())); // add devuelve uno nuevo: hay que reasignar
        }
        return suma.setScale(2, RoundingMode.HALF_UP);
    }

    // Cada línea paga su tipo de IVA sobre su base (con el descuento ya aplicado)
    public BigDecimal iva() {
        BigDecimal suma = BigDecimal.ZERO;
        for (LineaCarrito l : lineas) {
            suma = suma.add(l.subtotal().multiply(factor()).multiply(l.getProducto().getIva().getTipo()));
        }
        return suma.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal total() {
        return base().add(iva());
    }

    public int numeroLineas() {
        return lineas.size();
    }

    public String ticket() {
        StringBuilder sb = new StringBuilder();
        Iterator<LineaCarrito> it = lineas.iterator();
        while (it.hasNext()) {
            LineaCarrito l = it.next();
            sb.append(String.format("%-16s %3d x %7s = %8s (IVA %s)%n", l.getProducto().getNombre(), l.getUnidades(),
                    l.getProducto().getPrecio(), l.subtotal(), l.getProducto().getIva()));
        }
        if (cuponAplicado) {
            sb.append("Cupón DAM10: -10 % sobre la base\n");
        }
        sb.append(String.format("Base: %s €  IVA: %s €  TOTAL: %s €", base(), iva(), total()));
        return sb.toString();
    }
}
