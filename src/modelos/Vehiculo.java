package modelos;

public abstract class Vehiculo {
    private final String id;
    private final String modelo;
    private final boolean disponible;

    protected Vehiculo(String id, String modelo, boolean disponible) {
        this.id = id;
        this.modelo = modelo;
        this.disponible = disponible;
    }

    public String getId() {
        return id;
    }

    public String getModelo() {
        return modelo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public abstract String getTipo();
}
