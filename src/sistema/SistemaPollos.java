package sistema;

import java.util.ArrayList;
import java.util.Scanner;
import modelos.Almacen;
import modelos.Sucursal;
import modelos.Vehiculo;
import opciones.OpcionesAlmacenes;
import opciones.OpcionesEspecias;
import opciones.OpcionesSucursales;
import opciones.OpcionesVehiculos;

public class SistemaPollos {
    private final ArrayList<Almacen> almacenes = new ArrayList<>();
    private final ArrayList<Vehiculo> vehiculos = new ArrayList<>();
    private final ArrayList<Sucursal> sucursales = new ArrayList<>();
    private final OpcionesEspecias especias = new OpcionesEspecias();

    public void abrirAlmacenes(Scanner entrada) {
        OpcionesAlmacenes.ejecutar(almacenes, entrada);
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
