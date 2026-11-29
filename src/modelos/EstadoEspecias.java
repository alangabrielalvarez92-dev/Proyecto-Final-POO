package modelos;

import java.util.List;

/** Fotografía inmutable del inventario y el historial de ventas de ESPECIAS. */
public record EstadoEspecias(double kilogramos, List<VentaDiaria> ventas) {
    public EstadoEspecias {
        if (!Double.isFinite(kilogramos) || kilogramos < 0) {
            throw new IllegalArgumentException("Los kilogramos deben ser un número finito no negativo.");
        }
        ventas = List.copyOf(ventas);
    }
}
