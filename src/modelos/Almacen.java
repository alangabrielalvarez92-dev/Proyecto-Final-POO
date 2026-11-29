package modelos;

import java.util.ArrayList;
import interfaces.Identificable;

public class Almacen implements Identificable {
    private final String id;
    private final String ubicacion;
    private final ArrayList<Articulo> articulos = new ArrayList<>();

    public Almacen(String id, String ubicacion) {
        this.id = validarTexto(id, "El ID del almacén");
        this.ubicacion = validarTexto(ubicacion, "La ubicación");
    }

    public String getId() {
        return id;
    }

    @Override
    public String getIdentificador() {
        return id;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public ArrayList<Articulo> getArticulos() {
        return articulos;
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " no puede estar vacío.");
        }
        return valor.trim();
    }
}
