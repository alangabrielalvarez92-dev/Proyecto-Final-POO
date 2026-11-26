package mx.unam.fi.pollos.persistencia;

import java.util.Optional;
public final class PersistenciaMemoria<T> implements EstrategiaPersistencia<T> {
    private T datos;
    @Override public void guardar(T datos) { this.datos = datos; }
    @Override public Optional<T> cargar() { return Optional.ofNullable(datos); }
}
