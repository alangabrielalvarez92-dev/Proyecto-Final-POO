package opciones;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;
import fabricas.FabricaVehiculo;
import fabricas.FabricaVehiculoCarga;
import fabricas.FabricaVehiculoEmpleados;
import fabricas.FabricaVehiculoPersonal;
import menus.Menus;
import modelos.Vehiculo;
import modelos.VehiculoCarga;
import modelos.VehiculoEmpleados;
import modelos.VehiculoPersonal;
import persistencia.ArchivoVehiculos;
import utilidades.Utilidades;

public class OpcionesVehiculos {
    public static void ejecutar(
            ArrayList<Vehiculo> vehiculos,
            Scanner entrada,
            ArchivoVehiculos archivoVehiculos) {
        int opcion;
        do {
            Menus.mostrarMenuVehiculos();
            opcion = entrada.hasNextLine() ? Utilidades.leerEntero(entrada) : 0;
            try {
                switch (opcion) {
                    case 1 -> registrarVehiculo(vehiculos, entrada, archivoVehiculos);
                    case 2 -> mostrarVehiculos(vehiculos);
                    case 3 -> consultarVehiculo(vehiculos, entrada);
                    case 4 -> actualizarVehiculo(vehiculos, entrada, archivoVehiculos);
                    case 0 -> System.out.println("Regresando...");
                    default -> System.out.println("Ingresa una opción válida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } while (opcion != 0);
    }

    public static void registrarVehiculo(
            ArrayList<Vehiculo> vehiculos,
            Scanner entrada,
            ArchivoVehiculos archivoVehiculos) {
        System.out.println("1. Carga\n2. Empleados\n3. Personal\n0. Cancelar");
        System.out.print("Selecciona el tipo: ");
        int tipo = Utilidades.leerEntero(entrada);
        FabricaVehiculo fabrica;
        switch (tipo) {
            case 1 -> fabrica = new FabricaVehiculoCarga();
            case 2 -> fabrica = new FabricaVehiculoEmpleados();
            case 3 -> fabrica = new FabricaVehiculoPersonal();
            case 0 -> {
                return;
            }
            default -> {
                System.out.println("Tipo inválido.");
                return;
            }
        }

        Vehiculo nuevo = fabrica.registrar(entrada);
        if (Utilidades.buscarIndice(vehiculos, nuevo.getId()) != -1) {
            System.out.println("Ya existe un vehículo con ese ID.");
            return;
        }

        vehiculos.add(nuevo);
        if (guardarCambios(vehiculos, archivoVehiculos)) {
            System.out.println("Vehículo registrado.");
        } else {
            vehiculos.remove(nuevo);
        }
    }

    public static void mostrarVehiculos(ArrayList<Vehiculo> vehiculos) {
        if (vehiculos.isEmpty()) {
            System.out.println("No hay vehículos registrados.");
            return;
        }
        for (Vehiculo vehiculo : vehiculos) {
            mostrarDatosVehiculo(vehiculo);
        }
    }

    public static void consultarVehiculo(ArrayList<Vehiculo> vehiculos, Scanner entrada) {
        Vehiculo vehiculo = seleccionarVehiculo(vehiculos, entrada);
        if (vehiculo != null) {
            mostrarDatosVehiculo(vehiculo);
        }
    }

    public static void actualizarVehiculo(
            ArrayList<Vehiculo> vehiculos,
            Scanner entrada,
            ArchivoVehiculos archivoVehiculos) {
        int indice = seleccionarIndiceVehiculo(vehiculos, entrada);
        if (indice == -1) {
            return;
        }

        Vehiculo anterior = vehiculos.get(indice);
        mostrarDatosVehiculo(anterior);
        mostrarOpcionesActualizacion(anterior);
        System.out.print("Opción: ");
        int opcion = Utilidades.leerEntero(entrada);
        if (opcion == 0) {
            System.out.println("Actualización cancelada.");
            return;
        }
        if (!opcionValida(anterior, opcion)) {
            System.out.println("Ingresa una opción válida.");
            return;
        }

        Vehiculo actualizado = crearVehiculoActualizado(anterior, opcion, entrada);
        if (!actualizado.getId().equalsIgnoreCase(anterior.getId())) {
            int indiceDuplicado = Utilidades.buscarIndice(vehiculos, actualizado.getId());
            if (indiceDuplicado != -1 && indiceDuplicado != indice) {
                System.out.println("Ya existe un vehículo con ese ID.");
                return;
            }
        }

        // Los vehículos son inmutables: se sustituye el objeto y se revierte si no se guarda.
        vehiculos.set(indice, actualizado);
        if (guardarCambios(vehiculos, archivoVehiculos)) {
            System.out.println("Vehículo actualizado.");
        } else {
            vehiculos.set(indice, anterior);
        }
    }

    private static Vehiculo seleccionarVehiculo(ArrayList<Vehiculo> vehiculos, Scanner entrada) {
        int indice = seleccionarIndiceVehiculo(vehiculos, entrada);
        return indice == -1 ? null : vehiculos.get(indice);
    }

    private static int seleccionarIndiceVehiculo(ArrayList<Vehiculo> vehiculos, Scanner entrada) {
        if (vehiculos.isEmpty()) {
            System.out.println("No hay vehículos registrados.");
            return -1;
        }

        System.out.print("ID del vehículo: ");
        String id = Utilidades.leerTexto(entrada);
        int indice = Utilidades.buscarIndice(vehiculos, id);
        if (indice == -1) {
            System.out.println("No se encontró un vehículo con ese ID.");
        }
        return indice;
    }

    private static void mostrarDatosVehiculo(Vehiculo vehiculo) {
        System.out.println("ID: " + vehiculo.getId()
                + " | Modelo: " + vehiculo.getModelo()
                + " | Tipo: " + vehiculo.getTipo()
                + " | Disponible: " + (vehiculo.isDisponible() ? "Sí" : "No")
                + " | " + vehiculo.getDetallesEspecificos());
    }

    private static void mostrarOpcionesActualizacion(Vehiculo vehiculo) {
        System.out.println("¿Qué dato deseas actualizar?");
        System.out.println("1. ID");
        System.out.println("2. Modelo");
        System.out.println("3. Disponibilidad");
        if (vehiculo instanceof VehiculoCarga) {
            System.out.println("4. Capacidad de carga");
            System.out.println("5. Permiso para México");
        } else if (vehiculo instanceof VehiculoEmpleados) {
            System.out.println("4. Asientos");
            System.out.println("5. Plazas de pie");
            System.out.println("6. Costo");
        } else if (vehiculo instanceof VehiculoPersonal) {
            System.out.println("4. Asientos");
            System.out.println("5. Costo");
            System.out.println("6. Velocidad máxima");
        }
        System.out.println("0. Cancelar");
    }

    private static boolean opcionValida(Vehiculo vehiculo, int opcion) {
        if (opcion >= 1 && opcion <= 3) {
            return true;
        }
        if (vehiculo instanceof VehiculoCarga) {
            return opcion == 4 || opcion == 5;
        }
        return opcion >= 4 && opcion <= 6;
    }

    private static Vehiculo crearVehiculoActualizado(
            Vehiculo actual,
            int opcion,
            Scanner entrada) {
        String id = actual.getId();
        String modelo = actual.getModelo();
        boolean disponible = actual.isDisponible();

        if (opcion == 1) {
            System.out.print("Nuevo ID: ");
            id = Utilidades.leerTexto(entrada);
        } else if (opcion == 2) {
            System.out.print("Nuevo modelo: ");
            modelo = Utilidades.leerTexto(entrada);
        } else if (opcion == 3) {
            System.out.print("¿Está disponible? (s/n): ");
            disponible = Utilidades.leerSiNo(entrada);
        }

        if (actual instanceof VehiculoCarga carga) {
            double capacidad = carga.getCapacidadKg();
            boolean permiso = carga.getPermisoMexico();
            if (opcion == 4) {
                System.out.print("Nueva capacidad en kg: ");
                capacidad = leerDecimalPositivo(entrada);
            } else if (opcion == 5) {
                System.out.print("¿Tiene permiso para México? (s/n): ");
                permiso = Utilidades.leerSiNo(entrada);
            }
            return new VehiculoCarga(id, modelo, disponible, capacidad, permiso);
        }

        if (actual instanceof VehiculoEmpleados empleados) {
            int asientos = empleados.getAsientos();
            int plazas = empleados.getPlazasDePie();
            BigDecimal costo = empleados.getCosto();
            if (opcion == 4) {
                System.out.print("Nuevos asientos: ");
                asientos = leerEnteroNoNegativo(entrada);
            } else if (opcion == 5) {
                System.out.print("Nuevas plazas de pie: ");
                plazas = leerEnteroNoNegativo(entrada);
            } else if (opcion == 6) {
                System.out.print("Nuevo costo: ");
                costo = leerCosto(entrada);
            }
            return new VehiculoEmpleados(id, modelo, disponible, asientos, plazas, costo);
        }

        VehiculoPersonal personal = (VehiculoPersonal) actual;
        int asientos = personal.getAsientos();
        BigDecimal costo = personal.getCosto();
        double velocidad = personal.getVelocidadMaximaKmh();
        if (opcion == 4) {
            System.out.print("Nuevos asientos (1 a 4): ");
            asientos = leerEnteroEnRango(entrada, 1, 4);
        } else if (opcion == 5) {
            System.out.print("Nuevo costo: ");
            costo = leerCosto(entrada);
        } else if (opcion == 6) {
            System.out.print("Nueva velocidad máxima en km/h: ");
            velocidad = leerDecimalPositivo(entrada);
        }
        return new VehiculoPersonal(id, modelo, disponible, asientos, costo, velocidad);
    }

    private static int leerEnteroNoNegativo(Scanner entrada) {
        while (true) {
            int valor = Utilidades.leerEntero(entrada);
            if (valor >= 0) {
                return valor;
            }
            System.out.print("El valor no puede ser negativo. Intenta de nuevo: ");
        }
    }

    private static int leerEnteroEnRango(Scanner entrada, int minimo, int maximo) {
        while (true) {
            int valor = Utilidades.leerEntero(entrada);
            if (valor >= minimo && valor <= maximo) {
                return valor;
            }
            System.out.print("Ingresa un valor entre " + minimo + " y " + maximo + ": ");
        }
    }

    private static double leerDecimalPositivo(Scanner entrada) {
        while (true) {
            double valor = Utilidades.leerDecimal(entrada);
            if (valor > 0) {
                return valor;
            }
            System.out.print("El valor debe ser mayor que cero. Intenta de nuevo: ");
        }
    }

    private static BigDecimal leerCosto(Scanner entrada) {
        while (true) {
            BigDecimal costo = Utilidades.leerDinero(entrada);
            if (costo.signum() >= 0) {
                return costo;
            }
            System.out.print("El costo no puede ser negativo. Intenta de nuevo: ");
        }
    }

    private static boolean guardarCambios(
            ArrayList<Vehiculo> vehiculos,
            ArchivoVehiculos archivoVehiculos) {
        try {
            archivoVehiculos.guardar(vehiculos);
            return true;
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("No se guardaron los cambios: " + e.getMessage());
            return false;
        }
    }
}
