package mx.unam.fi.pollos.especias;

import mx.unam.fi.pollos.comun.PendienteException;
public final class ServicioEspeciasImpl implements ServicioEspecias {
    @Override public double consultarKilogramos() {
        // TODO: especias; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("double consultarKilogramos");
    }
    @Override public void actualizarKilogramos(double cantidad) {
        // TODO: especias; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("void actualizarKilogramos");
    }
    @Override public void registrarVenta(VentaDiaria venta) {
        // TODO: especias; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("void registrarVenta");
    }
    @Override public java.util.List<VentaDiaria> listarVentasRecientes() {
        // TODO: especias; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("java.util.List<VentaDiaria> listarVentasRecientes");
    }
    @Override public void eliminarVenta(java.time.LocalDate fecha) {
        // TODO: especias; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("void eliminarVenta");
    }
    @Override public java.math.BigDecimal sumarGanancias() {
        // TODO: especias; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("java.math.BigDecimal sumarGanancias");
    }
}
