package opciones;

import java.util.ArrayList;
import java.util.Scanner;
import modelos.Sucursal;
import menus.Menus;
import utilidades.Utilidades;

public class OpcionesSucursales {
    public static void ejecutar(ArrayList<Sucursal> sucursales, Scanner entrada) {
        int opcion;

        do {
            Menus.mostrarMenuSucursales();
            opcion = entrada.hasNextLine() ? Utilidades.leerEntero(entrada) : 0;
            switch (opcion) {
                case 1 -> registrarSucursal(sucursales, entrada);
                case 2 -> consultarSucursal(sucursales, entrada);
                case 3 -> mostrarSucursales(sucursales, entrada);
                case 4 -> sumarIngresos(sucursales, entrada);
                case 5 -> actualizarSucursal(sucursales, entrada);
                case 0 -> System.out.println("Regresando...");
                default -> System.out.println("Ingresa una opción válida.");
            }
        } while (opcion != 0);
    }

    public static void registrarSucursal(ArrayList<Sucursal> sucursales, Scanner entrada) {
        System.out.println("Pendiente: registrar sucursal.");
    }

    public static void consultarSucursal(ArrayList<Sucursal> sucursales, Scanner entrada) {
        System.out.println("Pendiente: consultar sucursal.");
    }

    public static void mostrarSucursales(ArrayList<Sucursal> sucursales, Scanner entrada) {
        System.out.println("Pendiente: mostrar sucursales en orden alfabético.");
    }

    public static void sumarIngresos(ArrayList<Sucursal> sucursales, Scanner entrada) {
        System.out.println("Pendiente: sumar ingresos.");
    }

    public static void actualizarSucursal(ArrayList<Sucursal> sucursales, Scanner entrada) {
        System.out.println("Pendiente: actualizar sucursal.");
    }
}
