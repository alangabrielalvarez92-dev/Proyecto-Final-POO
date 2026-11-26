package mx.unam.fi.pollos.vehiculos;

import mx.unam.fi.pollos.comun.PendienteException;
public final class ServicioVehiculosImpl implements ServicioVehiculos {
    @Override public void registrar(Vehiculo vehiculo) {
        // TODO: vehiculos; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("void registrar");
    }
    @Override public java.util.List<Vehiculo> listar() {
        // TODO: vehiculos; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("java.util.List<Vehiculo> listar");
    }
    @Override public Vehiculo consultar(String id) {
        // TODO: vehiculos; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("Vehiculo consultar");
    }
    @Override public void actualizar(String id, Vehiculo nuevo) {
        // TODO: vehiculos; ver docs/REPARTO.md y docs/CONTRATOS.md.
        throw new PendienteException("void actualizar");
    }
}
