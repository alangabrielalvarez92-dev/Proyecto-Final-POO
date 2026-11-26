package mx.unam.fi.pollos.almacenes;

public interface ServicioAlmacenes {
    void registrarAlmacen(Almacen almacen);
    java.util.List<Almacen> listarAlmacenes();
    void registrarArticulo(String almacenId, Articulo articulo);
    java.util.List<Articulo> consultarInventario(String almacenId);
    void actualizarArticulo(String almacenId, String nombreActual, Articulo nuevo);
    java.util.List<ResultadoArticulo> buscarPorNombre(String texto);
}
