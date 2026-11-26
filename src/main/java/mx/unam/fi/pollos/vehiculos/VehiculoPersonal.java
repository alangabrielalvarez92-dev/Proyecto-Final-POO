package mx.unam.fi.pollos.vehiculos;

public final class VehiculoPersonal extends Vehiculo {
    private static final long serialVersionUID = 1L;
    private final int asientos;
    private final java.math.BigDecimal costo;
    private final double velocidadMaximaKmh;
    public VehiculoPersonal(String id, String modelo, boolean disponible, int asientos, java.math.BigDecimal costo, double velocidadMaximaKmh) {
        super(id, modelo, disponible);
        this.asientos = asientos;
        this.costo = costo;
        this.velocidadMaximaKmh = velocidadMaximaKmh;
    }
    public int getAsientos() { return asientos; }
    public java.math.BigDecimal getCosto() { return costo; }
    public double getVelocidadMaximaKmh() { return velocidadMaximaKmh; }
    @Override public String getTipo() { return "Personal"; }
}
