<p align="center">
  <img src="docs/assets/header.svg" alt="Java Programming: Programming, 1st year of DAM, Java 17" width="100%">
</p>

<p align="center"><b>Practicals, exercises and projects in Java for the Programming module.</b></p>

1st year of DAM (Multiplatform Application Development). The repository follows the official work units (UT); each folder compiles and runs on its own, so there is no single project to build.

```text
+-------------------+     +------------------+     +------------------+
| ENUNCIADO.md      | --> | exercise classes | --> | Prueba*.java     |
| statement         |     | (one package)    |     | optional check   |
+-------------------+     +------------------+     +------------------+
                                                            |
                                                            v
                                         "Todas las pruebas correctas"
                                         checked by CI on every PR
```

---

## Getting started

```bash
git clone https://github.com/joseantoniopastorrivera-dev/java-programming.git
cd java-programming
```

| Kind of folder | How to run it |
| --- | --- |
| Single file (`Archivo.java`) | `javac Archivo.java && java Archivo` from its folder |
| Package folder (`cache_lru/`, `parking/`…) | `javac -d out cache_lru/*.java && java -cp out cache_lru.PruebaCache` from its parent folder |
| Maven project (`pom.xml`) | Open it in the IDE, or `mvn compile exec:java -Dexec.mainClass=<package.MainClass>` |
| Every self-check | `bash .github/scripts/run-exercises.sh` from the repository root |

---

## Units

| Folder | Topics | Key idea |
| --- | --- | --- |
| `ut01-introduccion-a-la-programacion/` | Sequential, selective and repetitive algorithms and one-dimensional arrays in PSeInt pseudocode, with draw.io flowcharts | Design the algorithm before writing code |
| `ut02-ut03-fundamentos-y-estructuras-java/` | Syntax, data types, `Scanner`, conditionals, loops, arrays, `Math`, strings, minigames (Connect Four, Minesweeper, Game of Life) and sorting algorithms | Master control flow and arrays first |
| `ut04-programacion-orientada-a-objetos/` | Classes with private attributes, constructors and validation (`Fraccion`, `Fecha`, `Parking`, `TarjetaTransporte` and more) and the Maven project `empleados/` | An object guards its own state |
| `ut05-programacion-orientada-a-objetos-avanzada/` | Inheritance, abstract classes, interfaces and polymorphism; Maven projects `empleados`, `interfaces` and `taller` | Program against the abstraction |
| `ut06-manejo-de-excepciones/` | `try-catch`, checked and unchecked custom exceptions, `try-with-resources` and the Maven project `excepciones/` | Fail early and leave no partial state |
| `ut07-colecciones-y-estructuras-de-datos/` | `ArrayList`, maps, sets, queues, own linked list, generics, iterators, streams, LRU cache and route graphs | Pick the collection that fits the access pattern |
| `ut08-interfaces-graficas-swing/` | Swing windows and events: calculator, BMI calculator, temperature converter, stopwatch and to-do list | Keep the logic apart from the window |
| `ut09-entrada-y-salida-de-datos/` | Text, CSV, binary and `.properties` files, serialization, log analysis and backups | Close every stream and validate every line |
| `ut10-acceso-a-bases-de-datos-jdbc/` | Step-by-step JDBC guides (PDF), the practical brief and the `sqlTienda.sql` shop database | Prepare the database before connecting Java |
| `ut11-simulacros-de-examen/` | Five mock exams: vehicle rental (Maven and MySQL), orders (JDBC and file export), hotel bookings, football league and gym | Combine every unit under exam conditions |
| `repaso-2026-2027/` | Review at the start of the 2nd year: six worksheets for a phased RPG game (`fase-1/` to `fase-6/`), each with its PDF brief and the solution in `App.java` | Build one program phase by phase |

<details>
<summary><b>Exercises with a statement</b></summary>

78 folders hold an `ENUNCIADO.md` statement and a solution with line-by-line comments. 39 of them ship a test class (`Prueba*.java`) that prints `Todas las pruebas correctas` when every check passes; the CI runs those and 60 standalone programs. Extensions sit next to their original exercise, which stays unchanged.

| Unit | Exercises |
| --- | --- |
| UT02-UT03 | Binary search, QuickSort and ShellSort (`10-algoritmos-ordenacion/ampliacion/`), plus standalone programs with self-checks in `05` to `08` |
| UT04 | 20 classes, including `ascensor/`, `fraccion/`, `parking/`, `polinomio/`, `tarjeta_transporte/` and the extensions `lampara_ampliada/`, `intervalo_ampliado/` and `quiniela_ampliada/` |
| UT05 | `ejerciciospooavanzada/` (`envios/`, `formas_pago/`, `personajes_rpg/` and more), `nominas_ampliado/`, `biblioteca_multimedia/`, `figuras_geometricas/` and `zoo/` |
| UT06 | 8 exercises, including `cajero_automatico/`, `reserva_butacas/` and `excepciones_ampliado/` |
| UT07 | 20 exercises, including `cache_lru/`, `grafo_rutas/`, `informe_ventas_streams/` and `matricula_alumnos/` |
| UT08 | `calculadora_imc/`, `conversor_temperatura/`, `cronometro/` and `lista_tareas/` |
| UT09 | 12 exercises, including `inventario_csv/`, `puntuaciones_binario/`, `registro_gastos/` and `serializacion_expediente/` |
| UT11 | `03-simulacro-reservas-hotel/`, `04-simulacro-liga-futbol/` and `05-simulacro-gimnasio/` |

</details>

The comment style used in the code is described in [`ESTILO-COMENTARIOS.md`](ESTILO-COMENTARIOS.md).

---

## Continuous integration

| Workflow | What it checks |
| --- | --- |
| `exercises.yml` | Compiles 60 standalone programs and 39 package exercises with `-Werror` on JDK 25 (`--release 8`) and runs their self-checks |
| `markdown-lint.yml` | Lints every Markdown file with the rules in `.markdownlint.jsonc` |

Both run on every pull request and on every push to `main`.

---

## Stack

| Area | Tools |
| --- | --- |
| Language | Java 17 (Maven projects); exercises compile down to Java 8 |
| Build | Maven, `javac` |
| IDEs | Visual Studio Code, Eclipse |
| Database | MySQL with JDBC (`mysql-connector-j`) |
| Pseudocode | PSeInt, draw.io |
| Version control | Git, GitHub, GitHub Actions |

---

## Maintainer

| | Name | GitHub | Role |
| --- | --- | --- | --- |
| <img src="https://github.com/joseantoniopastorrivera-dev.png?size=120" width="60" height="60" alt="José Antonio Pastor Rivera"> | **José Antonio Pastor Rivera** | [@joseantoniopastorrivera-dev](https://github.com/joseantoniopastorrivera-dev) | Creator |
