package mx.unam.fi.pollos.vehiculos;

public final class VehiculoCarga extends Vehiculo {
    private static final long serialVersionUID = 1L;
    private final double capacidadKg;
    private final boolean permisoMexico;
    public VehiculoCarga(String id, String modelo, boolean disponible, double capacidadKg, boolean permisoMexico) {
        super(id, modelo, disponible);
        this.capacidadKg = capacidadKg;
        this.permisoMexico = permisoMexico;
    }
    public double getCapacidadKg() { return capacidadKg; }
    public boolean getPermisoMexico() { return permisoMexico; }
    @Override public String getTipo() { return "Carga"; }
}
