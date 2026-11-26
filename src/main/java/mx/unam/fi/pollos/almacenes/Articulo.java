package mx.unam.fi.pollos.almacenes;

public final class Articulo implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private final String nombre;
    private final String descripcion;
    private final int cantidad;
    private final double pesoKg;
    public Articulo(String nombre, String descripcion, int cantidad, double pesoKg) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.pesoKg = pesoKg;
    }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public int getCantidad() { return cantidad; }
    public double getPesoKg() { return pesoKg; }
}
