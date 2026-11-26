package mx.unam.fi.pollos.comun;

public class NegocioException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public NegocioException(String mensaje) { super(mensaje); }
}
