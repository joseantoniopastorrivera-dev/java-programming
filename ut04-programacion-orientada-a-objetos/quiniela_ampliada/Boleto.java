//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase Boleto.java
//Boleto de quiniela con 14 partidos: cuenta las apuestas, calcula el precio, los aciertos y la categoría del premio.

//Carpeta a la que pertenece
package quiniela_ampliada;

//Nombre de la clase
public class Boleto {

    // 1.Atributos
    public static final int PARTIDOS = 14;
    private static final double PRECIO_APUESTA = 0.75;

    private final Pronostico[] pronosticos = new Pronostico[PARTIDOS]; // Array de tamaño fijo, como el original
    private int rellenos = 0; // Cuántos huecos hemos ocupado

    // 2.Métodos
    // Añadimos un pronóstico al boleto
    public void anadir(Pronostico p) {
        if (rellenos == PARTIDOS) {
            // IllegalStateException: el objeto no está en un estado que permita la operación
            throw new IllegalStateException("El boleto ya tiene " + PARTIDOS + " partidos");
        }
        pronosticos[rellenos++] = p; // Usamos rellenos como índice y después lo incrementamos
    }

    // Método privado que comprueba que están los 14 partidos
    private void comprobarCompleto() {
        if (rellenos < PARTIDOS) {
            throw new IllegalStateException("Faltan " + (PARTIDOS - rellenos) + " partidos");
        }
    }

    // MÉTODO DEL NÚMERO DE APUESTAS
    // 2^dobles × 3^triples: cada doble duplica las combinaciones y cada triple las triplica
    public long numeroApuestas() {
        comprobarCompleto();
        long apuestas = 1; // Usamos long porque con muchos triples el número crece muy rápido
        for (Pronostico p : pronosticos) {
            apuestas *= p.numeroSignos(); // Multiplicar por 1, 2 o 3 es lo mismo que la fórmula
        }
        return apuestas;
    }

    // Calculamos el precio del boleto
    public double precio() {
        return numeroApuestas() * PRECIO_APUESTA;
    }

    // MÉTODO DE LOS ACIERTOS
    // Contamos los partidos acertados
    public int aciertos(Signo[] resultados) {
        // Comprobamos los datos
        comprobarCompleto();
        if (resultados.length != PARTIDOS) {
            throw new IllegalArgumentException("Hacen falta " + PARTIDOS + " resultados");
        }
        int aciertos = 0;
        for (int i = 0; i < PARTIDOS; i++) { // Usamos for con índice porque recorremos dos arrays a la vez
            if (pronosticos[i].acierta(resultados[i])) {
                aciertos++;
            }
        }
        return aciertos;
    }

    // MÉTODO DE LA CATEGORÍA
    // Es static porque no depende de ningún boleto concreto
    public static String categoria(int aciertos) {
        switch (aciertos) { // switch clásico, válido en Java 8
            case 14: return "1.ª categoría";
            case 13: return "2.ª categoría";
            case 12: return "3.ª categoría";
            case 11: return "4.ª categoría";
            case 10: return "5.ª categoría";
            default: return "Sin premio"; // return sale del método, así que no hace falta break
        }
    }

    // Mostramos el boleto por pantalla
    public void mostrar() {
        for (int i = 0; i < rellenos; i++) {
            System.out.printf("%2d. %s%n", i + 1, pronosticos[i]);
        }
    }
}
