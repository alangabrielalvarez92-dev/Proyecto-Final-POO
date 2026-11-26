package mx.unam.fi.pollos.sucursales;

import mx.unam.fi.pollos.consola.ComandoMenu;
import mx.unam.fi.pollos.consola.Entrada;
public final class MenuSucursales implements ComandoMenu {
    private final ServicioSucursales servicio;
    private final Entrada entrada;
    public MenuSucursales(ServicioSucursales servicio, Entrada entrada) {
        this.servicio = servicio; this.entrada = entrada;
    }
    @Override public String titulo() { return "SUCURSALES"; }
    @Override public void ejecutar() {
        System.out.println("Módulo sucursales: estructura lista; funciones pendientes.");
        // TODO: submenú con bucle, entrada y llamadas al servicio. 0 regresa.
    }
}
