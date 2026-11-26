package mx.unam.fi.pollos.almacenes;

public final class ResultadoArticulo implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private final String almacenId;
    private final Articulo articulo;
    public ResultadoArticulo(String almacenId, Articulo articulo) {
        this.almacenId = almacenId;
        this.articulo = articulo;
    }
    public String getAlmacenId() { return almacenId; }
    public Articulo getArticulo() { return articulo; }
}
