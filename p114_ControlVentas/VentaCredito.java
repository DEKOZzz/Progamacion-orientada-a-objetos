package p114_ControlVentas;

import java.util.Locale;

public class VentaCredito extends Venta {
    private double meses;
    private double interes;

    public VentaCredito() {
    }

    public VentaCredito(String articulo, double cantidad, double precio, double meses, double interes) {
        super(articulo, cantidad, precio);
        this.meses = meses;
        this.interes = interes;
    }

    public double getMeses() {
        return meses;
    }

    public void setMeses(double meses) {
        this.meses = meses;
    }

    public double getInteres() {
        return interes;
    }

    public void setInteres(double interes) {
        this.interes = interes;
    }

    @Override
    public double getTotalVenta() {
        return getTotal() * (1 + meses * interes / 100);
    }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "VentaCredito [%s, Meses=%.1f, Interes=%.2f%%, TotalVenta=%.2f]",
                super.toString(), meses, interes, getTotalVenta());
    }
}
