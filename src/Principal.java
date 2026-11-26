import java.util.Scanner;
import menus.Menus;
import sistema.SistemaPollos;

public class Principal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        SistemaPollos sistema = new SistemaPollos();
        String opcion;

        do {
            Menus.mostrarMenuPrincipal();
            opcion = entrada.hasNextLine() ? entrada.nextLine().trim() : "0";
            switch (opcion) {
                case "1" -> sistema.abrirAlmacenes(entrada);
                case "2" -> sistema.abrirVehiculos(entrada);
                case "3" -> sistema.abrirSucursales(entrada);
                case "FR1NG" -> sistema.abrirEspecias(entrada);
                case "0" -> System.out.println("Saliendo...");
                default -> System.out.println("Ingresa una opción válida.");
            }
        } while (!opcion.equals("0"));
    }
}
