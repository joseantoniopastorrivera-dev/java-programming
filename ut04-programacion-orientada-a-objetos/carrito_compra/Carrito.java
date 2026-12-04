//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Carrito.java
//Carrito de la compra que suma unidades del mismo producto, admite un cupón y calcula base, IVA y total exactos.

//Carpeta a la que pertenece
package carrito_compra;

//Importamos las clases que necesitamos
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

//Nombre de la clase
public class Carrito {

    // 1.Atributos
    private static final BigDecimal DESCUENTO_CUPON = new BigDecimal("0.10"); // Constante con el 10 % del cupón

    private final List<LineaCarrito> lineas = new ArrayList<>();
    private boolean cuponAplicado = false;

    // 2.Métodos
    // Método privado que busca la línea de un producto por su código
    private LineaCarrito buscar(String codigo) {
        for (LineaCarrito l : lineas) {
            if (l.getProducto().getCodigo().equals(codigo)) {
                return l;
            }
        }
        return null;
    }

    // MÉTODO PARA AÑADIR
    public void anadir(Producto p, int unidades) {
        // Comprobamos las unidades
        if (unidades <= 0) {
            throw new IllegalArgumentException("Hay que añadir al menos una unidad");
        }
        // Si el producto no está, creamos su línea; si está, le sumamos las unidades
        LineaCarrito l = buscar(p.getCodigo());
        if (l == null) {
            lineas.add(new LineaCarrito(p, unidades));
        } else {
            // Mismo código pero distinto precio o IVA: si sumáramos las unidades, se cobrarían al precio del primero
            Producto antes = l.getProducto();
            if (antes.getPrecio().compareTo(p.getPrecio()) != 0 || antes.getIva() != p.getIva()) { // compareTo: 9.99 y 9.990 son iguales
                throw new IllegalArgumentException("El código " + p.getCodigo() + " ya está en el carrito con otro precio o IVA");
            }
            l.cambiarUnidades(unidades); // Mismo producto: sumamos unidades a su línea
        }
    }

    // MÉTODO PARA QUITAR
    public void quitar(String codigo, int unidades) {
        // Comprobamos que el producto está y que hay unidades suficientes
        LineaCarrito l = buscar(codigo);
        if (l == null || unidades <= 0 || unidades > l.getUnidades()) {
            throw new IllegalArgumentException("No se pueden quitar " + unidades + " unidades de " + codigo);
        }
        l.cambiarUnidades(-unidades);
        // Si se queda a 0, quitamos la línea
        if (l.getUnidades() == 0) {
            lineas.remove(l);
        }
    }

    // MÉTODO DEL CUPÓN
    public void aplicarCupon(String cupon) {
        // Solo dejamos aplicar un cupón
        if (cuponAplicado) {
            throw new IllegalStateException("Solo se admite un cupón por carrito");
        }
        if (!"DAM10".equalsIgnoreCase(cupon)) { // Ponemos el literal delante para que no falle aunque cupon sea null
            throw new IllegalArgumentException("Cupón no válido: " + cupon);
        }
        cuponAplicado = true;
    }

    // Factor que aplicamos a cada base: 0,90 con cupón, 1 sin él
    private BigDecimal factor() {
        return cuponAplicado ? BigDecimal.ONE.subtract(DESCUENTO_CUPON) : BigDecimal.ONE;
    }

    // MÉTODO DE LA BASE
    // setScale(2, HALF_UP): dos decimales, redondeando 0,005 hacia arriba (como en una tienda)
    public BigDecimal base() {
        BigDecimal suma = BigDecimal.ZERO;
        for (LineaCarrito l : lineas) {
            suma = suma.add(l.subtotal().multiply(factor())); // add devuelve uno nuevo, por eso hay que reasignar
        }
        return suma.setScale(2, RoundingMode.HALF_UP);
    }

    // MÉTODO DEL IVA
    // Cada línea paga su tipo de IVA sobre su base (con el descuento ya aplicado)
    public BigDecimal iva() {
        BigDecimal suma = BigDecimal.ZERO;
        for (LineaCarrito l : lineas) {
            suma = suma.add(l.subtotal().multiply(factor()).multiply(l.getProducto().getIva().getTipo()));
        }
        return suma.setScale(2, RoundingMode.HALF_UP);
    }

    // Calculamos el total sumando base e IVA
    public BigDecimal total() {
        return base().add(iva());
    }

    // Devolvemos cuántas líneas tiene el carrito
    public int numeroLineas() {
        return lineas.size();
    }

    // MÉTODO DEL TICKET
    public String ticket() {
        StringBuilder sb = new StringBuilder();
        // Recorremos las líneas con un Iterator y escribimos cada una
        Iterator<LineaCarrito> it = lineas.iterator();
        while (it.hasNext()) {
            LineaCarrito l = it.next();
            sb.append(String.format("%-16s %3d x %7s = %8s (IVA %s)%n", l.getProducto().getNombre(), l.getUnidades(),
                    l.getProducto().getPrecio(), l.subtotal(), l.getProducto().getIva()));
        }
        // Añadimos el cupón si lo hay y los totales
        if (cuponAplicado) {
            sb.append("Cupón DAM10: -10 % sobre la base\n");
        }
        sb.append(String.format("Base: %s €  IVA: %s €  TOTAL: %s €", base(), iva(), total()));
        return sb.toString();
    }
}
