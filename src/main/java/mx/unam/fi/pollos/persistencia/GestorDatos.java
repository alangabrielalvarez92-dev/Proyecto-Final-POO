package mx.unam.fi.pollos.persistencia;

import java.io.IOException;
import java.util.Optional;
public final class GestorDatos<T> {
    private final EstrategiaPersistencia<T> estrategia;
    public GestorDatos(EstrategiaPersistencia<T> estrategia) { this.estrategia = estrategia; }
    public void guardar(T datos) throws IOException { estrategia.guardar(datos); }
    public Optional<T> cargar() throws IOException { return estrategia.cargar(); }
}
