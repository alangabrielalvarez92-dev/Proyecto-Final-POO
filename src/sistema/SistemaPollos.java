package sistema;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import modelos.Almacen;
import modelos.EstadoEspecias;
import modelos.Sucursal;
import modelos.Vehiculo;
import opciones.OpcionesAlmacenes;
import opciones.OpcionesEspecias;
import opciones.OpcionesSucursales;
import opciones.OpcionesVehiculos;
import persistencia.ArchivoAlmacenes;
import persistencia.ArchivoEspecias;
import persistencia.ArchivoSucursales;
import persistencia.ArchivoVehiculos;

public class SistemaPollos {
    private final ArrayList<Almacen> almacenes = new ArrayList<>();
    private final ArrayList<Vehiculo> vehiculos = new ArrayList<>();
    private final ArrayList<Sucursal> sucursales = new ArrayList<>();
    private final ArchivoAlmacenes archivoAlmacenes =
            new ArchivoAlmacenes(Paths.get("data", "almacenes.properties"));
    private final ArchivoVehiculos archivoVehiculos =
            new ArchivoVehiculos(Paths.get("data", "vehiculos.properties"));
    private final ArchivoSucursales archivoSucursales =
            new ArchivoSucursales(Paths.get("data", "sucursales.properties"));
    private final ArchivoEspecias archivoEspecias =
            new ArchivoEspecias(Paths.get("data", "especias.properties"));
    private final OpcionesEspecias especias;
    private boolean almacenesDisponibles = true;
    private boolean vehiculosDisponibles = true;
    private boolean sucursalesDisponibles = true;
    private boolean especiasDisponibles = true;

    public SistemaPollos() {
        try {
            almacenes.addAll(archivoAlmacenes.cargar());
        } catch (IOException | IllegalArgumentException e) {
            almacenesDisponibles = false;
            System.out.println("No se pudo cargar el archivo de almacenes: " + e.getMessage());
            System.out.println("El archivo se conservará para evitar perder o sobrescribir datos.");
        }

        try {
            vehiculos.addAll(archivoVehiculos.cargar());
        } catch (IOException | IllegalArgumentException e) {
            vehiculosDisponibles = false;
            informarArchivoInvalido("vehículos", e);
        }

        try {
            sucursales.addAll(archivoSucursales.cargar());
        } catch (IOException | IllegalArgumentException e) {
            sucursalesDisponibles = false;
            informarArchivoInvalido("sucursales", e);
        }

        EstadoEspecias estadoEspecias = new EstadoEspecias(0, List.of());
        try {
            estadoEspecias = archivoEspecias.cargar();
        } catch (IOException | IllegalArgumentException e) {
            especiasDisponibles = false;
            informarArchivoInvalido("ESPECIAS", e);
        }
        especias = new OpcionesEspecias(archivoEspecias, estadoEspecias);
    }

    public void abrirAlmacenes(Scanner entrada) {
        if (!almacenesDisponibles) {
            System.out.println("El módulo de almacenes está bloqueado hasta corregir el archivo de datos.");
            return;
        }
        OpcionesAlmacenes.ejecutar(almacenes, entrada, archivoAlmacenes);
    }

    public void abrirVehiculos(Scanner entrada) {
        if (!vehiculosDisponibles) {
            informarModuloBloqueado("vehículos");
            return;
        }
        OpcionesVehiculos.ejecutar(vehiculos, entrada, archivoVehiculos);
    }

    public void abrirSucursales(Scanner entrada) {
        if (!sucursalesDisponibles) {
            informarModuloBloqueado("sucursales");
            return;
        }
        OpcionesSucursales.ejecutar(sucursales, entrada, archivoSucursales);
    }

    public void abrirEspecias(Scanner entrada) {
        if (!especiasDisponibles) {
            informarModuloBloqueado("ESPECIAS");
            return;
        }
        especias.ejecutar(entrada);
    }

    private void informarArchivoInvalido(String modulo, Exception error) {
        System.out.println("No se pudo cargar el archivo de " + modulo + ": " + error.getMessage());
        System.out.println("El archivo se conservará para evitar perder o sobrescribir datos.");
    }

    private void informarModuloBloqueado(String modulo) {
        System.out.println("El módulo de " + modulo + " está bloqueado hasta corregir su archivo de datos.");
    }
}
