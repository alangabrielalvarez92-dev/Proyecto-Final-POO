package fabricas;

import java.math.BigDecimal;
import java.util.Scanner;
import modelos.Vehiculo;
import modelos.VehiculoPersonal;
import utilidades.Utilidades;

public class FabricaVehiculoPersonal extends FabricaVehiculo {
    @Override
    protected Vehiculo crearVehiculo(Scanner entrada) {
        String id = leerId(entrada);
        String modelo = leerModelo(entrada);
        boolean disponible = leerDisponibilidad(entrada);
        System.out.print("Asientos (1 a 4): ");
        int asientos = Utilidades.leerEntero(entrada);
        System.out.print("Costo: ");
        BigDecimal costo = Utilidades.leerDinero(entrada);
        System.out.print("Velocidad máxima en km/h: ");
        double velocidad = Utilidades.leerDecimal(entrada);
        if (asientos < 1 || asientos > 4 || costo.signum() < 0 || velocidad <= 0) {
            throw new IllegalArgumentException("Se requieren 1 a 4 asientos, costo no negativo y velocidad positiva.");
        }
        return new VehiculoPersonal(id, modelo, disponible, asientos, costo, velocidad);
    }
}
