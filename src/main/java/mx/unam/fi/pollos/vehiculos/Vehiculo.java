package mx.unam.fi.pollos.vehiculos;

public abstract class Vehiculo implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private final String modelo;
    private final boolean disponible;
    protected Vehiculo(String id, String modelo, boolean disponible) {
        this.id = id; this.modelo = modelo; this.disponible = disponible;
    }
    public String getId() { return id; }
    public String getModelo() { return modelo; }
    public boolean isDisponible() { return disponible; }
    public abstract String getTipo();
}
