package fabricas;

import java.util.Scanner;
import modelos.Vehiculo;
import modelos.VehiculoCarga;
import utilidades.Utilidades;

public class FabricaVehiculoCarga extends FabricaVehiculo {
    @Override
    protected Vehiculo crearVehiculo(Scanner entrada) {
        String id = leerId(entrada);
        String modelo = leerModelo(entrada);
        boolean disponible = leerDisponibilidad(entrada);
        System.out.print("Capacidad en kg: ");
        double capacidad = Utilidades.leerDecimal(entrada);
        System.out.print("¿Tiene permiso para México? (s/n): ");
        boolean permiso = Utilidades.leerSiNo(entrada);
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero.");
        }
        return new VehiculoCarga(id, modelo, disponible, capacidad, permiso);
    }
}
