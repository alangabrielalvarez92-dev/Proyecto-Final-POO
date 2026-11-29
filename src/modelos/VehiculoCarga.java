package modelos;

public class VehiculoCarga extends Vehiculo {
    private final double capacidadKg;
    private final boolean permisoMexico;

    public VehiculoCarga(String id, String modelo, boolean disponible, double capacidadKg, boolean permisoMexico) {
        super(id, modelo, disponible);
        if (!Double.isFinite(capacidadKg) || capacidadKg <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser un número positivo y finito.");
        }
        this.capacidadKg = capacidadKg;
        this.permisoMexico = permisoMexico;
    }

    public double getCapacidadKg() {
        return capacidadKg;
    }

    public boolean getPermisoMexico() {
        return permisoMexico;
    }

    @Override
    public String getTipo() {
        return "Carga";
    }

    @Override
    public String getDetallesEspecificos() {
        return "Capacidad: " + capacidadKg + " kg"
                + " | Permiso para México: " + (permisoMexico ? "Sí" : "No");
    }
}
