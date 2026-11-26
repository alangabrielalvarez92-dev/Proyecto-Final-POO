# Los Pollos Hermanos — base para repartir el trabajo

Proyecto académico POO, Java 17, Maven, interfaz de consola. No requiere librerías externas en ejecución.
Esta entrega es un ESQUELETO: compila y permite navegar entre módulos, pero las operaciones de negocio y el guardado en archivos están pendientes. Los métodos pendientes lanzan `PendienteException`; no simulan éxito.

## Abrir en IntelliJ IDEA
1. Descomprime el ZIP.
2. Abre la carpeta `los-pollos-hermanos` como proyecto y reconoce/importa `pom.xml` como Maven si se solicita.
3. Selecciona un JDK 17 o superior; el proyecto compila para Java 17.
4. Abre `src/main/java/mx/unam/fi/pollos/app/Main.java` y ejecuta `Main.main`.
5. Prueba 1, 2, 3 y 0. El código `FR1NG` abre el módulo especial y no figura entre las opciones impresas.

Maven es la herramienta de organización y compilación, no un framework. IntelliJ puede resolver el plugin de compilación al importar; esa primera resolución requiere conexión. No se incluye Maven Wrapper.

## Estructura
- `app/`: arranque y conexión de módulos.
- `consola/`: entrada compartida y menú principal.
- `almacenes/`, `vehiculos/`, `sucursales/`, `especias/`: cada responsable desarrolla su modelo, servicio y submenú.
- `comun/`: excepciones y contrato opcional de repositorio.
- `persistencia/`: estrategia de almacenamiento, pendiente de integrar con servicios.
- `docs/REPARTO.md`: tareas, ramas, prioridades y criterios de aceptación.
- `docs/CONTRATOS.md`: reglas compartidas para evitar incompatibilidades.
- `docs/ARQUITECTURA.md`: relaciones y UML propuesto.
- `docs/manual/`: plantilla de manual con espacios para capturas reales.
- `docs/reporte/`: plantilla LaTeX del reporte obligatorio.
- `data/`: datos generados localmente; no subir datos de prueba personales.

## Incorporar a su repositorio existente
El repositorio aún no se proporcionó: no se clonó ni modificó ninguno.
Si está vacío, copia esta base dentro de tu clon local; conserva el `.git` que ya existe.
Si ya tiene código o un `pom.xml`, primero integra los archivos y resuelve diferencias; no lo sobrescribas con esta base.
Un integrante publica la base inicial y el resto crea sus ramas a partir de ese mismo commit. Ver `docs/REPARTO.md`.

## Estado real de los requisitos
- Incluidos: paquetes, campos privados, interfaces, clase abstracta Vehiculo, tres subclases, despacho polimórfico de menús, colección de comandos y excepciones propias.
- Command: menú principal despacha objetos ComandoMenu, ya conectado.
- Strategy: GestorDatos delega a EstrategiaPersistencia; memoria implementada, archivo e integración pendientes. El equipo debe terminar y demostrar su uso real para acreditar el segundo patrón.
- Pendientes: todas las funciones de gestión, validaciones de dominio, archivos, pruebas de negocio, manual con capturas, UML final, reporte .tex/.pdf y video de todos los integrantes.
- No se incluye GUI ni hilos. Los PDF no exigen GUI y los hilos son extra.

No entregar esta base como proyecto final terminado. Buscar `TODO` y revisar los criterios de aceptación.
