package modelos;

import java.math.BigDecimal;

public class VehiculoPersonal extends Vehiculo {
    private final int asientos;
    private final BigDecimal costo;
    private final double velocidadMaximaKmh;

    public VehiculoPersonal(String id, String modelo, boolean disponible, int asientos, BigDecimal costo, double velocidadMaximaKmh) {
        super(id, modelo, disponible);
        this.asientos = asientos;
        this.costo = costo;
        this.velocidadMaximaKmh = velocidadMaximaKmh;
    }

    public int getAsientos() {
        return asientos;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public double getVelocidadMaximaKmh() {
        return velocidadMaximaKmh;
    }

    @Override
    public String getTipo() {
        return "Personal";
    }
}
