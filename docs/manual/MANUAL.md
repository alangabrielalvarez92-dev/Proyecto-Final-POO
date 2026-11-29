# Manual de usuario — módulo de almacenes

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

## Capturas y documentación pendiente
Agregar capturas reales de este módulo y completar las instrucciones de vehículos, sucursales, ESPECIAS y salida cuando esas funciones estén implementadas.

No usar capturas de la base como evidencia de funcionalidad terminada.

## Demostración actual de patrones
Ejecutar Principal; entrar a 2 (Vehículos), 1 (Registrar), elegir 1 Carga, 2 Empleados o 3 Personal y capturar los datos. Después usar 2 (Mostrar vehículos). Con 0 se regresa; volver a Vehículos permite comprobar que los registros siguen en memoria. No persisten al cerrar el programa.

Facade participa al abrir el módulo desde Principal; Factory Method al construir el tipo seleccionado. El módulo de almacenes persiste sus datos, pero los vehículos, sucursales y ESPECIAS todavía no se guardan al cerrar el programa.
