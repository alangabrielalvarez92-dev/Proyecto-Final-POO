package opciones;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
import java.util.Scanner;
import menus.Menus;
import modelos.Sucursal;
import persistencia.ArchivoSucursales;
import utilidades.Utilidades;

public class OpcionesSucursales {
    public static void ejecutar(
            ArrayList<Sucursal> sucursales,
            Scanner entrada,
            ArchivoSucursales archivoSucursales) {
        int opcion;
        do {
            Menus.mostrarMenuSucursales();
            opcion = entrada.hasNextLine() ? Utilidades.leerEntero(entrada) : 0;
            try {
                switch (opcion) {
                    case 1 -> registrarSucursal(sucursales, entrada, archivoSucursales);
                    case 2 -> consultarSucursal(sucursales, entrada);
                    case 3 -> mostrarSucursales(sucursales);
                    case 4 -> sumarIngresos(sucursales);
                    case 5 -> actualizarSucursal(sucursales, entrada, archivoSucursales);
                    case 0 -> System.out.println("Regresando...");
                    default -> System.out.println("Ingresa una opción válida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } while (opcion != 0);
    }

    public static void registrarSucursal(
            ArrayList<Sucursal> sucursales,
            Scanner entrada,
            ArchivoSucursales archivoSucursales) {
        System.out.print("Nombre de la zona: ");
        String zona = Utilidades.leerTexto(entrada);
        if (Utilidades.buscarIndice(sucursales, zona) != -1) {
            System.out.println("Ya existe una sucursal registrada en esa zona.");
            return;
        }

        System.out.print("Cantidad de empleados: ");
        int empleados = leerEnteroNoNegativo(entrada);
        System.out.print("Tamaño del local en m2: ");
        double superficie = leerSuperficie(entrada);
        System.out.print("Ingresos del último mes (pueden ser negativos): ");
        BigDecimal ingresos = Utilidades.leerDinero(entrada);

        Sucursal nueva = new Sucursal(zona, empleados, superficie, ingresos);
        sucursales.add(nueva);
        if (guardarCambios(sucursales, archivoSucursales)) {
            System.out.println("Sucursal registrada.");
        } else {
            sucursales.remove(nueva);
        }
    }

    public static void consultarSucursal(ArrayList<Sucursal> sucursales, Scanner entrada) {
        int indice = seleccionarIndice(sucursales, entrada);
        if (indice != -1) {
            mostrarDatosSucursal(sucursales.get(indice));
        }
    }

    public static void mostrarSucursales(ArrayList<Sucursal> sucursales) {
        if (sucursales.isEmpty()) {
            System.out.println("No hay sucursales registradas.");
            return;
        }

        ArrayList<Sucursal> ordenadas = new ArrayList<>(sucursales);
        ordenadas.sort(Comparator.comparing(sucursal -> sucursal.getZona().toLowerCase(Locale.ROOT)));
        System.out.println("\n===== SUCURSALES POR ZONA =====");
        for (Sucursal sucursal : ordenadas) {
            mostrarDatosSucursal(sucursal);
        }
    }

    public static void sumarIngresos(ArrayList<Sucursal> sucursales) {
        BigDecimal total = BigDecimal.ZERO;
        for (Sucursal sucursal : sucursales) {
            total = total.add(sucursal.getIngresosUltimoMes());
        }
        System.out.println("Ingresos netos del último mes: $" + formatearDinero(total));
    }

    public static void actualizarSucursal(
            ArrayList<Sucursal> sucursales,
            Scanner entrada,
            ArchivoSucursales archivoSucursales) {
        int indice = seleccionarIndice(sucursales, entrada);
        if (indice == -1) {
            return;
        }

        Sucursal anterior = sucursales.get(indice);
        mostrarDatosSucursal(anterior);
        System.out.println("¿Qué dato deseas actualizar?");
        System.out.println("1. Zona");
        System.out.println("2. Cantidad de empleados");
        System.out.println("3. Superficie");
        System.out.println("4. Ingresos del último mes");
        System.out.println("5. Todos los datos");
        System.out.println("0. Cancelar");
        System.out.print("Opción: ");
        int opcion = Utilidades.leerEntero(entrada);
        if (opcion == 0) {
            System.out.println("Actualización cancelada.");
            return;
        }
        if (opcion < 1 || opcion > 5) {
            System.out.println("Ingresa una opción válida.");
            return;
        }

        Sucursal actualizada = crearSucursalActualizada(anterior, opcion, entrada);
        if (!actualizada.getZona().equalsIgnoreCase(anterior.getZona())) {
            int duplicada = Utilidades.buscarIndice(sucursales, actualizada.getZona());
            if (duplicada != -1 && duplicada != indice) {
                System.out.println("Ya existe una sucursal registrada en esa zona.");
                return;
            }
        }

        sucursales.set(indice, actualizada);
        if (guardarCambios(sucursales, archivoSucursales)) {
            System.out.println("Sucursal actualizada.");
        } else {
            sucursales.set(indice, anterior);
        }
    }

    private static Sucursal crearSucursalActualizada(
            Sucursal anterior,
            int opcion,
            Scanner entrada) {
        String zona = anterior.getZona();
        int empleados = anterior.getEmpleados();
        double superficie = anterior.getSuperficieM2();
        BigDecimal ingresos = anterior.getIngresosUltimoMes();

        if (opcion == 1 || opcion == 5) {
            System.out.print("Nueva zona: ");
            zona = Utilidades.leerTexto(entrada);
        }
        if (opcion == 2 || opcion == 5) {
            System.out.print("Nueva cantidad de empleados: ");
            empleados = leerEnteroNoNegativo(entrada);
        }
        if (opcion == 3 || opcion == 5) {
            System.out.print("Nueva superficie en m2: ");
            superficie = leerSuperficie(entrada);
        }
        if (opcion == 4 || opcion == 5) {
            System.out.print("Nuevos ingresos del último mes: ");
            ingresos = Utilidades.leerDinero(entrada);
        }
        return new Sucursal(zona, empleados, superficie, ingresos);
    }

    private static int seleccionarIndice(ArrayList<Sucursal> sucursales, Scanner entrada) {
        if (sucursales.isEmpty()) {
            System.out.println("No hay sucursales registradas.");
            return -1;
        }
        System.out.print("Nombre de la zona: ");
        String zona = Utilidades.leerTexto(entrada);
        int indice = Utilidades.buscarIndice(sucursales, zona);
        if (indice == -1) {
            System.out.println("No se encontró una sucursal en esa zona.");
        }
        return indice;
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

    private static double leerSuperficie(Scanner entrada) {
        while (true) {
            double valor = Utilidades.leerDecimal(entrada);
            if (valor > 0) {
                return valor;
            }
            System.out.print("La superficie debe ser mayor que cero. Intenta de nuevo: ");
        }
    }

    private static void mostrarDatosSucursal(Sucursal sucursal) {
        System.out.println("Zona: " + sucursal.getZona()
                + " | Empleados: " + sucursal.getEmpleados()
                + " | Superficie: " + sucursal.getSuperficieM2() + " m2"
                + " | Ingresos último mes: $" + formatearDinero(sucursal.getIngresosUltimoMes()));
    }

    private static String formatearDinero(BigDecimal importe) {
        return importe.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    private static boolean guardarCambios(
            ArrayList<Sucursal> sucursales,
            ArchivoSucursales archivoSucursales) {
        try {
            archivoSucursales.guardar(sucursales);
            return true;
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("No se guardaron los cambios: " + e.getMessage());
            return false;
        }
    }
}
