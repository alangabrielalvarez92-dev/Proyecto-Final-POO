package mx.unam.fi.pollos.especias;

public interface ServicioEspecias {
    double consultarKilogramos();
    void actualizarKilogramos(double cantidad);
    void registrarVenta(VentaDiaria venta);
    java.util.List<VentaDiaria> listarVentasRecientes();
    void eliminarVenta(java.time.LocalDate fecha);
    java.math.BigDecimal sumarGanancias();
}
