package persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Properties;
import java.util.Set;
import java.math.BigDecimal;

/** Centraliza la lectura UTF-8 y el reemplazo seguro de archivos de propiedades. */
final class ArchivoPropiedades {
    private ArchivoPropiedades() {
    }

    static Properties cargar(Path ruta) throws IOException {
        Properties propiedades = new Properties();
        try (BufferedReader lector = Files.newBufferedReader(ruta, StandardCharsets.UTF_8)) {
            propiedades.load(lector);
        }
        return propiedades;
    }

    static void guardarAtomico(Path ruta, Properties propiedades, String comentario) throws IOException {
        Path rutaAbsoluta = ruta.toAbsolutePath();
        Path directorio = rutaAbsoluta.getParent();
        Files.createDirectories(directorio);
        Path temporal = Files.createTempFile(directorio, "datos-", ".tmp");

        try {
            try (BufferedWriter escritor = Files.newBufferedWriter(temporal, StandardCharsets.UTF_8)) {
                propiedades.store(escritor, comentario);
            }

            try {
                Files.move(temporal, rutaAbsoluta, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporal, rutaAbsoluta, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporal);
        }
    }

    static String leerTexto(Properties propiedades, String clave) {
        String valor = propiedades.getProperty(clave);
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("falta un dato obligatorio en el archivo: " + clave);
        }
        return valor;
    }

    static int leerEnteroNoNegativo(Properties propiedades, String clave) {
        try {
            int valor = Integer.parseInt(leerTexto(propiedades, clave));
            if (valor < 0) {
                throw new IllegalArgumentException("se encontró un número negativo en: " + clave);
            }
            return valor;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("se encontró un entero inválido en: " + clave, e);
        }
    }

    static double leerDecimal(Properties propiedades, String clave) {
        try {
            double valor = Double.parseDouble(leerTexto(propiedades, clave));
            if (!Double.isFinite(valor)) {
                throw new IllegalArgumentException("se encontró un decimal no finito en: " + clave);
            }
            return valor;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("se encontró un decimal inválido en: " + clave, e);
        }
    }

    static BigDecimal leerDinero(Properties propiedades, String clave) {
        try {
            return new BigDecimal(leerTexto(propiedades, clave));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("se encontró un importe inválido en: " + clave, e);
        }
    }

    static boolean leerBooleano(Properties propiedades, String clave) {
        String valor = leerTexto(propiedades, clave);
        if (valor.equalsIgnoreCase("true")) {
            return true;
        }
        if (valor.equalsIgnoreCase("false")) {
            return false;
        }
        throw new IllegalArgumentException("se encontró un booleano inválido en: " + clave);
    }

    static void validarClaves(Properties propiedades, Set<String> clavesEsperadas) {
        if (!clavesEsperadas.equals(propiedades.stringPropertyNames())) {
            throw new IllegalArgumentException("el archivo contiene datos desconocidos o incompletos");
        }
    }
}
