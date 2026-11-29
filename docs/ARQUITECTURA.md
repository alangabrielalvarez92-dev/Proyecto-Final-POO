# Diseño: Facade y Factory Method

Se eligieron dos patrones de la lista vista en clase: Facade y Factory (variante Factory Method). Se conserva el estilo de SpotiFI y la veterinaria: Principal, Menus, Opciones..., modelos y ArrayList; lectura con try/catch sencillo.

## Facade: SistemaPollos
Problema: Principal tendría que crear y compartir todas las listas y conocer los parámetros de cada módulo.
Solución: SistemaPollos conserva las colecciones y el objeto de especias, y ofrece abrirAlmacenes, abrirVehiculos, abrirSucursales y abrirEspecias. Principal solo crea la fachada y llama al método seleccionado. Las clases Opciones... siguen encargándose de sus submenús.

No se crean interfaces ni servicios para cada módulo. La fachada es una sola clase que coordina subsistemas con una interfaz pequeña. Las listas sobreviven al salir y volver a entrar a un módulo.

```mermaid
classDiagram
    Principal --> SistemaPollos
    SistemaPollos --> OpcionesAlmacenes
    SistemaPollos --> OpcionesVehiculos
    SistemaPollos --> OpcionesSucursales
    SistemaPollos --> OpcionesEspecias
    SistemaPollos --> ArchivoAlmacenes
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
6. Salir del módulo y volver a entrar conserva los vehículos en memoria.

## Alcance actual
Implementados y conectados: los dos patrones, submenús, registro y listado general de vehículos, lectura y validaciones utilizadas por ese registro. Disponibilidad se captura con s/n; se rechazan campos vacíos, IDs repetidos y números inválidos o fuera del rango acordado.
El módulo de almacenes ya permite registrar y listar almacenes, agregar y consultar artículos, editar sus datos y buscarlos globalmente por nombre parcial. Los registros se cargan al iniciar y se guardan en `data/almacenes.properties`; si el archivo es inválido, se informa y se bloquea el módulo para no sobrescribirlo.

Pendientes: consulta detallada y edición de vehículos, operaciones de sucursales/especias, persistencia de los demás módulos, manual completo, reporte y video. No se afirma cumplimiento de todos los requisitos del proyecto final.

## Modelo de almacenes e inventario
`OpcionesAlmacenes` coordina las operaciones solicitadas por consola. `Almacen` mantiene su lista de `Articulo`, y `ArchivoAlmacenes` se encarga de cargar y guardar esa información sin mezclar el formato de archivo con los menús.

```mermaid
classDiagram
    SistemaPollos --> OpcionesAlmacenes
    SistemaPollos --> ArchivoAlmacenes
    OpcionesAlmacenes --> Almacen
    Almacen "1" o-- "0..*" Articulo
    ArchivoAlmacenes ..> Almacen : carga y guarda
```

## Por qué estos patrones
Facade simplifica el acceso a los cuatro módulos. Factory Method aprovecha los tres tipos de vehículo ya existentes. No hace falta agregar alertas, copias de objetos ni nuevas funciones ajenas a la gestión para demostrar los patrones. Command y Strategy no se utilizan porque no aparecen en la lista indicada.
