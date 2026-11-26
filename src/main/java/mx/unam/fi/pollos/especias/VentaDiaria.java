package mx.unam.fi.pollos.especias;

public final class VentaDiaria implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private final java.time.LocalDate fecha;
    private final java.math.BigDecimal ganancia;
    public VentaDiaria(java.time.LocalDate fecha, java.math.BigDecimal ganancia) {
        this.fecha = fecha;
        this.ganancia = ganancia;
    }
    public java.time.LocalDate getFecha() { return fecha; }
    public java.math.BigDecimal getGanancia() { return ganancia; }
}
