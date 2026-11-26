package mx.unam.fi.pollos.almacenes;

public final class Almacen implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private final String ubicacion;
    public Almacen(String id, String ubicacion) {
        this.id = id;
        this.ubicacion = ubicacion;
    }
    public String getId() { return id; }
    public String getUbicacion() { return ubicacion; }
}
