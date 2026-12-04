package p114_ControlVentas;

import java.util.Locale;

public abstract class Venta {
    private String articulo;
    private double cantidad;
    private double precio;
    private double total;
    
    public Venta() {
    }

    public Venta(String articulo, double cantidad, double precio) {
        this.articulo = articulo;
        this.cantidad = cantidad;
        this.precio = precio;
        this.total = precio * cantidad;
    }

    public String getArticulo() {
        return articulo;
    }

    public void setArticulo(String articulo) {
        this.articulo = articulo;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
        total = precio * cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
        total = precio * cantidad;
    }

    public double getTotal() {
        return total;
    }

    public abstract double getTotalVenta();

    @Override
    public String toString() {
        return String.format(Locale.US,
                "Venta [Articulo=%s, Cantidad=%.1f, Precio=%,.2f, Total=%,.2f]",
                articulo, cantidad, precio, total);
    }
}
