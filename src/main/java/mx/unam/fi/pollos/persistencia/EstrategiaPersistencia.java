package mx.unam.fi.pollos.persistencia;

import java.io.IOException;
import java.util.Optional;
public interface EstrategiaPersistencia<T> {
    void guardar(T datos) throws IOException;
    Optional<T> cargar() throws IOException;
}
