package mx.unam.fi.pollos.almacenes;

import mx.unam.fi.pollos.consola.ComandoMenu;
import mx.unam.fi.pollos.consola.Entrada;
public final class MenuAlmacenes implements ComandoMenu {
    private final ServicioAlmacenes servicio;
    private final Entrada entrada;
    public MenuAlmacenes(ServicioAlmacenes servicio, Entrada entrada) {
        this.servicio = servicio; this.entrada = entrada;
    }
    @Override public String titulo() { return "ALMACENES"; }
    @Override public void ejecutar() {
        System.out.println("Módulo almacenes: estructura lista; funciones pendientes.");
        // TODO: submenú con bucle, entrada y llamadas al servicio. 0 regresa.
    }
}
