package utilidades;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;
import interfaces.Identificable;

public class Utilidades {
    public static int leerEntero(Scanner entrada) {
        while (true) {
            if (!entrada.hasNextLine()) {
                return 0;
            }
            try {
                return Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Ingresa un número entero válido: ");
            }
        }
    }
    public static String leerTexto(Scanner entrada) {
        while (entrada.hasNextLine()) {
            String texto = entrada.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.print("El texto no puede estar vacío. Intenta de nuevo: ");
        }
        throw new IllegalArgumentException("Registro cancelado: fin de entrada.");
    }

    public static double leerDecimal(Scanner entrada) {
        while (true) {
            String texto = leerTexto(entrada);
            try {
                double valor = Double.parseDouble(texto);
                if (Double.isFinite(valor)) {
                    return valor;
                }
            } catch (NumberFormatException e) {
            }
            System.out.print("Ingresa un número decimal válido (con punto): ");
        }
    }

    public static BigDecimal leerDinero(Scanner entrada) {
        while (true) {
            String texto = leerTexto(entrada);
            try {
                return new BigDecimal(texto);
            } catch (NumberFormatException e) {
                System.out.print("Ingresa un importe válido (con punto decimal): ");
            }
        }
    }

    public static boolean leerSiNo(Scanner entrada) {
        while (true) {
            String texto = leerTexto(entrada);
            if (texto.equalsIgnoreCase("s")) {
                return true;
            }
            if (texto.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.print("Responde s o n: ");
        }
    }

    public static <T extends Identificable> int buscarIndice(
            List<T> elementos,
            String identificador) {
        for (int indice = 0; indice < elementos.size(); indice++) {
            if (elementos.get(indice).getIdentificador().equalsIgnoreCase(identificador.trim())) {
                return indice;
            }
        }
        return -1;
    }
}
