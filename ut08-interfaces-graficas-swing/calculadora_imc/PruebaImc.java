//Autor: JAPR
//Fecha: 30/Nov/2026
//Pruebas de la lógica PruebaImc.java

package calculadora_imc;

public class PruebaImc {
    public static void main(String[] args) {
        int fallos = 0;
        // {kg, cm, categoría esperada}
        Object[][] casos = {
            {50.0, 180.0, Imc.Categoria.BAJO_PESO},  // 15,4
            {70.0, 175.0, Imc.Categoria.NORMAL},     // 22,9
            {85.0, 175.0, Imc.Categoria.SOBREPESO},  // 27,8
            {110.0, 170.0, Imc.Categoria.OBESIDAD},  // 38,1
        };
        for (Object[] c : casos) {
            double imc = Imc.calcular((Double) c[0], (Double) c[1]); // Cast: el array es de Object
            Imc.Categoria cat = Imc.clasificar(imc);
            boolean ok = cat == c[2]; // Los enum se pueden comparar con ==: solo hay una instancia de cada
            if (!ok) fallos++;
            System.out.printf("%5.1f kg, %5.1f cm -> IMC %4.1f %-10s %s%n", c[0], c[1], imc, cat, ok ? "OK" : "FALLO");
        }

        // Los límites exactos caen en la categoría superior
        double[] limites = {18.5, 25, 30};
        Imc.Categoria[] esperadas = {Imc.Categoria.NORMAL, Imc.Categoria.SOBREPESO, Imc.Categoria.OBESIDAD};
        for (int i = 0; i < limites.length; i++) {
            if (Imc.clasificar(limites[i]) != esperadas[i]) fallos++;
            System.out.println("IMC " + limites[i] + " -> " + Imc.clasificar(limites[i]));
        }

        double[][] malos = {{10, 170}, {70, 50}, {400, 170}};
        for (double[] m : malos) {
            try {
                Imc.calcular(m[0], m[1]);
                fallos++;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println(fallos == 0 ? "Todas las pruebas OK" : fallos + " pruebas fallidas");
    }
}
