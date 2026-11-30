//Autor: JAPR
//Fecha: 30/Nov/2026
//Lógica Imc.java (sin Swing)

package calculadora_imc;

public final class Imc {

    // Enum anidado con el texto que se muestra en la ventana
    public enum Categoria {
        BAJO_PESO("Bajo peso"),
        NORMAL("Normal"),
        SOBREPESO("Sobrepeso"),
        OBESIDAD("Obesidad");

        private final String texto;

        Categoria(String texto) {
            this.texto = texto;
        }

        @Override
        public String toString() {
            return texto;
        }
    }

    private Imc() { }

    public static double calcular(double kg, double cm) {
        if (kg < 20 || kg > 300) {
            throw new IllegalArgumentException("Peso fuera de rango (20-300 kg): " + kg);
        }
        if (cm < 100 || cm > 250) {
            throw new IllegalArgumentException("Altura fuera de rango (100-250 cm): " + cm);
        }
        double metros = cm / 100; // La fórmula usa metros
        return kg / (metros * metros);
    }

    // Cortes de 18,5, 25 y 30. Cada if solo mira el límite superior porque los anteriores ya han descartado el resto
    public static Categoria clasificar(double imc) {
        if (imc < 18.5) return Categoria.BAJO_PESO;
        if (imc < 25) return Categoria.NORMAL;
        if (imc < 30) return Categoria.SOBREPESO;
        return Categoria.OBESIDAD;
    }
}
