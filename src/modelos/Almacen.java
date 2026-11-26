package modelos;

import java.util.ArrayList;

public class Almacen {
    private final String id;
    private final String ubicacion;
    private final ArrayList<Articulo> articulos = new ArrayList<>();

    public Almacen(String id, String ubicacion) {
        this.id = id;
        this.ubicacion = ubicacion;
    }

    public String getId() {
        return id;
    }

    public String getUbicacion() {
        return ubicacion;
    }
    public ArrayList<Articulo> getArticulos() {
        return articulos;
    }
}
