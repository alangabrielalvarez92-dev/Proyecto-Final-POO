package mx.unam.fi.pollos.consola;

import java.util.LinkedHashMap;
import java.util.Map;
import mx.unam.fi.pollos.comun.NegocioException;
import mx.unam.fi.pollos.comun.PendienteException;
public final class MenuPrincipal {
    private final Entrada entrada;
    private final Map<String, ComandoMenu> comandos = new LinkedHashMap<>();
    private final ComandoMenu especial;
    public MenuPrincipal(Entrada entrada, ComandoMenu especial) {
        this.entrada = entrada; this.especial = especial;
    }
    public void registrar(String opcion, ComandoMenu comando) { comandos.put(opcion, comando); }
    public void iniciar() {
        while (true) {
            System.out.println("\nLOS POLLOS HERMANOS");
            comandos.forEach((clave, comando) -> System.out.println(clave + ". " + comando.titulo()));
            System.out.println("0. Salir");
            String opcion = entrada.leer("Opción: ");
            if (opcion.equals("0")) return;
            ComandoMenu comando = opcion.equals("FR1NG") ? especial : comandos.get(opcion);
            if (comando == null) { System.out.println("Opción inválida."); continue; }
            try { comando.ejecutar(); }
            catch (NegocioException | PendienteException ex) { System.out.println(ex.getMessage()); }
        }
    }
}
