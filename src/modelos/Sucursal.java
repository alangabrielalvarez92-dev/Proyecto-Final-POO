package modelos;

import java.math.BigDecimal;
import interfaces.Identificable;

public class Sucursal implements Identificable {
    private final String zona;
    private final int empleados;
    private final double superficieM2;
    private final BigDecimal ingresosUltimoMes;

    public Sucursal(String zona, int empleados, double superficieM2, BigDecimal ingresosUltimoMes) {
        if (zona == null || zona.trim().isEmpty()) {
            throw new IllegalArgumentException("La zona no puede estar vacía.");
        }
        if (empleados < 0) {
            throw new IllegalArgumentException("La cantidad de empleados no puede ser negativa.");
        }
        if (!Double.isFinite(superficieM2) || superficieM2 <= 0) {
            throw new IllegalArgumentException("La superficie debe ser un número positivo y finito.");
        }
        if (ingresosUltimoMes == null) {
            throw new IllegalArgumentException("Los ingresos no pueden estar vacíos.");
        }
        this.zona = zona.trim();
        this.empleados = empleados;
        this.superficieM2 = superficieM2;
        this.ingresosUltimoMes = ingresosUltimoMes;
    }

    public String getZona() {
        return zona;
    }

    @Override
    public String getIdentificador() {
        return zona;
    }

    public int getEmpleados() {
        return empleados;
    }

    public double getSuperficieM2() {
        return superficieM2;
    }

    public BigDecimal getIngresosUltimoMes() {
        return ingresosUltimoMes;
    }
}
