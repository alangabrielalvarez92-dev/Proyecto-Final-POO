package opciones;

import java.util.ArrayList;
import java.util.Scanner;
import modelos.VentaDiaria;
import menus.Menus;
import utilidades.Utilidades;

public class OpcionesEspecias {
    private double kilogramos;
    private final ArrayList<VentaDiaria> ventas = new ArrayList<>();

    public void ejecutar(Scanner entrada) {
        int opcion;

        do {
            Menus.mostrarMenuEspecias();
            opcion = entrada.hasNextLine() ? Utilidades.leerEntero(entrada) : 0;
            switch (opcion) {
                case 1 -> consultarKilogramos(entrada);
                case 2 -> actualizarKilogramos(entrada);
                case 3 -> registrarVenta(entrada);
                case 4 -> mostrarVentas(entrada);
                case 5 -> eliminarVenta(entrada);
                case 6 -> sumarGanancias(entrada);
                case 0 -> System.out.println("Regresando...");
                default -> System.out.println("Ingresa una opción válida.");
            }
        } while (opcion != 0);
    }

    public void consultarKilogramos(Scanner entrada) {
        System.out.println("Pendiente: consultar kilogramos.");
    }

    public void actualizarKilogramos(Scanner entrada) {
        System.out.println("Pendiente: actualizar kilogramos.");
    }

    public void registrarVenta(Scanner entrada) {
        System.out.println("Pendiente: registrar venta.");
    }

    public void mostrarVentas(Scanner entrada) {
        System.out.println("Pendiente: mostrar ventas recientes.");
    }

    public void eliminarVenta(Scanner entrada) {
        System.out.println("Pendiente: eliminar venta.");
    }

    public void sumarGanancias(Scanner entrada) {
        System.out.println("Pendiente: sumar ganancias.");
    }
}
