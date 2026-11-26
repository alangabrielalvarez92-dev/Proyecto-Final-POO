package fabricas;

import java.math.BigDecimal;
import java.util.Scanner;
import modelos.Vehiculo;
import modelos.VehiculoEmpleados;
import utilidades.Utilidades;

public class FabricaVehiculoEmpleados extends FabricaVehiculo {
    @Override
    protected Vehiculo crearVehiculo(Scanner entrada) {
        String id = leerId(entrada);
        String modelo = leerModelo(entrada);
        boolean disponible = leerDisponibilidad(entrada);
        System.out.print("Asientos: ");
        int asientos = Utilidades.leerEntero(entrada);
        System.out.print("Plazas de pie: ");
        int plazas = Utilidades.leerEntero(entrada);
        System.out.print("Costo: ");
        BigDecimal costo = Utilidades.leerDinero(entrada);
        if (asientos < 0 || plazas < 0 || costo.signum() < 0) {
            throw new IllegalArgumentException("Los asientos, plazas y costo no pueden ser negativos.");
        }
        return new VehiculoEmpleados(id, modelo, disponible, asientos, plazas, costo);
    }
}
