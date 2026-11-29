package persistencia;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import modelos.Vehiculo;
import modelos.VehiculoCarga;
import modelos.VehiculoEmpleados;
import modelos.VehiculoPersonal;
import utilidades.Utilidades;

/** Persiste cada vehículo con su tipo y los atributos propios de su subtipo. */
public class ArchivoVehiculos {
    private final Path ruta;
    private boolean cargaValida = true;

    public ArchivoVehiculos(Path ruta) {
        this.ruta = ruta.toAbsolutePath();
    }

    public ArrayList<Vehiculo> cargar() throws IOException {
        if (!Files.exists(ruta)) {
            return new ArrayList<>();
        }

        try {
            return convertirVehiculos(ArchivoPropiedades.cargar(ruta));
        } catch (IOException | IllegalArgumentException e) {
            cargaValida = false;
            throw e;
        }
    }

    public void guardar(List<Vehiculo> vehiculos) throws IOException {
        if (!cargaValida) {
            throw new IOException("el archivo existente no se pudo leer; se conserva sin modificar");
        }
        ArchivoPropiedades.guardarAtomico(ruta, convertirPropiedades(vehiculos), "Vehículos de transporte");
    }

    private static ArrayList<Vehiculo> convertirVehiculos(Properties propiedades) {
        Set<String> clavesEsperadas = new HashSet<>();
        clavesEsperadas.add("vehiculos.cantidad");
        int cantidad = ArchivoPropiedades.leerEnteroNoNegativo(propiedades, "vehiculos.cantidad");
        if (cantidad > propiedades.size()) {
            throw new IllegalArgumentException("el archivo de vehículos está incompleto");
        }

        ArrayList<Vehiculo> vehiculos = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            String prefijo = "vehiculo." + i + ".";
            String tipo = ArchivoPropiedades.leerTexto(propiedades, prefijo + "tipo");
            clavesEsperadas.add(prefijo + "tipo");
            clavesEsperadas.add(prefijo + "id");
            clavesEsperadas.add(prefijo + "modelo");
            clavesEsperadas.add(prefijo + "disponible");

            String id = ArchivoPropiedades.leerTexto(propiedades, prefijo + "id");
            String modelo = ArchivoPropiedades.leerTexto(propiedades, prefijo + "modelo");
            boolean disponible = ArchivoPropiedades.leerBooleano(propiedades, prefijo + "disponible");
            Vehiculo vehiculo;

            switch (tipo) {
                case "Carga" -> {
                    clavesEsperadas.add(prefijo + "capacidadKg");
                    clavesEsperadas.add(prefijo + "permisoMexico");
                    vehiculo = new VehiculoCarga(
                            id,
                            modelo,
                            disponible,
                            ArchivoPropiedades.leerDecimal(propiedades, prefijo + "capacidadKg"),
                            ArchivoPropiedades.leerBooleano(propiedades, prefijo + "permisoMexico"));
                }
                case "Empleados" -> {
                    clavesEsperadas.add(prefijo + "asientos");
                    clavesEsperadas.add(prefijo + "plazasDePie");
                    clavesEsperadas.add(prefijo + "costo");
                    vehiculo = new VehiculoEmpleados(
                            id,
                            modelo,
                            disponible,
                            ArchivoPropiedades.leerEnteroNoNegativo(propiedades, prefijo + "asientos"),
                            ArchivoPropiedades.leerEnteroNoNegativo(propiedades, prefijo + "plazasDePie"),
                            ArchivoPropiedades.leerDinero(propiedades, prefijo + "costo"));
                }
                case "Personal" -> {
                    clavesEsperadas.add(prefijo + "asientos");
                    clavesEsperadas.add(prefijo + "costo");
                    clavesEsperadas.add(prefijo + "velocidadMaximaKmh");
                    vehiculo = new VehiculoPersonal(
                            id,
                            modelo,
                            disponible,
                            ArchivoPropiedades.leerEnteroNoNegativo(propiedades, prefijo + "asientos"),
                            ArchivoPropiedades.leerDinero(propiedades, prefijo + "costo"),
                            ArchivoPropiedades.leerDecimal(propiedades, prefijo + "velocidadMaximaKmh"));
                }
                default -> throw new IllegalArgumentException("tipo de vehículo desconocido: " + tipo);
            }

            if (Utilidades.buscarIndice(vehiculos, vehiculo.getId()) != -1) {
                throw new IllegalArgumentException("el archivo contiene IDs de vehículo duplicados");
            }
            vehiculos.add(vehiculo);
        }

        ArchivoPropiedades.validarClaves(propiedades, clavesEsperadas);
        return vehiculos;
    }

    private static Properties convertirPropiedades(List<Vehiculo> vehiculos) {
        Properties propiedades = new Properties();
        propiedades.setProperty("vehiculos.cantidad", Integer.toString(vehiculos.size()));

        for (int i = 0; i < vehiculos.size(); i++) {
            Vehiculo vehiculo = vehiculos.get(i);
            if (Utilidades.buscarIndice(vehiculos, vehiculo.getId()) != i) {
                throw new IllegalArgumentException("no se pueden guardar IDs de vehículo duplicados");
            }

            String prefijo = "vehiculo." + i + ".";
            propiedades.setProperty(prefijo + "tipo", vehiculo.getTipo());
            propiedades.setProperty(prefijo + "id", vehiculo.getId());
            propiedades.setProperty(prefijo + "modelo", vehiculo.getModelo());
            propiedades.setProperty(prefijo + "disponible", Boolean.toString(vehiculo.isDisponible()));

            if (vehiculo instanceof VehiculoCarga carga) {
                propiedades.setProperty(prefijo + "capacidadKg", Double.toString(carga.getCapacidadKg()));
                propiedades.setProperty(prefijo + "permisoMexico", Boolean.toString(carga.getPermisoMexico()));
            } else if (vehiculo instanceof VehiculoEmpleados empleados) {
                propiedades.setProperty(prefijo + "asientos", Integer.toString(empleados.getAsientos()));
                propiedades.setProperty(prefijo + "plazasDePie", Integer.toString(empleados.getPlazasDePie()));
                propiedades.setProperty(prefijo + "costo", empleados.getCosto().toPlainString());
            } else if (vehiculo instanceof VehiculoPersonal personal) {
                propiedades.setProperty(prefijo + "asientos", Integer.toString(personal.getAsientos()));
                propiedades.setProperty(prefijo + "costo", personal.getCosto().toPlainString());
                propiedades.setProperty(prefijo + "velocidadMaximaKmh", Double.toString(personal.getVelocidadMaximaKmh()));
            } else {
                throw new IllegalArgumentException("tipo de vehículo no compatible con el archivo");
            }
        }
        return propiedades;
    }
}
