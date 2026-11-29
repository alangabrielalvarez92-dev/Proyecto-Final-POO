package modelos;

import java.math.BigDecimal;

public class VehiculoEmpleados extends Vehiculo {
    private final int asientos;
    private final int plazasDePie;
    private final BigDecimal costo;

    public VehiculoEmpleados(String id, String modelo, boolean disponible, int asientos, int plazasDePie, BigDecimal costo) {
        super(id, modelo, disponible);
        if (asientos < 0 || plazasDePie < 0) {
            throw new IllegalArgumentException("Los asientos y plazas de pie no pueden ser negativos.");
        }
        if (costo == null || costo.signum() < 0) {
            throw new IllegalArgumentException("El costo no puede ser negativo.");
        }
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

    @Override
    public String getDetallesEspecificos() {
        return "Asientos: " + asientos
                + " | Plazas de pie: " + plazasDePie
                + " | Costo: $" + costo.toPlainString();
    }
}
