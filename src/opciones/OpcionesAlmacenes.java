package opciones;

import java.util.ArrayList;
import java.util.Scanner;
import modelos.Almacen;
import menus.Menus;
import utilidades.Utilidades;

public class OpcionesAlmacenes {
    public static void ejecutar(ArrayList<Almacen> almacenes, Scanner entrada) {
        int opcion;

        do {
            Menus.mostrarMenuAlmacenes();
            opcion = entrada.hasNextLine() ? Utilidades.leerEntero(entrada) : 0;
            switch (opcion) {
                case 1 -> registrarAlmacen(almacenes, entrada);
                case 2 -> mostrarAlmacenes(almacenes, entrada);
                case 3 -> registrarArticulo(almacenes, entrada);
                case 4 -> consultarInventario(almacenes, entrada);
                case 5 -> actualizarArticulo(almacenes, entrada);
                case 6 -> buscarArticulo(almacenes, entrada);
                case 0 -> System.out.println("Regresando...");
                default -> System.out.println("Ingresa una opción válida.");
            }
        } while (opcion != 0);
    }

    public static void registrarAlmacen(ArrayList<Almacen> almacenes, Scanner entrada) {
        System.out.println("Pendiente: registrar almacén.");
    }

    public static void mostrarAlmacenes(ArrayList<Almacen> almacenes, Scanner entrada) {
        System.out.println("Pendiente: mostrar almacenes.");
    }

    public static void registrarArticulo(ArrayList<Almacen> almacenes, Scanner entrada) {
        System.out.println("Pendiente: registrar artículo.");
    }

    public static void consultarInventario(ArrayList<Almacen> almacenes, Scanner entrada) {
        System.out.println("Pendiente: consultar inventario.");
    }

    public static void actualizarArticulo(ArrayList<Almacen> almacenes, Scanner entrada) {
        System.out.println("Pendiente: actualizar artículo.");
    }

    public static void buscarArticulo(ArrayList<Almacen> almacenes, Scanner entrada) {
        System.out.println("Pendiente: buscar artículo en todos los almacenes.");
    }
}
