package opciones;

import java.util.ArrayList;
import java.util.Scanner;
import modelos.Vehiculo;
import menus.Menus;
import fabricas.FabricaVehiculo;
import fabricas.FabricaVehiculoCarga;
import fabricas.FabricaVehiculoEmpleados;
import fabricas.FabricaVehiculoPersonal;
import utilidades.Utilidades;

public class OpcionesVehiculos {
    public static void ejecutar(ArrayList<Vehiculo> vehiculos, Scanner entrada) {
        int opcion;

        do {
            Menus.mostrarMenuVehiculos();
            opcion = entrada.hasNextLine() ? Utilidades.leerEntero(entrada) : 0;
            switch (opcion) {
                case 1 -> registrarVehiculo(vehiculos, entrada);
                case 2 -> mostrarVehiculos(vehiculos, entrada);
                case 3 -> consultarVehiculo(vehiculos, entrada);
                case 4 -> actualizarVehiculo(vehiculos, entrada);
                case 0 -> System.out.println("Regresando...");
                default -> System.out.println("Ingresa una opción válida.");
            }
        } while (opcion != 0);
    }

    public static void registrarVehiculo(ArrayList<Vehiculo> vehiculos, Scanner entrada) {
        System.out.println("1. Carga\n2. Empleados\n3. Personal\n0. Cancelar");
        System.out.print("Selecciona el tipo: ");
        int tipo = Utilidades.leerEntero(entrada);
        FabricaVehiculo fabrica;
        switch (tipo) {
            case 1 -> fabrica = new FabricaVehiculoCarga();
            case 2 -> fabrica = new FabricaVehiculoEmpleados();
            case 3 -> fabrica = new FabricaVehiculoPersonal();
            case 0 -> { return; }
            default -> {
                System.out.println("Tipo inválido.");
                return;
            }
        }

        try {
            Vehiculo nuevo = fabrica.registrar(entrada);
            for (Vehiculo vehiculo : vehiculos) {
                if (vehiculo.getId().equalsIgnoreCase(nuevo.getId())) {
                    System.out.println("Ya existe un vehículo con ese ID.");
                    return;
                }
            }
            vehiculos.add(nuevo);
            System.out.println("Vehículo registrado.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void mostrarVehiculos(ArrayList<Vehiculo> vehiculos, Scanner entrada) {
        if (vehiculos.isEmpty()) {
            System.out.println("No hay vehículos registrados.");
            return;
        }
        for (Vehiculo vehiculo : vehiculos) {
            System.out.println("ID: " + vehiculo.getId()
                    + " | Modelo: " + vehiculo.getModelo()
                    + " | Tipo: " + vehiculo.getTipo()
                    + " | Disponible: " + (vehiculo.isDisponible() ? "Sí" : "No"));
        }
    }

    public static void consultarVehiculo(ArrayList<Vehiculo> vehiculos, Scanner entrada) {
        System.out.println("Pendiente: consultar vehículo.");
    }

    public static void actualizarVehiculo(ArrayList<Vehiculo> vehiculos, Scanner entrada) {
        System.out.println("Pendiente: actualizar vehículo.");
    }
}
