# Reparto provisional por módulos

Asignar nombres según el número de integrantes. Los módulos de almacenes, vehículos, sucursales y ESPECIAS están implementados; el trabajo restante se concentra en pruebas de integración y entregables.

| Bloque | Archivos | Trabajo |
|---|---|---|
| A: almacenes | src/opciones/OpcionesAlmacenes.java; modelos Almacen y Articulo | Altas, inventario, edición y búsqueda global. |
| B: vehículos | src/opciones/OpcionesVehiculos.java; src/fabricas/; modelos Vehiculo y sus subclases | Altas, consultas y edición; IDs únicos; polimorfismo. |
| C: sucursales | src/opciones/OpcionesSucursales.java; modelo Sucursal | Altas, consultas, edición, orden alfabético y suma de ingresos. |
| D: especias | src/opciones/OpcionesEspecias.java; modelo VentaDiaria | Kilos y ventas: registrar, ordenar, eliminar y sumar. |
| E: integración | src/Principal.java, src/sistema/, src/menus/, src/utilidades/, pom.xml | Lecturas, archivos, integración y comprobación de requisitos. |

Menus es compartido: coordinar sus cambios. No hay servicios ni persistencia genérica. Mantener Facade en SistemaPollos y Factory Method en las fábricas de vehículos; no se usan Command ni Strategy.

## Si son 3, 4 o 5 integrantes
- 3: persona 1 A; persona 2 B+C; persona 3 D+E. A y B apoyan pruebas y documentación; revisar carga de trabajo tras la primera integración.
- 4: persona 1 A; persona 2 B; persona 3 C+E; persona 4 D. Cada persona conecta y prueba los archivos de su módulo con el formato acordado.
- 5: un bloque por persona.
Cada integrante redacta su sección del reporte, sus conclusiones y manual, y prepara su intervención en video. No dejar toda la documentación al integrador.

## Orden de trabajo hasta la entrega del 29/11/2026
1. 26/11: abrir base, fijar Java 17, asignar responsables, acordar contratos y formato de archivo. Integrador publica base común. Cada quien crea su rama y prueba que compila.
2. 27/11: implementar lógica y submenús, primeras pruebas por módulo e integrar cambios pequeños. Persistencia debe estar disponible temprano.
3. 28/11: integrar módulos, probar guardado/reapertura, completar reporte y UML con implementación real; capturar manual y grabar video.
4. 29/11: verificar ZIP en una carpeta limpia y entregar antes de la hora que indique la plataforma (el PDF no especifica hora).

## Flujo Git
Después de recibir la base en main, cada responsable crea su rama, por ejemplo:
```
git switch main
git pull
git switch -c feature/almacenes
```
Antes de proponer integración: compilar, probar su módulo, revisar git diff y subir solo sus archivos. El integrador revisa los cambios antes de incorporarlos a main. Cada responsable sincroniza main periódicamente y resuelve conflictos de su módulo. No subir .idea, .iml, target ni out. Nunca reemplazar el repositorio completo con un ZIP sobre archivos existentes sin revisar diferencias.

## Pruebas de integración obligatorias
- Entrada inválida no cierra el programa; submenús regresan con 0; EOF permite salir.
- Cambios permanecen al cambiar de módulo y tras reiniciar.
- Archivo inexistente, corrupto y fallo de escritura tienen mensajes claros; no perder datos existentes.
- Se cumplen todos los casos de la tabla y las validaciones de CONTRATOS.md.
- FR1NG abre ESPECIAS; código incorrecto se rechaza. El código académico no constituye autenticación real ni cifrado.
- Demostrar Facade al entrar a los módulos y Factory Method al registrar los tres tipos de vehículo. Revisar por separado los demás requisitos del enunciado.

## Lista del ZIP final obligatorio
- Código fuente y configuración para compilar.
- Diseño y diagramas UML actualizados.
- Reporte LaTeX: .tex y PDF compilado, con objetivos, análisis de conceptos, desarrollo y conclusiones individuales.
- Manual con pasos de ejecución y capturas reales de los módulos completos.
- Video explicativo con todos los integrantes, según formato/tamaño admitido por la plataforma.
- Javadoc y bitácoras son opcionales según el PDF general.
