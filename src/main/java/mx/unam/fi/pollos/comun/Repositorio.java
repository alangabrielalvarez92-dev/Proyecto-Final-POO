package mx.unam.fi.pollos.comun;

import java.util.List;
import java.util.Optional;
public interface Repositorio<T, K> {
    void agregar(K clave, T entidad);
    Optional<T> buscar(K clave);
    List<T> listar();
    void actualizar(K clave, T entidad);
    void eliminar(K clave);
}
