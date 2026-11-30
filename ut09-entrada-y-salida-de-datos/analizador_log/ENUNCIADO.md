# Analizador de un fichero de log (UT09)

Leer un log de un servidor web línea a línea y sacar estadísticas. Junta la lectura de ficheros,
expresiones regulares y mapas.

## Enunciado

1. `LineaLog`: IP, fecha y hora (`LocalDateTime`), método HTTP, ruta, código de estado y bytes.
   `static LineaLog parsear(String)` usa una expresión regular con grupos y devuelve `null` si la
   línea no tiene el formato:

   ```text
   192.168.1.10 [2026-11-30 10:15:02] "GET /index.html" 200 5120
   ```

2. `AnalizadorLog.analizar(Path)` lee el fichero con un `BufferedReader` y calcula:
   - Líneas válidas y descartadas.
   - Peticiones por código de estado (`TreeMap`).
   - Las 3 rutas más visitadas.
   - Las IP con más de N errores (códigos 4xx y 5xx).
   - Bytes totales servidos y la hora con más peticiones.
3. `PruebaLog` genera un log de ejemplo en un fichero temporal, con algunas líneas rotas, y muestra
   el informe.

## Compilar y ejecutar

Desde `ut09-entrada-y-salida-de-datos/`:

```bash
javac analizador_log/*.java
java analizador_log.PruebaLog
```
