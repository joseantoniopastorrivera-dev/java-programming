#!/usr/bin/env bash
# Compile the self-checking exercises and run their test classes.
# Each test class prints "Todas las pruebas correctas" on success and
# "Fallos: n" on failure, always with exit code 0, so this script checks
# the output line. Run it from the repository root.
set -euo pipefail

JAVAC_FLAGS=(--release 8 -Xlint:all -Xlint:-options -Werror -encoding UTF-8)
SUCCESS_LINE="Todas las pruebas correctas"

# Standalone programs: compile and run with empty stdin (those that read the
# keyboard fall back to a default). Programs with self-checks must print the
# success line; the rest must exit with code 0.
STANDALONE=(
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/BinarioADecimal.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/CalendarioMensual.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/CifraMayor.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/ConstanteKaprekar.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/ContarCifras.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/ContarPrimos.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/CuadradoPerfecto.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/DecimalABinario.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/EuclidesMcdMcm.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/FactorialIterativo.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/FactorizacionPrimos.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/InvertirNumero.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/McdPorRestas.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/MultiplosTresCinco.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/NumeroAbundante.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/NumeroAutomorfico.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/NumeroCapicua.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/NumeroDeficiente.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/NumeroFeliz.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/NumeroHarshad.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/NumeroOblongo.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/NumeroPerfecto.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/NumerosAmigos.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/NumerosArmstrong.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/NumerosTriangulares.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/PersistenciaMultiplicativa.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/PotenciaRapida.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/PrimosGemelos.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/ProductoCifras.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/RaizDigital.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/SecuenciaLookAndSay.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/SumaCuadrados.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/SumaDigitos.java
  ut02-ut03-fundamentos-y-estructuras-java/05-estructuras-de-repeticion/SumaDivisores.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/ArrayCapicua.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/ArrayDiferencias.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/ArrayOrdenado.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/ArraysIguales.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/BuscaminasNumeros.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/BusquedaBinaria.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/BusquedaLineal.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/ConcatenarArrays.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/ContarApariciones.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/ContarMayoresMedia.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/ContarParesImpares.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/DesviacionTipica.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/ElementoMayoritario.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/EliminarDuplicados.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/EliminarElemento.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/FrecuenciaNotas.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/FusionarAlternando.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/IndiceEquilibrio.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/InsertarOrdenado.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/InterseccionOrdenados.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/InvertirArray.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/LideresDelArray.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/MatrizEspiral.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/MatrizIdentidad.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/MatrizSimetrica.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/MatrizTraspuesta.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/MatrizTriangularSuperior.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/MaximoMinimo.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/MediaArray.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/MedianaArray.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/MezclarOrdenados.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/ModaArray.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/MoverCerosAlFinal.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/NumeroFaltante.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/NumeroRepetido.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/ParejaSuma.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/PicosDelArray.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/PosicionMaximo.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/ProductoEscalar.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/ProductoMatrices.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/PuntoDeSilla.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/RachaMasLarga.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/RotarArray.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/RotarMatriz90.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/SegmentoCreciente.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/SegundoMayor.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/SepararParesImpares.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/SubarrayMaximaSuma.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/SumaAcumulada.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/SumaColumnas.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/SumaDiagonales.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/SumaFilas.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/SumaMatrices.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/SumaMaximaVentana.java
  ut02-ut03-fundamentos-y-estructuras-java/06-arrays-unidimensionales/TrianguloPascal.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/AleatorioEnRango.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/AnguloRectangulo.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/AreaHeron.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/AreaPoligono.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/ConversionTemperatura.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/ConversorBases.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/CosenoTaylor.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/CribaEratostenes.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/CuotaPrestamo.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/DesbordamientoExacto.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/DistanciaPuntos.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/DivisionConNegativos.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/EcuacionSegundoGrado.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/FormulaBinet.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/GradosARadianes.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/Hipotenusa.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/IntegralTrapecios.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/InteresCompuesto.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/LogaritmoBase.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/MaximoMinimoTres.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/MediaGeometrica.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/NumeroCombinatorio.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/NumeroE.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/PaseoAleatorio.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/PiLeibniz.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/PiMontecarlo.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/RaizCubica.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/RaizNewton.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/RedondeoDecimales.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/RedondeoMultiplo.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/RedondeosMath.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/SenoTaylor.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/SimulacionDados.java
  ut02-ut03-fundamentos-y-estructuras-java/07-clase-math-y-aleatorios/VolumenEsfera.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/Acronimo.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/AjusteDeLinea.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/Anagramas.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/BinarioValido.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/CamelCaseASnakeCase.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/CaracterMasRepetido.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/CensurarPalabra.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/CesarIdaYVuelta.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/CifradoAtbash.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/CifradoVigenere.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/CodigoMorse.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/CompararVersiones.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/CompresionRLE.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/CompresionRleLetraNumero.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/ContarConsonantes.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/ContarDigitos.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/ContarMayusculasMinusculas.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/ContarPalabras.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/ContarSubcadena.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/ContarVocales.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/DistanciaLevenshtein.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/EsHexadecimal.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/EsNumeroEntero.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/ExtensionFichero.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/FormatoTitulo.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/FrasePalindroma.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/InvertirCadaPalabra.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/InvertirCadena.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/InvertirMayusculas.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/InvertirPalabras.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/Isograma.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/LetraDni.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/MayusculasAlternas.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/NumeroALetras.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/NumerosRomanos.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/PalabraMasLarga.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/Pangrama.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/ParentesisBalanceados.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/PrimeraNoRepetida.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/QuitarEspaciosSobrantes.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/QuitarVocales.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/RellenarCeros.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/SubcadenaComunMasLarga.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/SustituirCaracter.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/ValidadorContrasena.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/ValidadorIsbn.java
  ut02-ut03-fundamentos-y-estructuras-java/08-manipulacion-de-strings/ValidarEmail.java
  ut02-ut03-fundamentos-y-estructuras-java/09-proyectos-y-minijuegos/JuegoDeLaVida.java
)

# Package folders: the folder name is the package name.
PACKAGES=(
  ut04-programacion-orientada-a-objetos/ascensor
  ut04-programacion-orientada-a-objetos/cafetera
  ut04-programacion-orientada-a-objetos/complejo
  ut04-programacion-orientada-a-objetos/fecha
  ut04-programacion-orientada-a-objetos/maquina_expendedora
  ut04-programacion-orientada-a-objetos/parking
  ut04-programacion-orientada-a-objetos/polinomio
  ut04-programacion-orientada-a-objetos/semaforo
  ut04-programacion-orientada-a-objetos/tarjeta_transporte
  ut04-programacion-orientada-a-objetos/temporizador
  ut04-programacion-orientada-a-objetos/termostato
  ut04-programacion-orientada-a-objetos/vector2d
  ut05-programacion-orientada-a-objetos-avanzada/ejerciciospooavanzada/envios
  ut05-programacion-orientada-a-objetos-avanzada/ejerciciospooavanzada/formas_pago
  ut05-programacion-orientada-a-objetos-avanzada/ejerciciospooavanzada/notificaciones
  ut05-programacion-orientada-a-objetos-avanzada/ejerciciospooavanzada/personajes_rpg
  ut05-programacion-orientada-a-objetos-avanzada/ejerciciospooavanzada/reproductor_multimedia
  ut05-programacion-orientada-a-objetos-avanzada/proyecto-interfaces/zoo
  ut06-manejo-de-excepciones/almacen_stock
  ut06-manejo-de-excepciones/cajero_automatico
  ut06-manejo-de-excepciones/conversor_seguro
  ut06-manejo-de-excepciones/inscripcion_carrera
  ut06-manejo-de-excepciones/reserva_butacas
  ut07-colecciones-y-estructuras-de-datos/anagramas_agrupados
  ut07-colecciones-y-estructuras-de-datos/cache_lru
  ut07-colecciones-y-estructuras-de-datos/grafo_rutas
  ut07-colecciones-y-estructuras-de-datos/historial_navegador
  ut07-colecciones-y-estructuras-de-datos/matricula_alumnos
  ut07-colecciones-y-estructuras-de-datos/operaciones_conjuntos
  ut07-colecciones-y-estructuras-de-datos/ranking_jugadores
  ut08-interfaces-graficas-swing/calculadora_imc
  ut09-entrada-y-salida-de-datos/analizador_log
  ut09-entrada-y-salida-de-datos/copia_seguridad
  ut09-entrada-y-salida-de-datos/estadisticas_texto
  ut09-entrada-y-salida-de-datos/mezclar_ficheros
  ut09-entrada-y-salida-de-datos/notas_csv
  ut09-entrada-y-salida-de-datos/puntuaciones_binario
  ut09-entrada-y-salida-de-datos/registro_gastos
  ut11-simulacros-de-examen/04-simulacro-liga-futbol/liga_futbol
)

out=$(mktemp -d)
trap 'rm -rf "$out"' EXIT
failures=0

echo "== Compiling and running ${#STANDALONE[@]} standalone programs"
for file in "${STANDALONE[@]}"; do
  if ! javac "${JAVAC_FLAGS[@]}" -d "$out/standalone" "$file"; then
    echo "FAIL compile: $file"
    failures=$((failures + 1))
    continue
  fi
  main=$(basename "$file" .java)
  if output=$(timeout 60 java -cp "$out/standalone" "$main" </dev/null 2>&1) \
      && { ! grep -q "$SUCCESS_LINE" "$file" \
           || grep -qx "$SUCCESS_LINE" <<<"${output//$'\r'/}"; }; then
    echo "ok   $main"
  else
    echo "FAIL $main"
    echo "$output"
    failures=$((failures + 1))
  fi
done

echo "== Compiling and running ${#PACKAGES[@]} package exercises"
for dir in "${PACKAGES[@]}"; do
  pkg=$(basename "$dir")
  classes="$out/$pkg"
  if ! javac "${JAVAC_FLAGS[@]}" -d "$classes" "$dir"/*.java; then
    echo "FAIL compile: $dir"
    failures=$((failures + 1))
    continue
  fi
  # The test class is the one that prints the success line (Prueba*,
  # or Combate in personajes_rpg).
  tests=$(grep -l "$SUCCESS_LINE" "$dir"/*.java || true)
  if [ -z "$tests" ]; then
    echo "FAIL no test class in $dir"
    failures=$((failures + 1))
    continue
  fi
  for test in $tests; do
    main="$pkg.$(basename "$test" .java)"
    if output=$(timeout 60 java -cp "$classes" "$main" </dev/null 2>&1) \
        && grep -qx "$SUCCESS_LINE" <<<"${output//$'\r'/}"; then
      echo "ok   $main"
    else
      echo "FAIL $main"
      echo "$output"
      failures=$((failures + 1))
    fi
  done
done

if [ "$failures" -ne 0 ]; then
  echo "$failures exercise(s) failed"
  exit 1
fi
echo "All exercises passed"
