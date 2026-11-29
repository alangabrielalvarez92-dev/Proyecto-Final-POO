package persistencia;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import modelos.Sucursal;
import utilidades.Utilidades;

/** Carga y guarda sucursales conservando importes como BigDecimal. */
public class ArchivoSucursales {
    private final Path ruta;
    private boolean cargaValida = true;

    public ArchivoSucursales(Path ruta) {
        this.ruta = ruta.toAbsolutePath();
    }

    public ArrayList<Sucursal> cargar() throws IOException {
        if (!Files.exists(ruta)) {
            return new ArrayList<>();
        }

        try {
            return convertirSucursales(ArchivoPropiedades.cargar(ruta));
        } catch (IOException | IllegalArgumentException e) {
            cargaValida = false;
            throw e;
        }
    }

    public void guardar(List<Sucursal> sucursales) throws IOException {
        if (!cargaValida) {
            throw new IOException("el archivo existente no se pudo leer; se conserva sin modificar");
        }
        ArchivoPropiedades.guardarAtomico(ruta, convertirPropiedades(sucursales), "Sucursales");
    }

    private static ArrayList<Sucursal> convertirSucursales(Properties propiedades) {
        Set<String> clavesEsperadas = new HashSet<>();
        clavesEsperadas.add("sucursales.cantidad");
        int cantidad = ArchivoPropiedades.leerEnteroNoNegativo(propiedades, "sucursales.cantidad");
        if (cantidad > propiedades.size()) {
            throw new IllegalArgumentException("el archivo de sucursales está incompleto");
        }

        ArrayList<Sucursal> sucursales = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            String prefijo = "sucursal." + i + ".";
            clavesEsperadas.add(prefijo + "zona");
            clavesEsperadas.add(prefijo + "empleados");
            clavesEsperadas.add(prefijo + "superficieM2");
            clavesEsperadas.add(prefijo + "ingresosUltimoMes");

            Sucursal sucursal = new Sucursal(
                    ArchivoPropiedades.leerTexto(propiedades, prefijo + "zona"),
                    ArchivoPropiedades.leerEnteroNoNegativo(propiedades, prefijo + "empleados"),
                    ArchivoPropiedades.leerDecimal(propiedades, prefijo + "superficieM2"),
                    ArchivoPropiedades.leerDinero(propiedades, prefijo + "ingresosUltimoMes"));
            if (Utilidades.buscarIndice(sucursales, sucursal.getZona()) != -1) {
                throw new IllegalArgumentException("el archivo contiene zonas de sucursal duplicadas");
            }
            sucursales.add(sucursal);
        }

        ArchivoPropiedades.validarClaves(propiedades, clavesEsperadas);
        return sucursales;
    }

    private static Properties convertirPropiedades(List<Sucursal> sucursales) {
        Properties propiedades = new Properties();
        propiedades.setProperty("sucursales.cantidad", Integer.toString(sucursales.size()));

        for (int i = 0; i < sucursales.size(); i++) {
            Sucursal sucursal = sucursales.get(i);
            if (Utilidades.buscarIndice(sucursales, sucursal.getZona()) != i) {
                throw new IllegalArgumentException("no se pueden guardar zonas de sucursal duplicadas");
            }
            String prefijo = "sucursal." + i + ".";
            propiedades.setProperty(prefijo + "zona", sucursal.getZona());
            propiedades.setProperty(prefijo + "empleados", Integer.toString(sucursal.getEmpleados()));
            propiedades.setProperty(prefijo + "superficieM2", Double.toString(sucursal.getSuperficieM2()));
            propiedades.setProperty(
                    prefijo + "ingresosUltimoMes",
                    sucursal.getIngresosUltimoMes().toPlainString());
        }
        return propiedades;
    }
}
