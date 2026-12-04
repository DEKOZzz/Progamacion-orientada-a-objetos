package p114_ControlVentas;

import java.util.Locale;

public class VentaContado extends Venta {
    private double descuento;
    private String regalo;

    public VentaContado() {
    }

    public VentaContado(String articulo, double cantidad, double precio, double descuento, String regalo) {
        super(articulo, cantidad, precio);
        this.descuento = descuento;
        this.regalo = regalo;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    public String getRegalo() {
        return regalo;
    }

    public void setRegalo(String regalo) {
        this.regalo = regalo;
    }

    @Override
    public double getTotalVenta() {
        return getTotal() * (1 - descuento / 100);
    }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "VentaContado [%s, Descuento=%.2f%%, Regalo=%s, Total=%.2f]",
                super.toString(), descuento, regalo, getTotalVenta());
    }
}
