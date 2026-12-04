package p100_Articulo;

public class Articulo {
    private String id;
    private String descripcion;
    private int cantidad;
    private double precioUnitario;

    public Articulo() {
    }

    public Articulo(String id, String descripcion, int cantidad, double precioUnitario) {
        this.id = id;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double calcularTotal() {
        return cantidad * precioUnitario;
    }

    @Override
    public String toString() {
        return String.format("Articulo [Id=%s, Desc=%s, Cant=%d, PrecioUnit=%.2f]",
                id, descripcion, cantidad, precioUnitario);
    }
}
