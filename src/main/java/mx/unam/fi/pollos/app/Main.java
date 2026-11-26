package mx.unam.fi.pollos.app;

import java.util.Scanner;
import mx.unam.fi.pollos.consola.*;
import mx.unam.fi.pollos.almacenes.*;
import mx.unam.fi.pollos.vehiculos.*;
import mx.unam.fi.pollos.sucursales.*;
import mx.unam.fi.pollos.especias.*;
public final class Main {
    public static void main(String[] args) {
        Entrada entrada = new Entrada(new Scanner(System.in));
        MenuPrincipal menu = new MenuPrincipal(entrada,
            new MenuEspecias(new ServicioEspeciasImpl(), entrada));
        menu.registrar("1", new MenuAlmacenes(new ServicioAlmacenesImpl(), entrada));
        menu.registrar("2", new MenuVehiculos(new ServicioVehiculosImpl(), entrada));
        menu.registrar("3", new MenuSucursales(new ServicioSucursalesImpl(), entrada));
        menu.iniciar();
    }
}
