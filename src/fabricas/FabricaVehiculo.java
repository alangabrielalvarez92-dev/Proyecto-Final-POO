package fabricas;

import java.util.Scanner;
import modelos.Vehiculo;
import utilidades.Utilidades;

public abstract class FabricaVehiculo {
    public Vehiculo registrar(Scanner entrada) {
        Vehiculo vehiculo = crearVehiculo(entrada);
        System.out.println("Tipo creado: " + vehiculo.getTipo());
        return vehiculo;
    }

    protected abstract Vehiculo crearVehiculo(Scanner entrada);

    protected String leerId(Scanner entrada) {
        System.out.print("ID: ");
        return Utilidades.leerTexto(entrada);
    }

    protected String leerModelo(Scanner entrada) {
        System.out.print("Modelo: ");
        return Utilidades.leerTexto(entrada);
    }

    protected boolean leerDisponibilidad(Scanner entrada) {
        System.out.print("¿Disponible? (s/n): ");
        return Utilidades.leerSiNo(entrada);
    }
}
