package modelos;

public class Articulo {
    private final String nombre;
    private final String descripcion;
    private final int cantidad;
    private final double pesoKg;

    public Articulo(String nombre, String descripcion, int cantidad, double pesoKg) {
        this.nombre = validarTexto(nombre, "El nombre");
        this.descripcion = validarTexto(descripcion, "La descripción");
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        if (!Double.isFinite(pesoKg) || pesoKg < 0) {
            throw new IllegalArgumentException("El peso debe ser un número finito no negativo.");
        }
        this.cantidad = cantidad;
        this.pesoKg = pesoKg;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " no puede estar vacío.");
        }
        return valor.trim();
    }
}
