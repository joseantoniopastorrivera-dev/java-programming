//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Imc.java
//Lógica de la calculadora (sin Swing): calcula el IMC y lo clasifica en una categoría.

//Carpeta a la que pertenece
package calculadora_imc;

//Nombre de la clase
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

        // Sobreescribimos toString para que se vea el texto bonito
        @Override
        public String toString() {
            return texto;
        }
    }

    // 1.Constructor
    private Imc() { } // Lo hacemos privado porque solo tiene métodos static

    // 2.Métodos
    // MÉTODO PARA CALCULAR EL IMC
    public static double calcular(double kg, double cm) {
        // Comprobamos los rangos
        if (kg < 20 || kg > 300) {
            throw new IllegalArgumentException("Peso fuera de rango (20-300 kg): " + kg);
        }
        if (cm < 100 || cm > 250) {
            throw new IllegalArgumentException("Altura fuera de rango (100-250 cm): " + cm);
        }
        double metros = cm / 100; // Pasamos a metros porque la fórmula los usa
        return kg / (metros * metros);
    }

    // MÉTODO PARA CLASIFICAR
    // Cortes de 18,5, 25 y 30. Cada if solo mira el límite superior porque los anteriores ya han descartado el resto
    public static Categoria clasificar(double imc) {
        if (imc < 18.5) return Categoria.BAJO_PESO;
        if (imc < 25) return Categoria.NORMAL;
        if (imc < 30) return Categoria.SOBREPESO;
        return Categoria.OBESIDAD;
    }
}
