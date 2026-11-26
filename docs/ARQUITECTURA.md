# Diseño inicial (actualizar al completar)

Flujo: Main construye servicios y menús. MenuPrincipal selecciona ComandoMenu. Cada submenú usa su Servicio; este valida y opera sobre colecciones. Persistencia se conectará a los servicios mediante GestorDatos.

## Menús: Command
```mermaid
classDiagram
    class ComandoMenu {
        <<interface>>
        +titulo() String
        +ejecutar() void
    }
    MenuPrincipal o-- ComandoMenu
    ComandoMenu <|.. MenuAlmacenes
    ComandoMenu <|.. MenuVehiculos
    ComandoMenu <|.. MenuSucursales
    ComandoMenu <|.. MenuEspecias
    MenuAlmacenes --> ServicioAlmacenes
    MenuVehiculos --> ServicioVehiculos
    MenuSucursales --> ServicioSucursales
    MenuEspecias --> ServicioEspecias
```
## Vehículos: herencia y polimorfismo
```mermaid
classDiagram
    class Vehiculo {
        <<abstract>>
        -String id
        -String modelo
        -boolean disponible
        +getTipo() String
    }
    Vehiculo <|-- VehiculoEmpleados
    Vehiculo <|-- VehiculoPersonal
    Vehiculo <|-- VehiculoCarga
    ServicioVehiculos --> Vehiculo
```
## Persistencia: Strategy (integración pendiente)
```mermaid
classDiagram
    class EstrategiaPersistencia {
        <<interface>>
        +guardar(datos)
        +cargar()
    }
    GestorDatos --> EstrategiaPersistencia
    EstrategiaPersistencia <|.. PersistenciaMemoria
    EstrategiaPersistencia <|.. PersistenciaArchivo
```
## Colecciones previstas, aún por implementar
- Almacenes: Map de ID a Almacen, y Map de ID de almacén a Map de nombre normalizado a Articulo.
- Vehículos: Map de ID a Vehiculo; recorrer y llamar getTipo demuestra despacho dinámico.
- Sucursales: Map de zona normalizada a Sucursal, ordenamiento al consultar.
- ESPECIAS: TreeMap de LocalDate a VentaDiaria y consulta descendingMap; kilos en estado independiente.

Los diagramas representan la base y su intención; completar atributos, métodos, relaciones de inventario y estados de archivo para la entrega final. Exportarlos a un formato visible si el visor del profesor no admite Mermaid.
