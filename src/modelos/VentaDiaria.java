package modelos;

import java.math.BigDecimal;
import java.time.LocalDate;

public class VentaDiaria {
    private final LocalDate fecha;
    private final BigDecimal ganancia;

    public VentaDiaria(LocalDate fecha, BigDecimal ganancia) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de venta es obligatoria.");
        }
        if (ganancia == null || ganancia.signum() < 0) {
            throw new IllegalArgumentException("La ganancia debe ser un importe no negativo.");
        }
        this.fecha = fecha;
        this.ganancia = ganancia;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public BigDecimal getGanancia() {
        return ganancia;
    }
}
