package opciones;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;
import menus.Menus;
import modelos.Almacen;
import modelos.Articulo;
import persistencia.ArchivoAlmacenes;
import utilidades.Utilidades;

public class OpcionesAlmacenes {
    public static void ejecutar(
            ArrayList<Almacen> almacenes,
            Scanner entrada,
            ArchivoAlmacenes archivoAlmacenes) {
        int opcion;

        do {
            Menus.mostrarMenuAlmacenes();
            opcion = entrada.hasNextLine() ? Utilidades.leerEntero(entrada) : 0;
            try {
                switch (opcion) {
                    case 1 -> registrarAlmacen(almacenes, entrada, archivoAlmacenes);
                    case 2 -> mostrarAlmacenes(almacenes);
                    case 3 -> registrarArticulo(almacenes, entrada, archivoAlmacenes);
                    case 4 -> consultarInventario(almacenes, entrada);
                    case 5 -> actualizarArticulo(almacenes, entrada, archivoAlmacenes);
                    case 6 -> buscarArticulo(almacenes, entrada);
                    case 0 -> System.out.println("Regresando...");
                    default -> System.out.println("Ingresa una opción válida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } while (opcion != 0);
    }

    public static void registrarAlmacen(
            ArrayList<Almacen> almacenes,
            Scanner entrada,
            ArchivoAlmacenes archivoAlmacenes) {
        System.out.print("ID del almacén: ");
        String id = Utilidades.leerTexto(entrada);
        if (buscarAlmacen(almacenes, id) != null) {
            System.out.println("Ya existe un almacén con ese ID.");
            return;
        }

        System.out.print("Ubicación: ");
        String ubicacion = Utilidades.leerTexto(entrada);
        Almacen nuevo = new Almacen(id, ubicacion);
        almacenes.add(nuevo);

        if (guardarCambios(almacenes, archivoAlmacenes)) {
            System.out.println("Almacén registrado.");
        } else {
            almacenes.remove(nuevo);
        }
    }

    public static void mostrarAlmacenes(ArrayList<Almacen> almacenes) {
        if (almacenes.isEmpty()) {
            System.out.println("No hay almacenes registrados.");
            return;
        }

        System.out.println("\n===== ALMACENES REGISTRADOS =====");
        for (Almacen almacen : almacenes) {
            System.out.println("ID: " + almacen.getId()
                    + " | Ubicación: " + almacen.getUbicacion()
                    + " | Artículos: " + almacen.getArticulos().size());
        }
    }

    public static void registrarArticulo(
            ArrayList<Almacen> almacenes,
            Scanner entrada,
            ArchivoAlmacenes archivoAlmacenes) {
        Almacen almacen = seleccionarAlmacen(almacenes, entrada);
        if (almacen == null) {
            return;
        }

        System.out.print("Nombre del artículo: ");
        String nombre = Utilidades.leerTexto(entrada);
        if (buscarArticulo(almacen, nombre) != -1) {
            System.out.println("Ya existe un artículo con ese nombre en este almacén.");
            return;
        }

        System.out.print("Descripción: ");
        String descripcion = Utilidades.leerTexto(entrada);
        System.out.print("Cantidad: ");
        int cantidad = leerCantidad(entrada);
        System.out.print("Peso del artículo en kg: ");
        double pesoKg = leerPeso(entrada);

        Articulo nuevo = new Articulo(nombre, descripcion, cantidad, pesoKg);
        almacen.getArticulos().add(nuevo);
        if (guardarCambios(almacenes, archivoAlmacenes)) {
            System.out.println("Artículo registrado en el almacén " + almacen.getId() + ".");
        } else {
            almacen.getArticulos().remove(nuevo);
        }
    }

    public static void consultarInventario(ArrayList<Almacen> almacenes, Scanner entrada) {
        Almacen almacen = seleccionarAlmacen(almacenes, entrada);
        if (almacen == null) {
            return;
        }

        if (almacen.getArticulos().isEmpty()) {
            System.out.println("El almacén " + almacen.getId() + " no tiene artículos registrados.");
            return;
        }

        System.out.println("\n===== INVENTARIO: " + almacen.getUbicacion() + " =====");
        for (Articulo articulo : almacen.getArticulos()) {
            mostrarArticulo(articulo);
        }
    }

    public static void actualizarArticulo(
            ArrayList<Almacen> almacenes,
            Scanner entrada,
            ArchivoAlmacenes archivoAlmacenes) {
        Almacen almacen = seleccionarAlmacen(almacenes, entrada);
        if (almacen == null) {
            return;
        }

        System.out.print("Nombre actual del artículo: ");
        String nombreActual = Utilidades.leerTexto(entrada);
        int indice = buscarArticulo(almacen, nombreActual);
        if (indice == -1) {
            System.out.println("No se encontró ese artículo en el almacén.");
            return;
        }

        Articulo anterior = almacen.getArticulos().get(indice);
        System.out.println("Datos actuales:");
        mostrarArticulo(anterior);
        System.out.println("¿Qué dato deseas actualizar?");
        System.out.println("1. Nombre");
        System.out.println("2. Descripción");
        System.out.println("3. Cantidad");
        System.out.println("4. Peso");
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

        Articulo actualizado = crearArticuloActualizado(anterior, opcion, entrada);

        if (!actualizado.getNombre().equalsIgnoreCase(anterior.getNombre())
                && buscarArticulo(almacen, actualizado.getNombre()) != -1) {
            System.out.println("Ya existe un artículo con ese nombre en este almacén.");
            return;
        }

        // Articulo es inmutable; si falla el guardado se restaura el objeto anterior.
        almacen.getArticulos().set(indice, actualizado);
        if (guardarCambios(almacenes, archivoAlmacenes)) {
            System.out.println("Artículo actualizado.");
        } else {
            almacen.getArticulos().set(indice, anterior);
        }
    }

    public static void buscarArticulo(ArrayList<Almacen> almacenes, Scanner entrada) {
        if (almacenes.isEmpty()) {
            System.out.println("No hay almacenes registrados.");
            return;
        }

        System.out.print("Nombre o parte del nombre del artículo: ");
        String consulta = Utilidades.leerTexto(entrada).toLowerCase(Locale.ROOT);
        int coincidencias = 0;

        for (Almacen almacen : almacenes) {
            for (Articulo articulo : almacen.getArticulos()) {
                if (articulo.getNombre().toLowerCase(Locale.ROOT).contains(consulta)) {
                    System.out.println("\nAlmacén: " + almacen.getId()
                            + " | Ubicación: " + almacen.getUbicacion());
                    mostrarArticulo(articulo);
                    coincidencias++;
                }
            }
        }

        if (coincidencias == 0) {
            System.out.println("No se encontraron artículos que coincidan con \"" + consulta + "\".");
        } else {
            System.out.println("Coincidencias encontradas: " + coincidencias);
        }
    }

    private static Articulo crearArticuloActualizado(
            Articulo anterior,
            int opcion,
            Scanner entrada) {
        String nombre = anterior.getNombre();
        String descripcion = anterior.getDescripcion();
        int cantidad = anterior.getCantidad();
        double pesoKg = anterior.getPesoKg();

        switch (opcion) {
            case 1 -> {
                System.out.print("Nuevo nombre: ");
                nombre = Utilidades.leerTexto(entrada);
            }
            case 2 -> {
                System.out.print("Nueva descripción: ");
                descripcion = Utilidades.leerTexto(entrada);
            }
            case 3 -> {
                System.out.print("Nueva cantidad: ");
                cantidad = leerCantidad(entrada);
            }
            case 4 -> {
                System.out.print("Nuevo peso del artículo en kg: ");
                pesoKg = leerPeso(entrada);
            }
            case 5 -> {
                System.out.print("Nuevo nombre: ");
                nombre = Utilidades.leerTexto(entrada);
                System.out.print("Nueva descripción: ");
                descripcion = Utilidades.leerTexto(entrada);
                System.out.print("Nueva cantidad: ");
                cantidad = leerCantidad(entrada);
                System.out.print("Nuevo peso del artículo en kg: ");
                pesoKg = leerPeso(entrada);
            }
        }

        return new Articulo(nombre, descripcion, cantidad, pesoKg);
    }

    private static Almacen seleccionarAlmacen(ArrayList<Almacen> almacenes, Scanner entrada) {
        if (almacenes.isEmpty()) {
            System.out.println("Primero debes registrar un almacén.");
            return null;
        }

        mostrarAlmacenes(almacenes);
        System.out.print("Ingresa el ID del almacén: ");
        String id = Utilidades.leerTexto(entrada);
        Almacen almacen = buscarAlmacen(almacenes, id);
        if (almacen == null) {
            System.out.println("No se encontró un almacén con ese ID.");
        }
        return almacen;
    }

    private static Almacen buscarAlmacen(ArrayList<Almacen> almacenes, String id) {
        for (Almacen almacen : almacenes) {
            if (almacen.getId().equalsIgnoreCase(id.trim())) {
                return almacen;
            }
        }
        return null;
    }

    private static int buscarArticulo(Almacen almacen, String nombre) {
        for (int indice = 0; indice < almacen.getArticulos().size(); indice++) {
            if (almacen.getArticulos().get(indice).getNombre().equalsIgnoreCase(nombre.trim())) {
                return indice;
            }
        }
        return -1;
    }

    private static int leerCantidad(Scanner entrada) {
        while (true) {
            int cantidad = Utilidades.leerEntero(entrada);
            if (cantidad >= 0) {
                return cantidad;
            }
            System.out.print("La cantidad no puede ser negativa. Intenta de nuevo: ");
        }
    }

    private static double leerPeso(Scanner entrada) {
        while (true) {
            double peso = Utilidades.leerDecimal(entrada);
            if (peso >= 0) {
                return peso;
            }
            System.out.print("El peso no puede ser negativo. Intenta de nuevo: ");
        }
    }

    private static void mostrarArticulo(Articulo articulo) {
        System.out.println("Artículo: " + articulo.getNombre()
                + " | Descripción: " + articulo.getDescripcion()
                + " | Cantidad: " + articulo.getCantidad()
                + " | Peso: " + articulo.getPesoKg() + " kg");
    }

    private static boolean guardarCambios(
            ArrayList<Almacen> almacenes,
            ArchivoAlmacenes archivoAlmacenes) {
        try {
            archivoAlmacenes.guardar(almacenes);
            return true;
        } catch (IOException e) {
            System.out.println("No se guardaron los cambios: " + e.getMessage());
            return false;
        }
    }
}
