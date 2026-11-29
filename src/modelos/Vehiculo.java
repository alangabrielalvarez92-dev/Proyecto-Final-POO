package modelos;

import interfaces.Identificable;

public abstract class Vehiculo implements Identificable {
    private final String id;
    private final String modelo;
    private final boolean disponible;

    protected Vehiculo(String id, String modelo, boolean disponible) {
        this.id = validarTexto(id, "El ID del vehículo");
        this.modelo = validarTexto(modelo, "El modelo");
        this.disponible = disponible;
    }

    public String getId() {
        return id;
    }

    @Override
    public String getIdentificador() {
        return id;
    }

    public String getModelo() {
        return modelo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public abstract String getTipo();

    public abstract String getDetallesEspecificos();

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " no puede estar vacío.");
        }
        return valor.trim();
    }
}
