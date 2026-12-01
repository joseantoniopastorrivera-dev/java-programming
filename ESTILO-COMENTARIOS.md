# Estilo de comentarios (JAPR)

Así comento mis ejercicios de Java. Todo fichero `.java` nuevo o adaptado de este repo sigue
estas reglas, lo escriba yo o Claude. Las referencias son mis originales:
`ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/Hoja4Ejercicio12.java`
(ejercicio suelto) y `ut04-programacion-orientada-a-objetos/lampara/Lampara.java` (clase).

## 1. Cabecera

Las primeras líneas del fichero, pegadas a `//` (sin espacio), y una línea en blanco después.

Ejercicio suelto (con `main`):

```java
//Autor: JAPR
//Fecha: 04/01/26
//Escribe un programa que muestre los n primeros términos de la serie de Fibonacci.
//La serie empieza con 0 y 1, y el siguiente número es siempre la suma de los dos anteriores.
```

- La tercera línea en adelante es el enunciado, redactado como orden ("Escribe un programa
  que…", "Realiza un programa que…"). Puede llevar ejemplos de ejecución, cada línea con `//`.
- Nada de etiquetas como `Enunciado:` ni líneas de cómo compilarlo.

Clase de un proyecto (sin `main` o con `main` de prueba):

```java
//Autor: JAPR
//Fecha: 05/Feb/2026
//Clase Lampara.java
//Lámpara que se enciende, se apaga y regula su intensidad según el voltaje.
```

- Tercera línea: `//Clase X.java`, `//Interfaz X.java`, `//Enum X.java`, `//Excepción X.java`
  o `//Clase apoyo X.java` (las clases auxiliares).
- Cuarta línea: un enunciado breve de lo que hace ese fichero (una o dos líneas).
- Fecha: `dd/Mmm/aaaa` con el mes abreviado en español (`Feb`, `Mar`, `Nov`, `Dic`). Va la
  fecha real en que se crea el fichero.

## 2. Esqueleto del fichero

En los ejercicios sueltos, cada pieza fija lleva su comentario, siempre con estas palabras:

```java
//Carpeta a la que pertenece
package Hoja4_Bucles;

//Importamos el scanner          (o "//Importamos las clases que necesitamos")
import java.util.Scanner;

//Nombre de la clase
public class Hoja4Ejercicio12 {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Activamos el scanner
        Scanner scanner = new Scanner(System.in);
        ...
        // Apagamos el scanner para liberar memoria
        scanner.close();
    }
}
```

Si el fichero no tiene `package` o `import`, se omite su comentario.

En las clases, secciones numeradas, pegadas al número:

```java
    // 1.Atributos
    // 2.Constructor          (o "2.Constructores" si hay varios)
    // 3.Getters y Setters
    // 4.Métodos              (o un título por método importante)
    // 5.toString
```

Los métodos importantes pueden llevar un título en mayúsculas: `// MÉTODO DEL VOLTAJE`.

Según el tipo de fichero:

- **Enum**: `//Nombre del enum` y secciones `// 1.Valores`, `// 2.Atributos`, `// 3.Constructor`,
  `// 4.Getters`.
- **Interfaz**: `//Nombre de la interfaz` y un comentario por método que tendrá que implementar
  cada clase.
- **Excepción propia**: cabecera `//Excepción X.java` y el comentario `// Constructor con el mensaje`.
- **Ventana Swing** (como `ut08-interfaces-graficas-swing/Ejercicio1.java`):
  `// Definimos los componentes` encima de los atributos, `// Configuración de la ventana` al
  empezar el constructor y cada bloque de componentes numerado: `// 1. Etiqueta de instrucción`,
  `// 2. Caja de texto`…
- **Clase de prueba** (`PruebaX`, `XTest`): cada bloque empieza con lo que probamos
  (`// Probamos los errores`) y termina con `// Veredicto final` si cuenta fallos.

## 3. Comentarios dentro del código

- Uno encima de cada bloque, contando **qué hacemos**, en primera persona del plural:
  `// Declaramos variables`, `// Pedimos el número`, `// Comprobamos si son primos`,
  `// Recorremos el array`, `// Mostramos el resultado por pantalla`, `// Veredicto final`.
- Se comenta aunque el código se entienda solo: el comentario va contando el programa.
- Lo que tiene truco se explica **al final de la línea**, también en plural y con el porqué:
  `break; // Forzamos la salida del bucle porque ya sabemos que no es primo`.
- Lenguaje sencillo de clase, sin jerga innecesaria. Si sale un concepto nuevo (un método de
  la API, un operador raro), se dice en pocas palabras qué hace.
- Los `System.out.println` de las pruebas llevan títulos en mayúsculas con guiones:
  `"---CREAMOS LA LÁMPARA---"`, `"\n--PRUEBA DEL VOLTAJE--"`.

## 4. Lo que no se copia

- Las erratas de los originales («Aaray», «colummas»): se imita el tono, no los fallos.
- No se cambia el código para adaptar el estilo: solo comentarios y cabecera.
