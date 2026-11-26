package mx.unam.fi.pollos.sucursales;

public final class Sucursal implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private final String zona;
    private final int empleados;
    private final double superficieM2;
    private final java.math.BigDecimal ingresosUltimoMes;
    public Sucursal(String zona, int empleados, double superficieM2, java.math.BigDecimal ingresosUltimoMes) {
        this.zona = zona;
        this.empleados = empleados;
        this.superficieM2 = superficieM2;
        this.ingresosUltimoMes = ingresosUltimoMes;
    }
    public String getZona() { return zona; }
    public int getEmpleados() { return empleados; }
    public double getSuperficieM2() { return superficieM2; }
    public java.math.BigDecimal getIngresosUltimoMes() { return ingresosUltimoMes; }
}
