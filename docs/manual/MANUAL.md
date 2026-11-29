# Manual de usuario — Los Pollos Hermanos

## Requisitos y arranque
Java 17 o superior. Abrir el proyecto Maven en IntelliJ y ejecutar Principal desde src/Principal.java.

## Almacenes e inventario
Los cambios se guardan automáticamente en `data/almacenes.properties`, relativa al directorio desde el que se ejecuta el programa. Si el archivo no existe, el módulo comienza vacío.

1. En el menú principal, selecciona **1. Almacenes**.
2. Selecciona **1. Registrar almacén** e ingresa un ID único y una ubicación.
3. Selecciona **2. Mostrar almacenes** para consultar los IDs y ubicaciones registrados.
4. Selecciona **3. Registrar artículo**, elige el almacén por su ID y captura nombre, descripción, cantidad y peso en kilogramos.
5. Selecciona **4. Consultar inventario** y elige un almacén para mostrar sus artículos.
6. Selecciona **5. Actualizar artículo**, elige almacén y artículo, y después el dato que deseas modificar.
7. Selecciona **6. Buscar artículo** para buscar por nombre o fragmento del nombre en todos los almacenes.
8. Usa **0** para regresar al menú principal.

Los IDs de almacén no distinguen mayúsculas de minúsculas. El nombre de artículo debe ser único dentro de su almacén; puede repetirse en otro. La cantidad y el peso deben ser números no negativos. Un error al guardar se informa y el cambio no se conserva.

Si el archivo de datos está dañado o no se puede leer, el sistema informa el problema y bloquea el módulo para evitar sobrescribirlo. Corrige o restaura el archivo antes de volver a ejecutar el programa.

## Vehículos
Desde el menú principal selecciona **2. Vehículos**. Usa **1. Registrar vehículo** y elige Carga, Empleados o Personal; captura los campos solicitados. **2. Mostrar vehículos** muestra datos generales y específicos de cada tipo. Para consultar o actualizar, selecciona **3** o **4**, indica el ID y sigue las opciones. Los IDs no se repiten y la disponibilidad se responde con `s` o `n`.

## Sucursales
Desde el menú principal selecciona **3. Sucursales**. Registra una sucursal indicando zona, empleados, superficie e ingresos del último mes. La zona es única; los ingresos pueden ser negativos. El menú permite consultar por zona, mostrar sucursales ordenadas alfabéticamente, sumar ingresos netos y actualizar uno o todos sus datos.

## ESPECIAS
En el menú principal ingresa `FR1NG`. El menú permite consultar y cambiar los kilogramos; registrar ventas con fecha `yyyy-MM-dd` y ganancia; listar las más recientes primero; eliminar una venta por fecha con confirmación; y sumar ganancias. Solo se permite una venta por fecha y no se descuentan kilogramos automáticamente.

## Archivos y errores
Los cambios de los cuatro módulos se guardan automáticamente en los archivos `.properties` de `data`. Si falta un archivo, el módulo correspondiente comienza vacío. Si un archivo es ilegible o inválido, el programa informa el problema y bloquea ese módulo para proteger los datos; restaura o corrige el archivo antes de volver a intentarlo.

## Capturas pendientes
Agregar capturas reales de los flujos anteriores antes de entregar el manual. No usar capturas de funciones que no se hayan ejecutado en la versión final.

## Demostración actual de patrones
Ejecutar Principal; entrar a 2 (Vehículos), registrar los tres tipos y luego usar Mostrar vehículos. Reiniciar el programa y volver a consultar para comprobar que los registros se cargaron del archivo.

Facade participa al abrir los módulos desde Principal; Factory Method al construir el tipo de vehículo seleccionado. Cada módulo persiste sus datos al confirmar cambios.
