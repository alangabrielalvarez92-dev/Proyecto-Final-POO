package mx.unam.fi.pollos.comun;

public class PendienteException extends UnsupportedOperationException {
    private static final long serialVersionUID = 1L;
    public PendienteException(String tarea) { super("Pendiente de implementar: " + tarea); }
}
