package modelos;

import java.math.BigDecimal;

public class VehiculoEmpleados extends Vehiculo {
    private final int asientos;
    private final int plazasDePie;
    private final BigDecimal costo;

    public VehiculoEmpleados(String id, String modelo, boolean disponible, int asientos, int plazasDePie, BigDecimal costo) {
        super(id, modelo, disponible);
        this.asientos = asientos;
        this.plazasDePie = plazasDePie;
        this.costo = costo;
    }

    public int getAsientos() {
        return asientos;
    }

    public int getPlazasDePie() {
        return plazasDePie;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    @Override
    public String getTipo() {
        return "Empleados";
    }
}
