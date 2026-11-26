package mx.unam.fi.pollos.vehiculos;

public final class VehiculoEmpleados extends Vehiculo {
    private static final long serialVersionUID = 1L;
    private final int asientos;
    private final int plazasDePie;
    private final java.math.BigDecimal costo;
    public VehiculoEmpleados(String id, String modelo, boolean disponible, int asientos, int plazasDePie, java.math.BigDecimal costo) {
        super(id, modelo, disponible);
        this.asientos = asientos;
        this.plazasDePie = plazasDePie;
        this.costo = costo;
    }
    public int getAsientos() { return asientos; }
    public int getPlazasDePie() { return plazasDePie; }
    public java.math.BigDecimal getCosto() { return costo; }
    @Override public String getTipo() { return "Empleados"; }
}
