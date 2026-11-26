package modelos;

import java.math.BigDecimal;
import java.time.LocalDate;

public class VentaDiaria {
    private final LocalDate fecha;
    private final BigDecimal ganancia;

    public VentaDiaria(LocalDate fecha, BigDecimal ganancia) {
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
