# Simulacro 5: gestión de un gimnasio (UT11)

Quinto simulacro integral: socios con distintas cuotas, clases con plazas limitadas y lista de
espera, y la facturación del mes.

## Enunciado

1. `TipoCuota` (enum): `BASICA` (29,90 €, 2 clases a la semana), `PLUS` (39,90 €, 5 clases) y
   `PREMIUM` (54,90 €, sin límite). Los menores de 26 años tienen un 20 % de descuento.
2. `Socio`: número autogenerado, nombre, edad, cuota y si está al corriente de pago. `cuotaMensual()`.
3. `Clase`: nombre, día de la semana (`java.time.DayOfWeek`), plazas, una lista de inscritos y una
   cola de espera (`ArrayDeque`). Al darse de baja alguien, entra el primero de la espera.
4. `GimnasioException` (comprobada) para cualquier operación no permitida.
5. `Gimnasio`:
   - `alta(nombre, edad, cuota)`, con edad mínima de 16 años.
   - `apuntar(numSocio, nombreClase)`: el socio debe estar al corriente de pago, no estar ya apuntado
     y no superar las clases semanales de su cuota. Si la clase está llena, va a la lista de espera.
   - `desapuntar(numSocio, nombreClase)`.
   - `facturacionMensual()` y `ocupacion()`, que da el porcentaje de cada clase en un `TreeMap`.
6. `PruebaGimnasio` prueba todos los casos.

## Compilar y ejecutar

Desde esta carpeta (`05-simulacro-gimnasio/`):

```bash
javac gimnasio/*.java
java gimnasio.PruebaGimnasio
```
