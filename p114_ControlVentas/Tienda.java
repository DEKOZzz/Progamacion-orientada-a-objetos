package p114_ControlVentas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.List;

public class Tienda {
    private String nombre;
    private String propietario;
    private String domicilio;
    private final List<Cliente> clientes;

    public Tienda() {
        clientes = new ArrayList<>();
    }

    public Tienda(String nombre, String propietario, String domicilio) {
        this();
        this.nombre = nombre;
        this.propietario = propietario;
        this.domicilio = domicilio;
    }

    public List<Cliente> getClientes() {
        return Collections.unmodifiableList(clientes);
    }

    public void agregarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser null");
        }
        clientes.add(cliente);
    }

    public double getTotal() {
        double total = 0;
        for (Cliente cliente : clientes) {
            total += cliente.getTotal();
        }
        return total;
    }

    public void reporte() {
        System.out.println(this);
        for (Cliente cliente : clientes) {
            System.out.println(">> " + cliente);
            for (Venta venta : cliente.getVentas()) {
                System.out.println(venta);
            }
        }
    }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "Tienda [Nombre=%s, Propietario=%s, Domicilio=%s, Clientes=%d, Total=%.2f]",
                nombre, propietario, domicilio, clientes.size(), getTotal());
    }
}
