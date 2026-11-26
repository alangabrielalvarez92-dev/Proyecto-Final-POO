package mx.unam.fi.pollos.sucursales;

import mx.unam.fi.pollos.comun.PendienteException;
public final class ServicioSucursalesImpl implements ServicioSucursales {
    @Override public void registrar(Sucursal sucursal) {
        // TODO: sucursales; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("void registrar");
    }
    @Override public Sucursal consultar(String zona) {
        // TODO: sucursales; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("Sucursal consultar");
    }
    @Override public java.util.List<Sucursal> listarOrdenadas() {
        // TODO: sucursales; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("java.util.List<Sucursal> listarOrdenadas");
    }
    @Override public java.math.BigDecimal sumarIngresos() {
        // TODO: sucursales; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("java.math.BigDecimal sumarIngresos");
    }
    @Override public void actualizar(String zonaActual, Sucursal nueva) {
        // TODO: sucursales; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("void actualizar");
    }
}
