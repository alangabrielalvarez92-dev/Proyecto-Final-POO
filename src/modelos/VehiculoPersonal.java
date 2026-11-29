package modelos;

import java.math.BigDecimal;

public class VehiculoPersonal extends Vehiculo {
    private final int asientos;
    private final BigDecimal costo;
    private final double velocidadMaximaKmh;

    public VehiculoPersonal(String id, String modelo, boolean disponible, int asientos, BigDecimal costo, double velocidadMaximaKmh) {
        super(id, modelo, disponible);
        if (asientos < 1 || asientos > 4) {
            throw new IllegalArgumentException("El vehículo personal debe tener entre 1 y 4 asientos.");
        }
        if (costo == null || costo.signum() < 0) {
            throw new IllegalArgumentException("El costo no puede ser negativo.");
        }
        if (!Double.isFinite(velocidadMaximaKmh) || velocidadMaximaKmh <= 0) {
            throw new IllegalArgumentException("La velocidad máxima debe ser un número positivo y finito.");
        }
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

    @Override
    public String getDetallesEspecificos() {
        return "Asientos: " + asientos
                + " | Costo: $" + costo.toPlainString()
                + " | Velocidad máxima: " + velocidadMaximaKmh + " km/h";
    }
}
