# Acuerdos para desarrollar la base

## Estilo común
- Principal crea un Scanner y la fachada SistemaPollos una sola vez. La fachada crea las listas. Pasar esas mismas listas a Opciones... para conservar cambios al regresar al menú.
- Menus solo imprime. Opciones... lee, valida y modifica las colecciones mediante métodos separados, como en SpotiFI y la veterinaria.
- No crear servicios, clases Impl o repositorios genéricos para cada operación.
- 0 regresa o sale; FR1NG abre Especias. El código académico no es autenticación real.
- Leer números con try/catch específico. Utilidades ya lee enteros, decimales finitos, importes, texto y respuestas s/n.
- Funciones pendientes imprimen Pendiente; al completarlas, reemplazar ese mensaje por la operación real.

## Modelos y colecciones
- ArrayList<Almacen>, ArrayList<Vehiculo> y ArrayList<Sucursal> se crean en SistemaPollos.
- Cada Almacen tiene ArrayList<Articulo>. Buscar recorriendo las listas con for; no se necesita un resultado de búsqueda adicional para imprimir el almacén y el artículo.
- OpcionesEspecias mantiene double kilogramos y ArrayList<VentaDiaria> como atributos. No recrear el objeto al entrar al submenú.
- Los modelos conservan sus campos privados y getters. Para editar, construir el objeto nuevo y sustituirlo con set(indice, nuevo). Si se reemplaza un almacén, conservar su inventario.
- Vehiculo es abstracta; sus tres subclases sobrescriben getTipo(). Mostrar el tipo recorriendo ArrayList<Vehiculo>.
- Dinero: BigDecimal a partir de texto, sumar con add; acordar dos decimales. Fechas: LocalDate, formato yyyy-MM-dd.

## Validaciones propuestas
Estas reglas provienen de la base inicial y deben contrastarse con el enunciado del profesor. El registro de vehículos ya aplica IDs únicos, datos comunes y rangos de cada tipo. Las validaciones de los módulos pendientes aún deben implementarse.
- ID de almacén y vehículo no vacío y único. Zona de sucursal única. Comparar textos con trim y equalsIgnoreCase.
- Artículo único por nombre dentro del almacén; puede existir en almacenes distintos. Búsqueda global por fragmento, mostrando almacén y ubicación.
- Cantidad y peso no negativos; double finitos. Capacidad de carga y velocidad mayores que cero.
- Vehículo personal: 1 a 4 asientos; asientos de empleados, plazas de pie y costos no negativos.
- Sucursal: empleados no negativos, superficie positiva; ingresos pueden ser negativos.
- Especias: kilos no negativos; una venta por fecha; ganancias no negativas como decisión propuesta; listar por fecha descendente. No descontar kilos sin definir cantidades vendidas.
- Validar antes de modificar; si no se encuentra un elemento, informar y regresar. No mostrar éxito si no se hizo la operación.

## Archivos
El módulo de almacenes usa `data/almacenes.properties` en UTF-8. `ArchivoAlmacenes` carga los registros al iniciar y escribe los cambios mediante un archivo temporal antes de reemplazar el archivo vigente.

Un archivo ausente inicia con la colección vacía. Si el archivo no se puede leer o sus datos son inválidos, se informa el problema y se bloquea el módulo para conservar el original. Si falla el guardado, no se anuncia éxito y se revierte el cambio en memoria. Probar también el cierre y reapertura del programa.

## Patrones acordados
Facade: SistemaPollos conserva las colecciones y coordina los módulos. Factory Method: OpcionesVehiculos elige una fábrica concreta y usa FabricaVehiculo.registrar; cada fábrica sobrescribe crearVehiculo para su tipo. Ambos están conectados al menú. No reintroducir Command ni Strategy. Ver ARQUITECTURA.md.
