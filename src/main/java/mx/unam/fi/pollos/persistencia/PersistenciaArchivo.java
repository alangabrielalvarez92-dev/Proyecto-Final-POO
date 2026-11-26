package mx.unam.fi.pollos.persistencia;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;
import mx.unam.fi.pollos.comun.PendienteException;
public final class PersistenciaArchivo<T> implements EstrategiaPersistencia<T> {
    private final Path ruta;
    public PersistenciaArchivo(Path ruta) { this.ruta = ruta; }
    @Override public void guardar(T datos) throws IOException {
        // TODO: escribir a temporal y reemplazar al completar; definir formato.
        throw new PendienteException("guardar archivo " + ruta);
    }
    @Override public Optional<T> cargar() throws IOException {
        // TODO: archivo ausente -> Optional.empty(); corrupto -> IOException.
        throw new PendienteException("cargar archivo " + ruta);
    }
}
