package opciones;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
import java.util.Scanner;
import menus.Menus;
import modelos.EstadoEspecias;
import modelos.VentaDiaria;
import persistencia.ArchivoEspecias;
import utilidades.Utilidades;

public class OpcionesEspecias {
    private double kilogramos;
    private final ArrayList<VentaDiaria> ventas = new ArrayList<>();
    private final ArchivoEspecias archivoEspecias;

    public OpcionesEspecias(ArchivoEspecias archivoEspecias, EstadoEspecias estado) {
        this.archivoEspecias = archivoEspecias;
        this.kilogramos = estado.kilogramos();
        this.ventas.addAll(estado.ventas());
        ordenarVentas();
    }

    public void ejecutar(Scanner entrada) {
        int opcion;
        do {
            Menus.mostrarMenuEspecias();
            opcion = entrada.hasNextLine() ? Utilidades.leerEntero(entrada) : 0;
            try {
                switch (opcion) {
                    case 1 -> consultarKilogramos();
                    case 2 -> actualizarKilogramos(entrada);
                    case 3 -> registrarVenta(entrada);
                    case 4 -> mostrarVentas();
                    case 5 -> eliminarVenta(entrada);
                    case 6 -> sumarGanancias();
                    case 0 -> System.out.println("Regresando...");
                    default -> System.out.println("Ingresa una opción válida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } while (opcion != 0);
    }

    public void consultarKilogramos() {
        System.out.printf(Locale.ROOT, "Inventario actual de ESPECIAS: %.2f kg%n", kilogramos);
    }

    public void actualizarKilogramos(Scanner entrada) {
        System.out.print("Nueva cantidad de kilogramos: ");
        double anterior = kilogramos;
        kilogramos = leerKilogramos(entrada);
        if (guardarCambios()) {
            System.out.println("Inventario de ESPECIAS actualizado.");
        } else {
            kilogramos = anterior;
        }
    }

    public void registrarVenta(Scanner entrada) {
        LocalDate fecha = leerFecha(entrada, "Fecha de venta (yyyy-MM-dd): ");
        for (VentaDiaria venta : ventas) {
            if (venta.getFecha().equals(fecha)) {
                System.out.println("Ya existe una venta registrada para esa fecha.");
                return;
            }
        }

        System.out.print("Ganancia del día: $");
        BigDecimal ganancia = leerGanancia(entrada);
        VentaDiaria nueva = new VentaDiaria(fecha, ganancia);
        ventas.add(nueva);
        ordenarVentas();
        if (guardarCambios()) {
            System.out.println("Venta registrada.");
        } else {
            ventas.remove(nueva);
            ordenarVentas();
        }
    }

    public void mostrarVentas() {
        if (ventas.isEmpty()) {
            System.out.println("No hay ventas registradas.");
            return;
        }

        System.out.println("\n===== VENTAS DE ESPECIAS (MÁS RECIENTES) =====");
        for (VentaDiaria venta : ventas) {
            System.out.println("Fecha: " + venta.getFecha()
                    + " | Ganancia: $" + formatearDinero(venta.getGanancia()));
        }
    }

    public void eliminarVenta(Scanner entrada) {
        if (ventas.isEmpty()) {
            System.out.println("No hay ventas para eliminar.");
            return;
        }

        LocalDate fecha = leerFecha(entrada, "Fecha de la venta que deseas eliminar (yyyy-MM-dd): ");
        int indice = buscarVenta(fecha);
        if (indice == -1) {
            System.out.println("No se encontró una venta para esa fecha.");
            return;
        }

        System.out.print("¿Confirmas eliminar la venta del " + fecha + "? (s/n): ");
        if (!Utilidades.leerSiNo(entrada)) {
            System.out.println("Eliminación cancelada.");
            return;
        }

        VentaDiaria eliminada = ventas.remove(indice);
        if (guardarCambios()) {
            System.out.println("Venta eliminada.");
        } else {
            ventas.add(indice, eliminada);
        }
    }

    public void sumarGanancias() {
        BigDecimal total = BigDecimal.ZERO;
        for (VentaDiaria venta : ventas) {
            total = total.add(venta.getGanancia());
        }
        System.out.println("Ganancias acumuladas: $" + formatearDinero(total));
    }

    private LocalDate leerFecha(Scanner entrada, String mensaje) {
        System.out.print(mensaje);
        String texto = Utilidades.leerTexto(entrada);
        try {
            return LocalDate.parse(texto);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("La fecha debe tener el formato yyyy-MM-dd.", e);
        }
    }

    private double leerKilogramos(Scanner entrada) {
        while (true) {
            double valor = Utilidades.leerDecimal(entrada);
            if (valor >= 0) {
                return valor;
            }
            System.out.print("Los kilogramos no pueden ser negativos. Intenta de nuevo: ");
        }
    }

    private BigDecimal leerGanancia(Scanner entrada) {
        while (true) {
            BigDecimal valor = Utilidades.leerDinero(entrada);
            if (valor.signum() >= 0) {
                return valor;
            }
            System.out.print("La ganancia no puede ser negativa. Intenta de nuevo: $");
        }
    }

    private int buscarVenta(LocalDate fecha) {
        for (int i = 0; i < ventas.size(); i++) {
            if (ventas.get(i).getFecha().equals(fecha)) {
                return i;
            }
        }
        return -1;
    }

    private void ordenarVentas() {
        ventas.sort(Comparator.comparing(VentaDiaria::getFecha).reversed());
    }

    private boolean guardarCambios() {
        try {
            archivoEspecias.guardar(new EstadoEspecias(kilogramos, ventas));
            return true;
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("No se guardaron los cambios: " + e.getMessage());
            return false;
        }
    }

    private String formatearDinero(BigDecimal importe) {
        return importe.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }
}
