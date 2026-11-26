package mx.unam.fi.pollos.especias;

import mx.unam.fi.pollos.consola.ComandoMenu;
import mx.unam.fi.pollos.consola.Entrada;
public final class MenuEspecias implements ComandoMenu {
    private final ServicioEspecias servicio;
    private final Entrada entrada;
    public MenuEspecias(ServicioEspecias servicio, Entrada entrada) {
        this.servicio = servicio; this.entrada = entrada;
    }
    @Override public String titulo() { return "ESPECIAS"; }
    @Override public void ejecutar() {
        System.out.println("Módulo especias: estructura lista; funciones pendientes.");
        // TODO: submenú con bucle, entrada y llamadas al servicio. 0 regresa.
    }
}
