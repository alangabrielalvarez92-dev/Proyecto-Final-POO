package sistema;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;
import modelos.Almacen;
import modelos.Sucursal;
import modelos.Vehiculo;
import opciones.OpcionesAlmacenes;
import opciones.OpcionesEspecias;
import opciones.OpcionesSucursales;
import opciones.OpcionesVehiculos;
import persistencia.ArchivoAlmacenes;

public class SistemaPollos {
    private final ArrayList<Almacen> almacenes = new ArrayList<>();
    private final ArrayList<Vehiculo> vehiculos = new ArrayList<>();
    private final ArrayList<Sucursal> sucursales = new ArrayList<>();
    private final OpcionesEspecias especias = new OpcionesEspecias();
    private final ArchivoAlmacenes archivoAlmacenes =
            new ArchivoAlmacenes(Paths.get("data", "almacenes.properties"));
    private boolean almacenesDisponibles = true;

    public SistemaPollos() {
        try {
            almacenes.addAll(archivoAlmacenes.cargar());
        } catch (IOException | IllegalArgumentException e) {
            almacenesDisponibles = false;
            System.out.println("No se pudo cargar el archivo de almacenes: " + e.getMessage());
            System.out.println("El archivo se conservará para evitar perder o sobrescribir datos.");
        }
    }

    public void abrirAlmacenes(Scanner entrada) {
        if (!almacenesDisponibles) {
            System.out.println("El módulo de almacenes está bloqueado hasta corregir el archivo de datos.");
            return;
        }
        OpcionesAlmacenes.ejecutar(almacenes, entrada, archivoAlmacenes);
    }

    public void abrirVehiculos(Scanner entrada) {
        OpcionesVehiculos.ejecutar(vehiculos, entrada);
    }

    public void abrirSucursales(Scanner entrada) {
        OpcionesSucursales.ejecutar(sucursales, entrada);
    }

    public void abrirEspecias(Scanner entrada) {
        especias.ejecutar(entrada);
    }
}
