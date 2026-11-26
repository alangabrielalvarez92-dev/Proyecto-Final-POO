package modelos;

import java.math.BigDecimal;

public class Sucursal {
    private final String zona;
    private final int empleados;
    private final double superficieM2;
    private final BigDecimal ingresosUltimoMes;

    public Sucursal(String zona, int empleados, double superficieM2, BigDecimal ingresosUltimoMes) {
        this.zona = zona;
        this.empleados = empleados;
        this.superficieM2 = superficieM2;
        this.ingresosUltimoMes = ingresosUltimoMes;
    }

    public String getZona() {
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
