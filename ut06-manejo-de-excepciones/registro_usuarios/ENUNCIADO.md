# Registro de usuarios con excepciones (UT06)

Validar un formulario de alta y devolver **todos** los errores a la vez, no solo el primero.
Practica las excepciones propias con datos extra y cómo juntar varios errores en una sola.

## Enunciado

1. `CampoInvalidoException` (comprobada): guarda el nombre del campo y el motivo.
2. `RegistroInvalidoException` (comprobada): guarda una lista de `CampoInvalidoException`
   y su mensaje los resume todos.
3. `Usuario`: nombre de usuario, correo, edad y contraseña (se guarda solo su longitud, para
   no tener el texto en memoria más tiempo del necesario; en un programa real se guardaría un
   *hash*).
4. `ValidadorRegistro.crear(usuario, correo, edadTexto, contrasena)`:
   - Usuario: de 3 a 15 caracteres, letras, números o `_`.
   - Correo: formato `algo@dominio.ext` (expresión regular sencilla).
   - Edad: un número entero (si no lo es, se captura el `NumberFormatException`) entre 16 y 120.
   - Contraseña: al menos 8 caracteres, una mayúscula, una minúscula y un número.
   - Revisa todos los campos y, si alguno falla, lanza una sola `RegistroInvalidoException`
     con todos los errores.
5. `PruebaRegistro` prueba un alta correcta y varias con uno o varios errores.

## Compilar y ejecutar

Desde `ut06-manejo-de-excepciones/`:

```bash
javac registro_usuarios/*.java
java registro_usuarios.PruebaRegistro
```
