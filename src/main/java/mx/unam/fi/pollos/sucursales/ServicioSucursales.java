package mx.unam.fi.pollos.sucursales;

public interface ServicioSucursales {
    void registrar(Sucursal sucursal);
    Sucursal consultar(String zona);
    java.util.List<Sucursal> listarOrdenadas();
    java.math.BigDecimal sumarIngresos();
    void actualizar(String zonaActual, Sucursal nueva);
}
