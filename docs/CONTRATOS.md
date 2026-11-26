# Contratos compartidos

La interfaz Servicio... de cada módulo es el acuerdo público. No cambiar firmas sin avisar al equipo. Las implementaciones lanzan PendienteException hasta completarse.

## Reglas propuestas para acordar al iniciar
Estas decisiones de implementación complementan el enunciado; no son requisitos adicionales del profesor.
- IDs de almacén y vehículo: String no vacíos, estables y únicos. Zona identifica la sucursal.
- Claves de zona y nombre de artículo: trim y comparación sin distinguir mayúsculas con Locale.ROOT. Conservar texto original para mostrarlo.
- Artículo: nombre único dentro de un almacén; puede existir en distintos almacenes. Búsqueda global por fragmento de nombre, sin distinguir mayúsculas. Resultado incluye almacén.
- Cantidad entera >= 0; peso por unidad en kg >= 0. Capacidad de carga en kg (unidad propuesta que debe confirmar el equipo). Rechazar NaN e infinitos en todos los double.
- Vehículo personal: 1–4 asientos. Plazas de pie, asientos de empleados y costos no negativos; velocidad y capacidad mayores que cero.
- Sucursal: empleados >= 0, superficie > 0; ingresos pueden ser NEGATIVOS y cero. Al renombrar zona, verificar que no exista y actualizar su clave.
- ESPECIAS: kg >= 0. Un registro por fecha; duplicados rechazados con mensaje. Ganancia no negativa (decisión propuesta); fechas ISO yyyy-MM-dd y orden descendente. El enunciado no relaciona ventas con kilos: no descontar automáticamente sin datos de cantidades vendidas.
- Dinero: BigDecimal, creado a partir de String; establecer una regla común de dos decimales. No usar double para sumas monetarias.
- Listados devuelven copias o vistas inmutables; lista vacía si no hay registros. Entidad inexistente y duplicados -> NegocioException.
- Modelos iniciales inmutables: actualizar crea un objeto nuevo y lo sustituye. Validar antes de modificar cualquier colección. Completar las validaciones en constructores/servicios; hoy los constructores solo almacenan datos.
- Servicios no leen Scanner ni imprimen. Submenús convierten entradas, repreguntan y muestran mensajes. Todos usan la misma Entrada, no crean ni cierran otros Scanner.
- 0 regresa al menú principal; nunca llamar System.exit desde un submenú. Manejar NumberFormatException y DateTimeParseException al leer.

## Archivos e integración
Cada servicio debe conservar sus datos en una colección de instancia (no variables locales que se pierdan al regresar al menú).
Propuesta: un archivo por módulo bajo data/: almacenes.dat, vehiculos.dat, sucursales.dat y especias.dat. Mantener ESPECIAS separado.
El responsable común implementará PersistenciaArchivo y acordará el tipo serializable de estado de cada módulo antes de que los demás conecten guardar/cargar. Puede agregar clases EstadoAlmacenes y EstadoEspecias para agrupar inventarios y ventas.
Los modelos ya implementan Serializable como punto de partida, pero NO existe lectura/escritura de archivos aún. Si usan serialización Java, cargar solamente archivos locales propios y filtrar tipos con ObjectInputFilter.
Cargar al inicio; guardar tras una operación exitosa. Archivo ausente inicia vacío; archivo corrupto debe mostrar error y conservarse, sin sobrescribirlo silenciosamente. Informar fallos de guardado; no confirmar persistencia si falló.
Probar siempre cerrar y volver a abrir el programa. La estrategia de memoria sirve para pruebas y no persiste entre ejecuciones.

## División de responsabilidad
Cada módulo posee sus modelos, implementación y submenú. El integrador posee app, consola, comun, persistencia y pom.xml. Repositorio es opcional: no agregar una capa solo para cumplir un patrón; los dos patrones previstos son Command y Strategy.
