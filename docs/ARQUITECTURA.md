# Diseño: Facade y Factory Method

Se eligieron dos patrones de la lista vista en clase: Facade y Factory (variante Factory Method). Se conserva el estilo de SpotiFI y la veterinaria: Principal, Menus, Opciones..., modelos y ArrayList; lectura con try/catch sencillo.

## Facade: SistemaPollos
Problema: Principal tendría que crear y compartir todas las listas y conocer los parámetros de cada módulo.
Solución: SistemaPollos conserva las colecciones y el objeto de especias, y ofrece abrirAlmacenes, abrirVehiculos, abrirSucursales y abrirEspecias. Principal solo crea la fachada y llama al método seleccionado. Las clases Opciones... siguen encargándose de sus submenús.

No se crean servicios para cada operación. La fachada es una sola clase que coordina los subsistemas. La interfaz `Identificable` proporciona un identificador común para almacenes, vehículos y sucursales; las colecciones sobreviven al cambiar de módulo.

```mermaid
classDiagram
    Principal --> SistemaPollos
    SistemaPollos --> OpcionesAlmacenes
    SistemaPollos --> OpcionesVehiculos
    SistemaPollos --> OpcionesSucursales
    SistemaPollos --> OpcionesEspecias
    SistemaPollos --> ArchivoAlmacenes
    SistemaPollos --> ArchivoVehiculos
    SistemaPollos --> ArchivoSucursales
    SistemaPollos --> ArchivoEspecias
    Identificable <|.. Almacen
    Identificable <|.. Vehiculo
    Identificable <|.. Sucursal
```

## Factory Method: creación de vehículos
Problema: existen tres tipos con datos y constructores distintos.
Solución: OpcionesVehiculos selecciona una fábrica concreta según el tipo. FabricaVehiculo.registrar llama al método abstracto crearVehiculo; cada subclase lo implementa, lee los datos de su tipo y devuelve el Vehiculo correspondiente. La opción registra el resultado en la misma ArrayList<Vehiculo>.

Participantes:
- Producto abstracto: Vehiculo.
- Productos concretos: VehiculoCarga, VehiculoEmpleados y VehiculoPersonal.
- Creador: FabricaVehiculo. registrar usa el producto; crearVehiculo es el factory method.
- Creadores concretos: FabricaVehiculoCarga, FabricaVehiculoEmpleados y FabricaVehiculoPersonal.
- Cliente: OpcionesVehiculos.

```mermaid
classDiagram
    FabricaVehiculo <|-- FabricaVehiculoCarga
    FabricaVehiculo <|-- FabricaVehiculoEmpleados
    FabricaVehiculo <|-- FabricaVehiculoPersonal
    FabricaVehiculo : +registrar(Scanner) Vehiculo
    FabricaVehiculo : #crearVehiculo(Scanner)* Vehiculo
    OpcionesVehiculos --> FabricaVehiculo
    FabricaVehiculoCarga ..> VehiculoCarga : crea
    FabricaVehiculoEmpleados ..> VehiculoEmpleados : crea
    FabricaVehiculoPersonal ..> VehiculoPersonal : crea
    Vehiculo <|-- VehiculoCarga
    Vehiculo <|-- VehiculoEmpleados
    Vehiculo <|-- VehiculoPersonal
```

Las fábricas leen de consola deliberadamente para mantener el ejemplo pequeño y parecido al código de clase. Si se agrega otra interfaz de usuario, convendría separar la captura de datos. No se introduce esa capa adicional en esta base.

## Recorrido ejecutable
1. Principal llama a sistema.abrirVehiculos(entrada): Facade.
2. Entrar a Registrar vehículo y elegir Carga, Empleados o Personal.
3. La opción selecciona la fábrica; registrar llama a crearVehiculo: Factory Method.
4. Se validan los campos del tipo y el ID único; el vehículo se agrega a la lista.
5. Mostrar vehículos recorre la colección y llama getTipo: polimorfismo.
6. Salir del módulo y reiniciar el programa conserva los vehículos en `data/vehiculos.properties`.

## Alcance actual
Implementados y conectados: los dos patrones; registro, consulta, actualización y listado de los tres tipos de vehículos; administración de sucursales; administración de almacenes e inventarios; y las operaciones de ESPECIAS. `Identificable` y las validaciones de los modelos apoyan la consistencia de los datos.

Los cuatro módulos cargan sus datos al inicio y guardan cada cambio en archivos separados dentro de `data`. Los archivos inválidos se reportan y su módulo se bloquea para no sobrescribirlos; los errores de escritura cancelan el cambio en memoria.

Pendientes de entrega: capturas reales en el manual, reporte LaTeX completo y PDF, video y ZIP final. El manejo de hilos es opcional; el código no declara que ese punto extra esté cubierto.

## Modelo de almacenes e inventario
`OpcionesAlmacenes`, `OpcionesVehiculos`, `OpcionesSucursales` y `OpcionesEspecias` coordinan las operaciones solicitadas por consola. Las clases `Archivo...` aíslan la lectura y escritura del formato de los menús. `ArchivoPropiedades` comparte la escritura atómica de archivos UTF-8.

```mermaid
classDiagram
    SistemaPollos --> OpcionesAlmacenes
    SistemaPollos --> OpcionesVehiculos
    SistemaPollos --> OpcionesSucursales
    SistemaPollos --> OpcionesEspecias
    SistemaPollos --> ArchivoAlmacenes
    SistemaPollos --> ArchivoVehiculos
    SistemaPollos --> ArchivoSucursales
    SistemaPollos --> ArchivoEspecias
    OpcionesAlmacenes --> Almacen
    Almacen "1" o-- "0..*" Articulo
    ArchivoAlmacenes ..> Almacen : carga y guarda
    ArchivoVehiculos ..> Vehiculo : carga y guarda
    ArchivoSucursales ..> Sucursal : carga y guarda
    ArchivoEspecias ..> VentaDiaria : carga y guarda
```

## Por qué estos patrones
Facade simplifica el acceso a los cuatro módulos. Factory Method aprovecha los tres tipos de vehículo ya existentes. No hace falta agregar alertas, copias de objetos ni nuevas funciones ajenas a la gestión para demostrar los patrones. Command y Strategy no se utilizan porque no aparecen en la lista indicada.
