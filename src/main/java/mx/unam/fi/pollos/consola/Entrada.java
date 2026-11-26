package mx.unam.fi.pollos.consola;

import java.util.Scanner;
public final class Entrada {
    private final Scanner scanner;
    public Entrada(Scanner scanner) { this.scanner = scanner; }
    public String leer(String mensaje) {
        System.out.print(mensaje);
        return scanner.hasNextLine() ? scanner.nextLine().trim() : "0";
    }
}
