package persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import modelos.Almacen;
import modelos.Articulo;

/**
 * Carga y guarda el inventario en un archivo de propiedades UTF-8.
 * Las escrituras se preparan en un archivo temporal para conservar la última versión válida.
 */
public class ArchivoAlmacenes {
    private final Path ruta;
    // Impide que un archivo ilegible se reemplace con una colección vacía.
    private boolean cargaValida = true;

    public ArchivoAlmacenes(Path ruta) {
        this.ruta = ruta.toAbsolutePath();
    }

    public ArrayList<Almacen> cargar() throws IOException {
        if (!Files.exists(ruta)) {
            return new ArrayList<>();
        }

        Properties propiedades = new Properties();
        try (BufferedReader lector = Files.newBufferedReader(ruta, StandardCharsets.UTF_8)) {
            propiedades.load(lector);
        } catch (IOException | IllegalArgumentException e) {
            cargaValida = false;
            throw e;
        }

        try {
            return convertirAlmacenes(propiedades);
        } catch (IllegalArgumentException e) {
            cargaValida = false;
            throw e;
        }
    }

    public void guardar(List<Almacen> almacenes) throws IOException {
        if (!cargaValida) {
            throw new IOException("el archivo existente no se pudo leer; se conserva sin modificar");
        }

        Properties propiedades = convertirPropiedades(almacenes);
        Path directorio = ruta.getParent();
        Files.createDirectories(directorio);
        Path temporal = Files.createTempFile(directorio, "almacenes-", ".tmp");

        try {
            try (BufferedWriter escritor = Files.newBufferedWriter(temporal, StandardCharsets.UTF_8)) {
                propiedades.store(escritor, "Inventario de almacenes");
            }

            // Reemplazar solo después de escribir el archivo completo.
            try {
                Files.move(temporal, ruta, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporal, ruta, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporal);
        }
    }

    private static ArrayList<Almacen> convertirAlmacenes(Properties propiedades) {
        Set<String> clavesEsperadas = new HashSet<>();
        clavesEsperadas.add("almacenes.cantidad");
        int cantidadAlmacenes = leerCantidad(propiedades, "almacenes.cantidad");
        if (cantidadAlmacenes > propiedades.size()) {
            throw new IllegalArgumentException("el archivo de almacenes está incompleto");
        }

        ArrayList<Almacen> almacenes = new ArrayList<>();
        for (int i = 0; i < cantidadAlmacenes; i++) {
            String prefijo = "almacen." + i + ".";
            clavesEsperadas.add(prefijo + "id");
            clavesEsperadas.add(prefijo + "ubicacion");
            clavesEsperadas.add(prefijo + "articulos.cantidad");
            Almacen almacen = new Almacen(
                    leerTexto(propiedades, prefijo + "id"),
                    leerTexto(propiedades, prefijo + "ubicacion"));

            for (Almacen existente : almacenes) {
                if (existente.getId().equalsIgnoreCase(almacen.getId())) {
                    throw new IllegalArgumentException("el archivo contiene IDs de almacén duplicados");
                }
            }

            int cantidadArticulos = leerCantidad(propiedades, prefijo + "articulos.cantidad");
            if (cantidadArticulos > propiedades.size()) {
                throw new IllegalArgumentException("el archivo de almacenes está incompleto");
            }

            for (int j = 0; j < cantidadArticulos; j++) {
                String prefijoArticulo = prefijo + "articulo." + j + ".";
                clavesEsperadas.add(prefijoArticulo + "nombre");
                clavesEsperadas.add(prefijoArticulo + "descripcion");
                clavesEsperadas.add(prefijoArticulo + "cantidad");
                clavesEsperadas.add(prefijoArticulo + "pesoKg");
                Articulo articulo = new Articulo(
                        leerTexto(propiedades, prefijoArticulo + "nombre"),
                        leerTexto(propiedades, prefijoArticulo + "descripcion"),
                        leerCantidad(propiedades, prefijoArticulo + "cantidad"),
                        leerPeso(propiedades, prefijoArticulo + "pesoKg"));

                for (Articulo existente : almacen.getArticulos()) {
                    if (existente.getNombre().equalsIgnoreCase(articulo.getNombre())) {
                        throw new IllegalArgumentException("el archivo contiene artículos duplicados en un almacén");
                    }
                }
                almacen.getArticulos().add(articulo);
            }
            almacenes.add(almacen);
        }

        if (!clavesEsperadas.equals(propiedades.stringPropertyNames())) {
            throw new IllegalArgumentException("el archivo contiene datos desconocidos o incompletos");
        }
        return almacenes;
    }

    private static Properties convertirPropiedades(List<Almacen> almacenes) {
        Properties propiedades = new Properties();
        propiedades.setProperty("almacenes.cantidad", Integer.toString(almacenes.size()));

        for (int i = 0; i < almacenes.size(); i++) {
            Almacen almacen = almacenes.get(i);
            String prefijo = "almacen." + i + ".";
            propiedades.setProperty(prefijo + "id", almacen.getId());
            propiedades.setProperty(prefijo + "ubicacion", almacen.getUbicacion());
            propiedades.setProperty(
                    prefijo + "articulos.cantidad",
                    Integer.toString(almacen.getArticulos().size()));

            for (int j = 0; j < almacen.getArticulos().size(); j++) {
                Articulo articulo = almacen.getArticulos().get(j);
                String prefijoArticulo = prefijo + "articulo." + j + ".";
                propiedades.setProperty(prefijoArticulo + "nombre", articulo.getNombre());
                propiedades.setProperty(prefijoArticulo + "descripcion", articulo.getDescripcion());
                propiedades.setProperty(prefijoArticulo + "cantidad", Integer.toString(articulo.getCantidad()));
                propiedades.setProperty(prefijoArticulo + "pesoKg", Double.toString(articulo.getPesoKg()));
            }
        }
        return propiedades;
    }

    private static String leerTexto(Properties propiedades, String clave) {
        String valor = propiedades.getProperty(clave);
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("falta un dato obligatorio en el archivo: " + clave);
        }
        return valor;
    }

    private static int leerCantidad(Properties propiedades, String clave) {
        try {
            int cantidad = Integer.parseInt(leerTexto(propiedades, clave));
            if (cantidad < 0) {
                throw new IllegalArgumentException("cantidad negativa en el archivo: " + clave);
            }
            return cantidad;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("cantidad inválida en el archivo: " + clave, e);
        }
    }

    private static double leerPeso(Properties propiedades, String clave) {
        try {
            double peso = Double.parseDouble(leerTexto(propiedades, clave));
            if (!Double.isFinite(peso) || peso < 0) {
                throw new IllegalArgumentException("peso inválido en el archivo: " + clave);
            }
            return peso;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("peso inválido en el archivo: " + clave, e);
        }
    }
}
