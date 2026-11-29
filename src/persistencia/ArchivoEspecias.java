package persistencia;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import modelos.EstadoEspecias;
import modelos.VentaDiaria;

/** Persiste los kilogramos y las ventas diarias de ESPECIAS. */
public class ArchivoEspecias {
    private final Path ruta;
    private boolean cargaValida = true;

    public ArchivoEspecias(Path ruta) {
        this.ruta = ruta.toAbsolutePath();
    }

    public EstadoEspecias cargar() throws IOException {
        if (!Files.exists(ruta)) {
            return new EstadoEspecias(0, List.of());
        }

        try {
            return convertirEstado(ArchivoPropiedades.cargar(ruta));
        } catch (IOException | IllegalArgumentException e) {
            cargaValida = false;
            throw e;
        }
    }

    public void guardar(EstadoEspecias estado) throws IOException {
        if (!cargaValida) {
            throw new IOException("el archivo existente no se pudo leer; se conserva sin modificar");
        }
        ArchivoPropiedades.guardarAtomico(ruta, convertirPropiedades(estado), "Inventario y ventas de ESPECIAS");
    }

    private static EstadoEspecias convertirEstado(Properties propiedades) {
        Set<String> clavesEsperadas = new HashSet<>();
        clavesEsperadas.add("kilogramos");
        clavesEsperadas.add("ventas.cantidad");

        double kilogramos = ArchivoPropiedades.leerDecimal(propiedades, "kilogramos");
        if (kilogramos < 0) {
            throw new IllegalArgumentException("los kilogramos no pueden ser negativos");
        }
        int cantidad = ArchivoPropiedades.leerEnteroNoNegativo(propiedades, "ventas.cantidad");
        if (cantidad > propiedades.size()) {
            throw new IllegalArgumentException("el archivo de ESPECIAS está incompleto");
        }

        ArrayList<VentaDiaria> ventas = new ArrayList<>();
        Set<LocalDate> fechas = new HashSet<>();
        for (int i = 0; i < cantidad; i++) {
            String prefijo = "venta." + i + ".";
            clavesEsperadas.add(prefijo + "fecha");
            clavesEsperadas.add(prefijo + "ganancia");
            LocalDate fecha;
            try {
                fecha = LocalDate.parse(ArchivoPropiedades.leerTexto(propiedades, prefijo + "fecha"));
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("fecha inválida en el archivo: " + prefijo + "fecha", e);
            }

            if (!fechas.add(fecha)) {
                throw new IllegalArgumentException("el archivo contiene más de una venta para la misma fecha");
            }
            ventas.add(new VentaDiaria(
                    fecha,
                    ArchivoPropiedades.leerDinero(propiedades, prefijo + "ganancia")));
        }

        ArchivoPropiedades.validarClaves(propiedades, clavesEsperadas);
        ventas.sort(Comparator.comparing(VentaDiaria::getFecha).reversed());
        return new EstadoEspecias(kilogramos, ventas);
    }

    private static Properties convertirPropiedades(EstadoEspecias estado) {
        Properties propiedades = new Properties();
        ArrayList<VentaDiaria> ventas = new ArrayList<>(estado.ventas());
        ventas.sort(Comparator.comparing(VentaDiaria::getFecha).reversed());
        Set<LocalDate> fechas = new HashSet<>();

        propiedades.setProperty("kilogramos", Double.toString(estado.kilogramos()));
        propiedades.setProperty("ventas.cantidad", Integer.toString(ventas.size()));
        for (int i = 0; i < ventas.size(); i++) {
            VentaDiaria venta = ventas.get(i);
            if (!fechas.add(venta.getFecha())) {
                throw new IllegalArgumentException("no se puede guardar más de una venta por fecha");
            }
            String prefijo = "venta." + i + ".";
            propiedades.setProperty(prefijo + "fecha", venta.getFecha().toString());
            propiedades.setProperty(prefijo + "ganancia", venta.getGanancia().toPlainString());
        }
        return propiedades;
    }
}
