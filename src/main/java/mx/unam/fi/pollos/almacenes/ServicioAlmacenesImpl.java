package mx.unam.fi.pollos.almacenes;

import mx.unam.fi.pollos.comun.PendienteException;
public final class ServicioAlmacenesImpl implements ServicioAlmacenes {
    @Override public void registrarAlmacen(Almacen almacen) {
        // TODO: almacenes; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("void registrarAlmacen");
    }
    @Override public java.util.List<Almacen> listarAlmacenes() {
        // TODO: almacenes; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("java.util.List<Almacen> listarAlmacenes");
    }
    @Override public void registrarArticulo(String almacenId, Articulo articulo) {
        // TODO: almacenes; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("void registrarArticulo");
    }
    @Override public java.util.List<Articulo> consultarInventario(String almacenId) {
        // TODO: almacenes; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("java.util.List<Articulo> consultarInventario");
    }
    @Override public void actualizarArticulo(String almacenId, String nombreActual, Articulo nuevo) {
        // TODO: almacenes; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("void actualizarArticulo");
    }
    @Override public java.util.List<ResultadoArticulo> buscarPorNombre(String texto) {
        // TODO: almacenes; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("java.util.List<ResultadoArticulo> buscarPorNombre");
    }
}
