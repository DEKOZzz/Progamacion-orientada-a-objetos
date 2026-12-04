package p114_ControlVentas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class Cliente {
    private String nombre;
    private String domicilio;
    private String correo;
    private final List<Venta> ventas;

    public Cliente() {
        ventas = new ArrayList<>();
    }

    public Cliente(String nombre, String domicilio, String correo) {
        this();
        this.nombre = nombre;
        this.domicilio = domicilio;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public String getCorreo() {
        return correo;
    }

    public List<Venta> getVentas() {
        return Collections.unmodifiableList(ventas);
    }

    public void agregarVenta(Venta venta) {
        if (venta == null) {
            throw new IllegalArgumentException("La venta no puede ser null");
        }
        ventas.add(venta);
    }

    public double getTotal() {
        double total = 0;
        for (Venta venta : ventas) {
            total += venta.getTotalVenta();
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "Cliente [Nombre=%s, Domicilio=%s, Correo=%s, Ventas=%d, Total=%.2f]",
                nombre, domicilio, correo, ventas.size(), getTotal());
    }
}
