package mx.unam.fi.pollos.vehiculos;

public interface ServicioVehiculos {
    void registrar(Vehiculo vehiculo);
    java.util.List<Vehiculo> listar();
    Vehiculo consultar(String id);
    void actualizar(String id, Vehiculo nuevo);
}
