package mx.unam.fi.pollos.vehiculos;

import mx.unam.fi.pollos.consola.ComandoMenu;
import mx.unam.fi.pollos.consola.Entrada;
public final class MenuVehiculos implements ComandoMenu {
    private final ServicioVehiculos servicio;
    private final Entrada entrada;
    public MenuVehiculos(ServicioVehiculos servicio, Entrada entrada) {
        this.servicio = servicio; this.entrada = entrada;
    }
    @Override public String titulo() { return "VEHICULOS"; }
    @Override public void ejecutar() {
        System.out.println("Módulo vehiculos: estructura lista; funciones pendientes.");
        // TODO: submenú con bucle, entrada y llamadas al servicio. 0 regresa.
    }
}
