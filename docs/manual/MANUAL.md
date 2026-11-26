# Manual de usuario — plantilla pendiente

## Requisitos y arranque
Java 17 o superior. Abrir el proyecto Maven en IntelliJ y ejecutar Principal desde src/Principal.java.

## Uso
La base actual permite entrar y salir de submenús; el registro y listado general de vehículos funcionan y las otras operaciones muestran un mensaje de pendiente. Documentar aquí los pasos después de implementar cada operación.

1. Almacenes: registrar almacén, registrar artículo, consultar, editar y buscar. Agregar capturas reales.
2. Vehículos: seleccionar tipo, registrar datos, consultar disponibilidad y modificar. Agregar capturas reales.
3. Sucursales: registrar, consultar, editar, ordenar y sumar ingresos. Agregar capturas reales.
4. Sección especial: ingresar FR1NG desde el menú principal, editar kilos y gestionar ventas. Agregar capturas reales para el manual académico.
5. Salida y datos: explicar ubicación de archivos, guardado y mensajes de error según implementación final.

No usar capturas de la base como evidencia de funcionalidad terminada.

## Demostración actual de patrones
Ejecutar Principal; entrar a 2 (Vehículos), 1 (Registrar), elegir 1 Carga, 2 Empleados o 3 Personal y capturar los datos. Después usar 2 (Mostrar vehículos). Con 0 se regresa; volver a Vehículos permite comprobar que los registros siguen en memoria. No persisten al cerrar el programa.

Facade participa al abrir el módulo desde Principal; Factory Method al construir el tipo seleccionado. Los archivos y el resto de las operaciones siguen pendientes.
